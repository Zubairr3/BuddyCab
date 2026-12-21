async function sendRequest(path, options) {
    const response = await fetch(path, {
        ...options,
        headers: {
            "Content-Type": "application/json",
            ...(options?.headers || {})
        }
    });

    const responseText = await response.text();
    let responseData;

    try {
        responseData = responseText ? JSON.parse(responseText) : null;
    } catch {
        responseData = responseText;
    }

    if (!response.ok) {
        const message = typeof responseData === "string"
            ? responseData
            : responseData?.message || `Request failed (${response.status})`;
        throw new Error(message);
    }

    return responseData;
}

document.querySelectorAll("[data-open-dialog]").forEach((button) => {
    button.addEventListener("click", () => {
        document.getElementById(button.dataset.openDialog).showModal();
    });
});

document.querySelectorAll(".dialog-close").forEach((button) => {
    button.addEventListener("click", () => button.closest("dialog").close());
});

document.querySelectorAll(".register-dialog").forEach((dialog) => {
    dialog.addEventListener("click", (event) => {
        if (event.target === dialog) dialog.close();
    });
});

function readForm(form) {
    return Object.fromEntries(new FormData(form));
}

function showMessage(elementId, message, isError = false) {
    const messageBox = document.getElementById(elementId);
    messageBox.textContent = message;
    messageBox.className = `result visible${isError ? " error" : ""}`;
}

function setButtonBusy(form, isBusy, busyText) {
    const button = form.querySelector("button[type='submit']");

    if (isBusy) {
        button.dataset.originalText = button.firstChild.textContent.trim();
        button.disabled = true;
        button.firstChild.textContent = busyText;
    } else {
        button.disabled = false;
        button.firstChild.textContent = button.dataset.originalText;
    }
}

const customerForm = document.getElementById("customer-form");
customerForm.addEventListener("submit", async (event) => {
    event.preventDefault();
    const form = event.currentTarget;
    const customerData = readForm(form);
    customerData.age = Number(customerData.age);
    setButtonBusy(form, true, "Creating profile...");

    try {
        const customer = await sendRequest("/customer/add", {
            method: "POST",
            body: JSON.stringify(customerData)
        });
        document.getElementById("customer-id").value = customer.customerId;
        showMessage("customer-result", `Profile created. Your customer ID is ${customer.customerId}.`);
        document.getElementById("customer-dialog").close();
    } catch (error) {
        showMessage("customer-result", error.message, true);
    } finally {
        setButtonBusy(form, false);
    }
});

const driverForm = document.getElementById("driver-form");
driverForm.addEventListener("submit", async (event) => {
    event.preventDefault();
    const form = event.currentTarget;
    const driverData = readForm(form);
    driverData.age = Number(driverData.age);
    setButtonBusy(form, true, "Adding driver...");

    try {
        const driver = await sendRequest("/driver/add", {
            method: "POST",
            body: JSON.stringify(driverData)
        });
        document.getElementById("driver-id").value = driver.id;
        showMessage("driver-result", `Driver added. Driver ID ${driver.id} is ready for cab registration.`);
        document.getElementById("driver-dialog").close();
    } catch (error) {
        showMessage("driver-result", error.message, true);
    } finally {
        setButtonBusy(form, false);
    }
});

const cabForm = document.getElementById("cab-form");
cabForm.addEventListener("submit", async (event) => {
    event.preventDefault();
    const form = event.currentTarget;
    const cabData = readForm(form);
    const driverId = Number(cabData.driverId);
    delete cabData.driverId;
    cabData.perKmRate = Number(cabData.perKmRate);
    setButtonBusy(form, true, "Registering cab...");

    try {
        const cab = await sendRequest(`/cab/add/cab/driver/${driverId}`, {
            method: "POST",
            body: JSON.stringify(cabData)
        });
        showMessage(
            "cab-result",
            `${cab.cabModel} ${cab.cabNumber} is available at ${cab.perKmRate} per km.`
        );
        document.getElementById("cab-dialog").close();
    } catch (error) {
        showMessage("cab-result", error.message, true);
    } finally {
        setButtonBusy(form, false);
    }
});

const bookingForm = document.getElementById("booking-form");
bookingForm.addEventListener("submit", async (event) => {
    event.preventDefault();
    const form = event.currentTarget;
    const bookingData = readForm(form);
    const customerId = Number(bookingData.customerId);
    delete bookingData.customerId;
    bookingData.tripDistanceInKm = Number(bookingData.tripDistanceInKm);
    setButtonBusy(form, true, "Finding your ride...");

    try {
        const booking = await sendRequest(`/booking/add/customer/${customerId}`, {
            method: "POST",
            body: JSON.stringify(bookingData)
        });
        showMessage(
            "booking-result",
            `Booked: ${booking.pickup} to ${booking.destination}. Fare ${booking.billAmount}. Status ${booking.tripStatus}.`
        );
    } catch (error) {
        showMessage("booking-result", error.message, true);
    } finally {
        setButtonBusy(form, false);
    }
});

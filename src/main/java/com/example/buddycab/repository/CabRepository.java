package com.example.buddycab.repository;

import com.example.buddycab.model.Cab;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CabRepository extends JpaRepository<Cab, Integer> {


    @Query("select c from Cab c where c.available=true order by rand() limit 1")
    Cab getAvailableCabRandomly();
}

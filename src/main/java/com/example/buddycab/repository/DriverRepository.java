package com.example.buddycab.repository;

import com.example.buddycab.Enum.Gender;
import com.example.buddycab.model.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DriverRepository extends JpaRepository<Driver,Integer> {
    List<Driver> findByGender(Gender gender);

    @Query(value = "select * from driver_info where cab_id=:id",nativeQuery = true)
    Driver getDriverById(@Param("id") int id);
}

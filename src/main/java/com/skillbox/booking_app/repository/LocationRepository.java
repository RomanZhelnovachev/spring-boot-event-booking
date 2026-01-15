package com.skillbox.booking_app.repository;

import com.skillbox.booking_app.entity.Location;
import org.springframework.data.jpa.repository.JpaRepository;


public interface LocationRepository extends JpaRepository<Location, Long> {
}

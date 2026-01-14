package com.skillbox.booking_app.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "locations")
public class Location {

    @Id
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id = UUID.randomUUID();

    @Column(name = "address", nullable = false)
    private String address;

    @OneToMany(mappedBy = "location")
    private List<Event> events = new ArrayList<>();

    @Column(name = "created_at", nullable = false)
    private LocalDateTime dataCreated;

    @Column(name = "updated_at")
    private LocalDateTime dataUpdated;
}

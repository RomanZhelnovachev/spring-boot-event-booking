package com.skillbox.booking_app.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "locations")
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "address", nullable = false)
    private String address;

    @OneToMany(mappedBy = "location")
    private List<Event> events = new ArrayList<>();

    @Column(name = "created_at", nullable = false)
    private LocalDateTime dataCreated;

    @Column(name = "updated_at")
    private LocalDateTime dataUpdated;
}

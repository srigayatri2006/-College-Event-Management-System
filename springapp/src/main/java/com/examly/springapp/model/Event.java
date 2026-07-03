package com.examly.springapp.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "events")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long eventId;

    @NotBlank(message = "eventName must be between 5 and 100 characters")
    @Size(min = 5, max = 100, message = "eventName must be between 5 and 100 characters")
    private String eventName;

    private String description;

    @NotNull
    private LocalDate date;

    @NotBlank
    private String time;

    @NotBlank
    private String venue;

    @Positive
    private Integer capacity;

    @Enumerated(EnumType.STRING)
    @NotNull
    private EventCategory category;

    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    @Builder.Default
    private List<Registration> registrations = new ArrayList<>();
}
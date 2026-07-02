package com.app.hospitalmanagementsystem.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "hospitals", uniqueConstraints = {
        @UniqueConstraint(columnNames = "hospital_name")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Hospital {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "hospital_name", nullable = false, unique = true)
    private String hospitalName;

    @Column(name = "telephone")
    private String telephone;

    @Column(name = "physical_address")
    private String physicalAddress;

}

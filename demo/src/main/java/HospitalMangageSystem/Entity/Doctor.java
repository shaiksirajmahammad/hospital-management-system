package HospitalMangageSystem.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(nullable = false)
    private String name;
    private String specialization;
    @Column(unique = true)
    private String email;
    @OneToOne
    @MapsId
    private User user;
    @OneToMany(mappedBy = "doctor")
    private Set<Appointment>appointment=new HashSet<>();
    @ManyToMany(mappedBy = "doctorSet")
    private Set<Department>departments=new HashSet<>();
}

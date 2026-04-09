package HospitalMangageSystem.Entity;

import jakarta.persistence.*;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
//@RequiredArgsConstructor
@Builder
@Table(
        uniqueConstraints = {
                @UniqueConstraint(name = "email",columnNames = "email")
        }
)
//@ToString(exclude = {"insurance", "appointment"})


public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private LocalDate birthDate;

    private String email;

    @OneToOne
    @MapsId
    private User user;

    private String gender;
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    private String bloodGroup;
    @OneToOne(cascade = {CascadeType.MERGE,CascadeType.PERSIST,CascadeType.REMOVE},fetch = FetchType.LAZY,orphanRemoval = true)
    @JoinColumn(name="patient_insurance_id")
    private Insurance insurance;
    @OneToMany(mappedBy = "patient",cascade = {CascadeType.REMOVE},fetch = FetchType.EAGER)
    private Set<Appointment> appointment=new HashSet<>();
}

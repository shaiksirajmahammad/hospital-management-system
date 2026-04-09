package HospitalMangageSystem.Entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Insurance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(nullable = false,unique = true)
    private String policyNumber;
    @Column(nullable = false)
    private LocalDate validUntil;
    @CreationTimestamp
    private LocalDate createdAt;

    @OneToOne(mappedBy = "insurance")
    private Patient patient;
}

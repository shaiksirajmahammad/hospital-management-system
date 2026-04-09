package HospitalMangageSystem.Repo;

import HospitalMangageSystem.Entity.Doctor;
import HospitalMangageSystem.Entity.User;
import HospitalMangageSystem.dto.DoctorResponseDto;
import org.springframework.data.jpa.repository.JpaRepository;

//import java.lang.ScopedValue;
import java.util.Optional;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
//    Optional<User> findByUserId();
}
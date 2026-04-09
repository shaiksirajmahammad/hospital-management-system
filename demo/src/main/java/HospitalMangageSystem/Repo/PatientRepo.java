package HospitalMangageSystem.Repo;

import HospitalMangageSystem.Entity.Patient;
import HospitalMangageSystem.dto.BloodGroupCountEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.modelmapper.ModelMapper;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public interface PatientRepo extends JpaRepository<Patient,Long> {
    Patient findByName(String name);

//    Patient findByAgeGraterThanOrEqual(int age);

    List<Patient> findByBirthDateGreaterThan(LocalDate age);
//    List<Patient>findByBloodGroup(String group);
    @Query("SELECT p FROM Patient p")
    List<Patient>findEveryOne();
    @Query("select p from Patient p where p.bloodGroup=?1")
    List<Patient>findByBloodGroup(@Param("bloodGroup") String bloodGroup);
    @Query("select p from Patient p where p.birthDate>:birthDate")
    List<Patient>AfterDate(@Param("birthDate")LocalDate birthDate);
    @Query("select new HospitalMangageSystem.dto.BloodGroupCountEntity(p.bloodGroup , Count(p)) from Patient p group by p.bloodGroup")
    List<BloodGroupCountEntity>frequencyBG();
    @Query(value = "select * from patient p",nativeQuery = true)
    List<Patient>find();
    @Transactional
    @Modifying
    @Query("update Patient p set p.name=:name where p.id=:id")
    int updateNameByID(@Param("name")String name,@Param("id")Long id);
    @Transactional
    @Modifying
    @Query(value="update patient p set name=?1 where id=?2",nativeQuery = true)
    int updateName(String name,Long id);
    @Query("select p.name from Patient p")
    Page<String> allNames(Pageable pg);

    @Query("select p from Patient p left join fetch p.appointment a left join fetch a.doctor")
    List<Patient>findWithAppointment();


//    Page<Patient> findAllPatients(PageRequest of);
@Query("SELECT p FROM Patient p")
Page<Patient> findAllPatients(Pageable pageable);
}

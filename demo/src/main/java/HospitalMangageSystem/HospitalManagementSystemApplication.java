package HospitalMangageSystem;

import HospitalMangageSystem.Entity.Appointment;
import HospitalMangageSystem.Entity.Insurance;
import HospitalMangageSystem.Entity.Patient;
import HospitalMangageSystem.Repo.InsuranceRepository;
import HospitalMangageSystem.Repo.PatientRepo;
import HospitalMangageSystem.Service.AppointmentService;
import HospitalMangageSystem.Service.InsuranceService;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.PageRequest;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@SpringBootApplication
//@RequiredArgsConstructor
public class HospitalManagementSystemApplication implements CommandLineRunner {
	@Autowired
	 PatientRepo repo;
    @Autowired
    InsuranceService insuranceService;
	@Autowired
	AppointmentService appointmentService;
	public static void main(String[] args) {
		SpringApplication.run(HospitalManagementSystemApplication.class, args);
	}
	@Override
	public void run(String... args) throws Exception {
//		System.out.println(repo.findByName("John Doe"));
//		System.out.println(repo.findByBirthDateGreaterThan(LocalDate.now().minusYears(18)));
//		System.out.println(repo.findByBloodGroup("AB+"));
//		System.out.println(repo.findEveryOne());
//		System.out.println(repo.AfterDate(LocalDate.of(2000,12,1)));
//		List<Object[]>obj=repo.frequencyBG();
//		for(Object[]i:obj){
//			System.out.println(i[0]+" "+i[1]);
//
//		}
//		System.out.println(repo.updateName("siraj",11L));
//		System.out.println(repo.frequencyBG());
//		System.out.println(repo.allNames(PageRequest.of(0,2)));


//        Insurance insurance=Insurance.builder().policyNumber("HDFC_123").validUntil(LocalDate.of(2027,12,12)).build();
//        Patient patient= insuranceService.assignInsurance(insurance,16);
//        System.out.println();
//        System.out.println(patient);


//		Appointment appointment=Appointment.builder().reason("covid").build();
//		Appointment ans= appointmentService.createNewAppointment(appointment,16,1);
//		System.out.println(ans);

//		Appointment ans=appointmentService.reAssignAppointmentToAnotherDoctor(1L,2L);
//		System.out.println(ans);

//		Patient patient=insuranceService.disassociateInsurance(16L);
//		System.out.println(patient);

		List<Patient>patients=repo.findWithAppointment();


	}

}

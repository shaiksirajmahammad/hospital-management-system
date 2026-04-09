package HospitalMangageSystem.Service;

import HospitalMangageSystem.Entity.Insurance;
import HospitalMangageSystem.Entity.Patient;
import HospitalMangageSystem.Repo.InsuranceRepository;
import HospitalMangageSystem.Repo.PatientRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.ToString;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@ToString
public class InsuranceService {
    private final InsuranceRepository insuranceRepository;
    private final PatientRepo patientRepo;
    @Transactional
    public Patient assignInsurance(Insurance insurance,long patientId){
        Patient patient=patientRepo.findById(patientId).orElseThrow();
        patient.setInsurance(insurance);
        insurance.setPatient(patient);
        return patient;

    }
    @Transactional
    public Patient disassociateInsurance(long patientId){
        Patient patient=patientRepo.findById(patientId).orElseThrow();
        patient.setInsurance(null);
        patientRepo.save(patient);
        return patient;
    }

}

package HospitalMangageSystem.Service;

import HospitalMangageSystem.Entity.Patient;
import HospitalMangageSystem.Repo.PatientRepo;
import HospitalMangageSystem.dto.PatientResponseDto;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepo patientRepository;
    private final ModelMapper modelMapper;

    // 🔹 Demonstrates Persistence Context behavior
    @Transactional
    public Patient updatePatientName(Long id) {

        Patient p1 = patientRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Patient not found"));

        Patient p2 = patientRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Patient not found"));

        System.out.println(p1 == p2); // true

        p1.setName("Yoyo"); // auto dirty checking

        return p1;
    }

    // 🔹 Fetch single patient (DTO)
    public PatientResponseDto getPatientById(Long patientId) {

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Patient not found with id: " + patientId));

        return modelMapper.map(patient, PatientResponseDto.class);
    }

    // 🔹 Pagination
    public List<PatientResponseDto> getAllPatients(Integer pageNumber, Integer pageSize) {

        return patientRepository
                .findAllPatients(PageRequest.of(pageNumber, pageSize)).stream()
                .map(patient -> modelMapper.map(patient, PatientResponseDto.class))
                .collect(Collectors.toList());
    }
}

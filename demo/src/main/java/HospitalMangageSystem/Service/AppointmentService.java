package HospitalMangageSystem.Service;

import HospitalMangageSystem.Entity.Appointment;
import HospitalMangageSystem.Entity.Doctor;
import HospitalMangageSystem.Entity.Patient;
import HospitalMangageSystem.Repo.AppointmentRepository;
import HospitalMangageSystem.Repo.DoctorRepository;
import HospitalMangageSystem.Repo.PatientRepo;
import HospitalMangageSystem.dto.AppointmentResponseDto;
import HospitalMangageSystem.dto.CreateAppointmentRequestDto;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepo patientRepository;
    private final ModelMapper modelMapper;

    @Transactional
    public AppointmentResponseDto createNewAppointment(CreateAppointmentRequestDto dto) {

        Long doctorId = dto.getDoctorId();
        Long patientId = dto.getPatientId();

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Doctor not found with ID: " + doctorId));

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Patient not found with ID: " + patientId));

        Appointment appointment = Appointment.builder()
                .reason(dto.getReason())
                .appointmentTime(dto.getAppointmentTime())
                .doctor(doctor)
                .patient(patient)
                .build();

        // maintain bidirectional consistency
        patient.getAppointment().add(appointment);
        doctor.getAppointment().add(appointment);

        Appointment savedAppointment = appointmentRepository.save(appointment);

        return modelMapper.map(savedAppointment, AppointmentResponseDto.class);
    }

    @Transactional
    public Appointment reAssignAppointmentToAnotherDoctor(Long appointmentId, Long doctorId) {

        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Appointment not found"));

        Doctor newDoctor = doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Doctor not found"));

        appointment.setDoctor(newDoctor);

        return appointment;
    }

    public List<AppointmentResponseDto> getAllAppointmentsOfDoctor(Long doctorId) {

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Doctor not found"));

        return doctor.getAppointment()
                .stream()
                .map(a -> modelMapper.map(a, AppointmentResponseDto.class))
                .collect(Collectors.toList());
    }
}

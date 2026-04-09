package HospitalMangageSystem.Service;

import HospitalMangageSystem.Entity.Doctor;
import HospitalMangageSystem.Entity.User;
import HospitalMangageSystem.Repo.DoctorRepository;
import HospitalMangageSystem.Repo.UserRepository;
import HospitalMangageSystem.Type.RoleType;
import HospitalMangageSystem.dto.DoctorResponseDto;
import HospitalMangageSystem.dto.OnBoardNewDoctorRequestDto;
import HospitalMangageSystem.dto.OnBoardNewDoctorResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;
    private final UserRepository userRepository;
//    private final ModelMapper modelMapper;

    public List<DoctorResponseDto> getAllDoctors() {
        return doctorRepository.findAll()
                .stream()
                .map(doctor -> modelMapper.map(doctor, DoctorResponseDto.class))
                .collect(Collectors.toList());
    }


    public OnBoardNewDoctorResponseDto onBoardNewDoctor(OnBoardNewDoctorRequestDto onBoardNewDoctorRequestDto) {
        User user=userRepository.findById(onBoardNewDoctorRequestDto.getId()).orElseThrow();
        if(doctorRepository.existsById(onBoardNewDoctorRequestDto.getId()))throw new IllegalArgumentException("already doctor");
        Doctor doctor=Doctor.builder()
                        .name(onBoardNewDoctorRequestDto.getName())
                                .specialization(onBoardNewDoctorRequestDto.getSpecialization())
                .email(user.getUsername())
                .user(user)


                .build();
        user.getRoles().add(RoleType.DOCTOR);
        doctorRepository.save(doctor);
        userRepository.save(user);
        return modelMapper.map(doctor, OnBoardNewDoctorResponseDto.class);

    }
}

package HospitalMangageSystem.Controller;

import HospitalMangageSystem.Service.DoctorService;
import HospitalMangageSystem.Service.PatientService;
import HospitalMangageSystem.dto.OnBoardNewDoctorRequestDto;
import HospitalMangageSystem.dto.OnBoardNewDoctorResponseDto;
import HospitalMangageSystem.dto.PatientResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final PatientService patientService;
    private final DoctorService doctorService;

    @GetMapping("/patients")
    public ResponseEntity<List<PatientResponseDto>> getAllPatients(
            @RequestParam(value = "page", defaultValue = "0") Integer pageNumber,
            @RequestParam(value = "size", defaultValue = "10") Integer pageSize
    ) {
        return ResponseEntity.ok(patientService.getAllPatients(pageNumber, pageSize));
    }
    @PostMapping("/onBoardNewDoctor")
    public ResponseEntity<OnBoardNewDoctorResponseDto>onBoardNewDoctor(@RequestBody OnBoardNewDoctorRequestDto onBoardNewDoctorRequestDto){
        System.out.println("api hit");
        return ResponseEntity.status(HttpStatus.CREATED).body(doctorService.onBoardNewDoctor(onBoardNewDoctorRequestDto));
    }
}
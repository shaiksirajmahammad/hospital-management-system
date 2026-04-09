package HospitalMangageSystem.dto;

import lombok.Data;

import java.security.PrivateKey;
@Data
public class OnBoardNewDoctorRequestDto {
    private Long id;
    private String name;
    private String specialization;
}

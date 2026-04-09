package HospitalMangageSystem.dto;

import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;

@Data
@Getter
@Setter

public class LoginRequestDto {
    String username;
    String password;
//    String roll;
    public LoginRequestDto(String username,String password){
        this.username=username;
        this.password=password;
//        this.roll=roll;
    }
}

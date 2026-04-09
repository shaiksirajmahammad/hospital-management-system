package HospitalMangageSystem.dto;

import HospitalMangageSystem.Type.RoleType;
import lombok.*;

import java.util.HashSet;
import java.util.Set;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class SignupRequestDto {
    private String username;
    public  String password;
    private String name;
    private Set<RoleType> roles=new HashSet<>();
}

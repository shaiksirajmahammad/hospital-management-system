package HospitalMangageSystem.Security;

import HospitalMangageSystem.Entity.Doctor;
import HospitalMangageSystem.Entity.Patient;
import HospitalMangageSystem.Entity.User;
import HospitalMangageSystem.Repo.DoctorRepository;
import HospitalMangageSystem.Repo.PatientRepo;
import HospitalMangageSystem.Repo.UserRepository;
import HospitalMangageSystem.Type.AuthProviderType;
import HospitalMangageSystem.Type.RoleType;
import HospitalMangageSystem.dto.LoginRequestDto;
import HospitalMangageSystem.dto.LoginResponseDto;
import HospitalMangageSystem.dto.SignUpResponseDto;
import HospitalMangageSystem.dto.SignupRequestDto;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
//import org.springframework.boot.autoconfigure.neo4j.Neo4jProperties;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.parameters.P;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final PatientRepo patientRepo;
    private final DoctorRepository doctorRepository;
//    private final AuthUtil authUtil;
    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        Authentication authentication= authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(),loginRequestDto.getPassword()));
        User user= (User) authentication.getPrincipal();
        String jwt=authUtil.generateAccessToken(user);
        return new LoginResponseDto(jwt,user.getId());

    }
    @Transactional
    public SignUpResponseDto signUp(SignupRequestDto signUpRequestDto) {
//        User user=userRepository.findByUsername(signUpRequestDto.getUsername()).orElse(null);
//        if(user!=null){
//            throw new IllegalArgumentException();
//        }
//        user=userRepository.save(User.builder()
//                .username(signUpRequestDto.getUsername())
//                .password(passwordEncoder.encode( signUpRequestDto.getPassword()))
//                .role(signUpRequestDto.getRoll())
//
//                .build());
        User user=internalUser(signUpRequestDto,AuthProviderType.EMAIL,null);
//        user.setPassword(passwordEncoder.encode(signUpRequestDto.getPassword()));
        return new SignUpResponseDto(user.getUsername(),user.getId());
    }

    public ResponseEntity<LoginResponseDto> handleOauth2Request(OAuth2User oAuth2User, String registrationId) {
        AuthProviderType authProviderType=authUtil.getAuthProviderType(registrationId);
        String providerId=authUtil.getAuthProviderId(oAuth2User,registrationId);
        User user=userRepository.findByProviderTypeAndProviderId(authProviderType,providerId).orElse(null);
        String email=oAuth2User.getAttribute("email");
        String name=oAuth2User.getAttribute("name");
        User emailUser=userRepository.findByUsername(email).orElse(null);
        if(user==null && emailUser==null){
            String username=authUtil.findOauth2user(oAuth2User,registrationId,providerId);
            user=internalUser(new SignupRequestDto(username,null,name,Set.of(RoleType.USER)),authProviderType,providerId);
//            user.setRole("USER");
            
        } else if (user!=null) {
            if(email!=null && !email.isBlank() && !email.equals(user.getUsername())){
                user.setUsername(email);
                userRepository.save(user);
            }
        }
        else throw new BadCredentialsException("invalid login");
        LoginResponseDto loginResponseDto=new LoginResponseDto(authUtil.generateAccessToken(user), user.getId());
        return ResponseEntity.ok(loginResponseDto);

    }
    @Transactional
    public User internalUser(SignupRequestDto signUpRequestDto, AuthProviderType authProviderType, String providerId) {
        User user=userRepository.findByUsername(signUpRequestDto.getUsername()).orElse(null);
        if(user!=null){
            throw new IllegalArgumentException();
        }
        user= userRepository.save(User.builder()
                .username(signUpRequestDto.getUsername())
//                .password(passwordEncoder.encode( signUpRequestDto.getPassword()))
                        .providerId(providerId)
                        .providerType(authProviderType)
//                .role(signUpRequestDto.getRoll())
                        .roles(signUpRequestDto.getRoles())
                .build());
        if(authProviderType==AuthProviderType.EMAIL){
            user.setPassword(passwordEncoder.encode( signUpRequestDto.getPassword()));
        }
        if(user.getRoles().contains(RoleType.PATIENT)){
            Patient patient= Patient.builder()
                    .name(signUpRequestDto.getName())
                    .email(signUpRequestDto.getUsername())
                    .user(user)
                    .build();
            patientRepo.save(patient);
        }
        if (user.getRoles().contains(RoleType.DOCTOR)) {

            Doctor doctor = Doctor.builder()
                    .name(signUpRequestDto.getName())
                    .email(signUpRequestDto.getUsername())
//                    .specialization(signUpRequestDto.getSpecialization())
                    .user(user)      // 🔥 required because of @MapsId
                    .build();

            doctorRepository.save(doctor);
        }
//        userRepository.save(user);
        return user;
    }

}

package HospitalMangageSystem.Security;


import HospitalMangageSystem.Entity.User;
import HospitalMangageSystem.Type.AuthProviderType;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
//import java.security.Key;

//import static org.yaml.snakeyaml.tokens.Token.ID.Key;
@Service
@Slf4j
public class AuthUtil {
    @Value("${jwt.secretKey}")
    String secretKey;

    private SecretKey generateSecretKey(){
        return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));

    }
    public String generateAccessToken(User user){
        return Jwts.builder()
                .subject(user.getUsername())
//                .claim("userId",user.getId().toString())
                .claim(
                        "roles",
                        user.getAuthorities()
                                .stream()
                                .map(GrantedAuthority::getAuthority) // ROLE_ADMIN, ROLE_PATIENT
                                .toList()
                )
//                .claim("role", user.getRole())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+1000*60*10))
                .signWith(generateSecretKey())
                .compact();
    }

    public String getRole(String token) {
        return extractClaims(token).get("role", String.class);
    }
    public String getUsername(String token) {
         Claims claims= Jwts.parser()
                .verifyWith(generateSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
         return claims.getSubject();
    }
    private Claims extractClaims(String token) {
        return Jwts.parser()
                .verifyWith(generateSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
    public AuthProviderType getAuthProviderType(String regId){
        return switch (regId.toLowerCase()) {
            case "google" -> AuthProviderType.GOOGLE;
            case "github" -> AuthProviderType.GITHUB;
            case "facebook" -> AuthProviderType.FACEBOOK;
            case "email" -> AuthProviderType.EMAIL;
            default -> throw new IllegalArgumentException("not valid login");
        };


    }
    public String getAuthProviderId(OAuth2User oAuth2User,String regId){
        String providerID=switch (regId.toLowerCase()){
            case "google"->oAuth2User.getAttribute("sub");
            case "github"->oAuth2User.getAttribute("id").toString();
            default -> {
                log.error("not valid login");
                throw new IllegalArgumentException("not valid login");
            }
        };
        if(providerID==null || providerID.isBlank()){
            log.error("not valid login");
            throw new IllegalArgumentException("not valid login");
        }
        return providerID;
    }
    public String findOauth2user(OAuth2User oAuth2User,String regId,String providerId){
        String email=oAuth2User.getAttribute("email");
        if(email!=null && !email.isBlank()){
            return email;
        }
        return switch (regId.toLowerCase()){
            case "google"->oAuth2User.getAttribute("sub");
            case "github"->oAuth2User.getAttribute("login");
            default -> providerId;
        };

    }
}

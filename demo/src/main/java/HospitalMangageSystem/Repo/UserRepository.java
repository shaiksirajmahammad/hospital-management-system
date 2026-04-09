package HospitalMangageSystem.Repo;

import HospitalMangageSystem.Entity.User;
import HospitalMangageSystem.Type.AuthProviderType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.security.oauth2.core.user.OAuth2User;

//import java.lang.ScopedValue;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    @Query("SELECT u FROM User u WHERE u.username = :username")
    Optional<User> findByUsername(@Param("username") String username);

   Optional< User > findByProviderTypeAndProviderId(AuthProviderType authProviderType, String providerId);
//    UserDetails findByUsername(String username);
}
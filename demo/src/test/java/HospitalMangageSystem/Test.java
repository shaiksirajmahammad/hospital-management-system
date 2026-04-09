package HospitalMangageSystem;

import HospitalMangageSystem.Entity.Patient;
import HospitalMangageSystem.Repo.PatientRepo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
 class Testt{
    @Autowired
    PatientRepo repo;
    @Test
    public void findAll(){
        List<Patient>ans=repo.findAll();
        System.out.println(ans);
    }

}

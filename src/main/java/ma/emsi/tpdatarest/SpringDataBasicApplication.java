package ma.emsi.tpdatarest;

import ma.emsi.tpdatarest.enums.Genre;
import ma.emsi.tpdatarest.model.Etudiant;
import ma.emsi.tpdatarest.repository.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringDataBasicApplication implements CommandLineRunner {
    public static void main(String[] args) {
        SpringApplication.run(SpringDataBasicApplication.class, args);
    }

    @Autowired
    EtudiantRepository etudiantRepository;

    @Override
    public void run(String... args) throws Exception {
        Etudiant et1 = Etudiant.builder()
                .nom("Adnani")
                .prenom("Morad")
                .genre(Genre.Homme)
                .build();
        etudiantRepository.save(et1);
        Etudiant et2 = Etudiant.builder()
                .nom("Barni")
                .prenom("lorad")
                .genre(Genre.Homme)
                .build();
        etudiantRepository.save(et2);
        Etudiant et3 = Etudiant.builder()
                .nom("Carni")
                .prenom("Sorad")
                .genre(Genre.Homme)
                .build();
        etudiantRepository.save(et3);
    }

}

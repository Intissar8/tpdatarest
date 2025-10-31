package ma.emsi.tpdatarest;

import ma.emsi.tpdatarest.enums.Genre;
import ma.emsi.tpdatarest.model.Centre;
import ma.emsi.tpdatarest.model.Etudiant;
import ma.emsi.tpdatarest.repository.CentreRepository;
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
    @Autowired
    CentreRepository centreRepository;

    @Override
    public void run(String... args) throws Exception {
        Centre centre = Centre.builder()
                .nom("Centre1")
                .adresse("add2")
                .build();
        centreRepository.save(centre);
        Centre centre2 = Centre.builder()
                .nom("Centre2")
                .adresse("add2")
                .build();
        centreRepository.save(centre2);
        Etudiant et1 = Etudiant.builder()
                .nom("Adnani")
                .prenom("Morad")
                .genre(Genre.Homme)
                .centre(centre)
                .build();
        etudiantRepository.save(et1);
        Etudiant et2 = Etudiant.builder()
                .nom("Barni")
                .prenom("lorad")
                .genre(Genre.Homme)
                .centre(centre2)
                .build();
        etudiantRepository.save(et2);
        Etudiant et3 = Etudiant.builder()
                .nom("Carni")
                .prenom("Sorad")
                .genre(Genre.Homme)
                .centre(centre)
                .build();
        etudiantRepository.save(et3);
    }

}

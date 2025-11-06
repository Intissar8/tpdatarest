package ma.emsi.webclient.controller;

import ma.emsi.webclient.service.EtudiantWebClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/etudiants")
    public class WebClientController {
        @Autowired
        EtudiantWebClient etudiantWebClient;

        @GetMapping("/all")
        public Map getEtudiants() {
            return etudiantWebClient.getEtudiants();
        }

        @DeleteMapping("/supp/{p}") //http://localhost:8081/etudiants/supp/2
        public String suppEtudiant(@PathVariable("p") long id) {
            return etudiantWebClient.deleteEtudiant(id);
        }
    }


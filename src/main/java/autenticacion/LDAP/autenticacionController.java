package autenticacion.LDAP;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

    @RestController
    public class autenticacionController {

        @GetMapping("/")
        public String index() {
            return "Welcome to the home page!";
        }
    }


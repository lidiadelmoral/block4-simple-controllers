package nter.formacion.block4simplecontrollers.persons.controller;

import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class PersonController {

    @GetMapping("/{name}")
    public String saludo(@PathVariable String name){
        return String.format("Hello %s", name );
    }


}

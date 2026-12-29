package nter.formacion.block4simplecontrollers.persons.controller;

import nter.formacion.block4simplecontrollers.persons.domain.PersonEntity;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class PersonController {

    @GetMapping("/{name}")
    public String saludo(@PathVariable String name){
        return String.format("Hello %s", name );
    }

    @PostMapping
    public ResponseEntity<PersonEntity> create(@RequestBody PersonEntity person){
        PersonEntity personCreated = new PersonEntity(person.getName(), person.getCity(), person.getAge()+1);
        return ResponseEntity.status(HttpStatus.CREATED).body(personCreated);
    }

    @GetMapping("/{id}")
    public String getId(@PathVariable String id){

        return id;
    }
}

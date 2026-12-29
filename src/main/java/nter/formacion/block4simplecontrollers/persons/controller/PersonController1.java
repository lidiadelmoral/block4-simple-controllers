package nter.formacion.block4simplecontrollers.persons.controller;

import nter.formacion.block4simplecontrollers.persons.application.PersonService;
import nter.formacion.block4simplecontrollers.persons.domain.CityEntity;
import nter.formacion.block4simplecontrollers.persons.domain.PersonEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
public class PersonController1 {
    private final PersonService service;
    public PersonController1 (PersonService service){
        this.service = service;
    }

    @PostMapping("persons")
    public ResponseEntity<PersonEntity> create(@RequestHeader("name") String name,
                                               @RequestHeader("city") String city,
                                               @RequestHeader("age") int age){
        PersonEntity person = new PersonEntity(name, city, age);
        service.savePerson(person);
        return ResponseEntity.status(HttpStatus.CREATED).body(person);
    }

    @PostMapping("cities")
    public ResponseEntity<CityEntity> addCity(@RequestBody CityEntity city){
        service.addCity(city);
        return ResponseEntity.status(HttpStatus.CREATED).body(city);
    }
}

package nter.formacion.block4simplecontrollers.persons.controller;

import nter.formacion.block4simplecontrollers.persons.application.PersonService;
import nter.formacion.block4simplecontrollers.persons.domain.CityEntity;
import nter.formacion.block4simplecontrollers.persons.domain.PersonEntity;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class PersonController2 {
    private final PersonService service;
    private final PersonEntity bean1;
    private final PersonEntity bean2;
    private final PersonEntity bean3;
    public PersonController2 (PersonService service,
                              @Qualifier("bean1") PersonEntity bean1,
                              @Qualifier("bean2") PersonEntity bean2,
                              @Qualifier("bean3") PersonEntity bean3){
        this.service = service;
        this.bean1=bean1;
        this.bean2=bean2;
        this.bean3=bean3;

    }

    @GetMapping("persons/doubled")
    public ResponseEntity<PersonEntity> getDoubleAge(){
        PersonEntity saved = service.getPerson();
        PersonEntity person = new PersonEntity(saved.getName(), saved.getCity(), saved.getAge()*2);

        return ResponseEntity.ok(person);
    }

    @GetMapping("/cities")
    public List<CityEntity> getCities() {
        return service.getCities();
    }

    @GetMapping("persons/bean/{beanId}")
    public ResponseEntity<PersonEntity> getPersonBean(@PathVariable String beanId) {
        return switch (beanId) {
            case "bean1" -> ResponseEntity.ok(bean1);
            case "bean2" -> ResponseEntity.ok(bean2);
            case "bean3" -> ResponseEntity.ok(bean3);
            default -> ResponseEntity.notFound().build();
        };
    }


}

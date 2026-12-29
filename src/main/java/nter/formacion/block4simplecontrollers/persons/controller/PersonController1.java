package nter.formacion.block4simplecontrollers.persons.controller;

import nter.formacion.block4simplecontrollers.persons.application.PersonService;
import nter.formacion.block4simplecontrollers.persons.domain.CityEntity;
import nter.formacion.block4simplecontrollers.persons.domain.PersonEntity;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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

    @PostMapping("data")
    public ResponseEntity<Object> data(@RequestBody Object data){
        return ResponseEntity.ok(data);
    }

    @PutMapping("params")
    public Map<String,String> getParams(@RequestParam Map<String, String> params){
        Map<String,String> param = params;
        return param;
    }

    @GetMapping("headers")
    public List<String> headers (@RequestHeader("h1") String h1, @RequestHeader("h2") String h2){
        return List.of(h1,h2);
    }

    @PostMapping("full-data")
    public ResponseEntity<Object> fullData(
            @RequestBody(required = false) String body,
            @RequestHeader HttpHeaders headers,
            @RequestParam Map<String, String> requestParams
    ) {
        List<String> formattedHeaders = new ArrayList<>();
        headers.forEach((key, values) -> {
            for (String value : values) {
                formattedHeaders.add(key + ": " + value);
            }
        });

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("body", body);
        response.put("headers", formattedHeaders);
        response.put("requestParams", requestParams);

        return ResponseEntity.ok(response);
    }

}

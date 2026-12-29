package nter.formacion.block4simplecontrollers.persons.application;

import nter.formacion.block4simplecontrollers.persons.domain.CityEntity;
import nter.formacion.block4simplecontrollers.persons.domain.PersonEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class PersonService {
    private PersonEntity personTemp;
    private List<CityEntity> cityEntityList =  new ArrayList<>();

    public PersonEntity savePerson(PersonEntity person){
        personTemp = person;
        return person;
    }

    public PersonEntity getEntity(){
        return personTemp;
    }

    public void addCity(CityEntity city) {
        this.cityEntityList.add(city);
    }

    public List<CityEntity> getCities() {
        return this.cityEntityList;
    }

}

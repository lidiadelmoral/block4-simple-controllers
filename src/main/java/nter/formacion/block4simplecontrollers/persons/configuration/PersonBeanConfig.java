package nter.formacion.block4simplecontrollers.persons.configuration;

import nter.formacion.block4simplecontrollers.persons.domain.PersonEntity;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PersonBeanConfig {

    @Bean
    @Qualifier("bean1")
    public PersonEntity bean1(){
        return new PersonEntity("Antonio","Albacete",22);
    }

    @Bean
    @Qualifier("bean2")
    public PersonEntity bean2(){
        return new PersonEntity("Miguel","Jaén",25);
    }

    @Bean
    @Qualifier("bean3")
    public PersonEntity bean3(){
        return new PersonEntity("Alberto","Jaén",26);
    }
}

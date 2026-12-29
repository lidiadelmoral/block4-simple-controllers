package nter.formacion.block4simplecontrollers.persons.domain;


public class PersonEntity {
    private String name;
    private String city;
    private int age;

    public PersonEntity(String name, String city, int age) {
        this.name = name;
        this.city = city;
        this.age = age;
    }

    public PersonEntity() {

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}

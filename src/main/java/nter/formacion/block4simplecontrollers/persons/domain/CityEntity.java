package nter.formacion.block4simplecontrollers.persons.domain;

public class CityEntity {
    String name;
    private int population;

    public CityEntity(String name, int population) {
        this.name = name;
        this.population = population;
    }
    public CityEntity(){}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPopulation() {
        return population;
    }

    public void setPopulation(int population) {
        this.population = population;
    }
}

package model;

public class Animal {
    private int id;
    private String name;
    private String species;
    private int age;
    private int legs;
    private String food;
    private String coat;
    private String area;

    public Animal(int id, String name, String species, int age, int legs, String food, String coat, String area) {
        this.id = id;
        this.name = name;
        this.species = species;
        this.age = age;
        this.legs = legs;
        this.food = food;
        this.coat = coat;
        this.area = area;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getLegs() {
        return legs;
    }

    public void setLegs(int legs) {
        this.legs = legs;
    }

    public String getFood() {
        return food;
    }

    public void setFood(String food) {
        this.food = food;
    }

    public String getCoat() {
        return coat;
    }

    public void setCoat(String coat) {
        this.coat = coat;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    @Override
    public String toString() {
        return "Animal [ID=" + id + ", Name=" + name + ", Species=" + species + ", Age=" + age + ", Legs=" + legs + ", Food=" + food + ", Coat=" + coat + ", Area=" + area + "]";
    }
}
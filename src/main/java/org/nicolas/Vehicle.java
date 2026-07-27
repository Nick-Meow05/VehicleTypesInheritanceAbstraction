package org.nicolas;

public abstract class Vehicle {

    private String brand;
    private String model;
    private String engine;
    private Integer wheel;

    public Vehicle(String brand, String model, String engine, Integer wheel) {
        this.brand = brand;
        this.model = model;
        this.engine = engine;
        this.wheel = wheel;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getEngine() {
        return engine;
    }

    public void setEngine(String engine) {
        this.engine = engine;
    }

    public Integer getWheel() {
        return wheel;
    }

    public void setWheel(Integer wheel) {
        this.wheel = wheel;
    }

    public abstract String getExtraDetails();

    public void displayInformation() {
        System.out.println(getClass().getSimpleName());
        System.out.println("--------------------------");
        System.out.println("Brand: " + getBrand());
        System.out.println("Model: " + getModel());
        System.out.println("Engine: " + getEngine());
        System.out.println("Wheel: " + getWheel());

        String extra = getExtraDetails();
        System.out.println(extra);
        System.out.println("===========================");
    }
}

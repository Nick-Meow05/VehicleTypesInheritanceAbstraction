package org.nicolas;

public class Airplane extends Vehicle {

    private int jetEngineCount;
    private double wingArea;

    public Airplane(String brand, String model, String engine, Integer wheel, int jetEngineCount, double wingArea) {
        super(brand, model, engine, wheel);
        this.jetEngineCount = jetEngineCount;
        this.wingArea = wingArea;
    }

    public int getJetEngineCount() {
        return jetEngineCount;
    }

    public void setJetEngineCount(int jetEngineCount) {
        this.jetEngineCount = jetEngineCount;
    }

    public double getWingArea() {
        return wingArea;
    }

    public void setWingArea(double wingArea) {
        this.wingArea = wingArea;
    }

    @Override
    public String getExtraDetails() {
        return "Jet Engine Count: " + jetEngineCount + "\n" +
                "Wing Area: " + wingArea + " sq meters";
    }
}

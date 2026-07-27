package org.nicolas;

public class Truck extends Vehicle {

    public enum TruckType {
        TEN_WHEELER, SIXTEEN_WHEELER, CONTAINER_TRUCK, DELIVERY_TRUCK
    }

    private TruckType truckType;

    public Truck(String brand, String model, String engine, Integer wheel, TruckType truckType) {
        super(brand, model, engine, wheel);
        this.truckType = truckType;
    }

    public TruckType getTruckType() {
        return truckType;
    }

    public void setTruckType(TruckType truckType) {
        this.truckType = truckType;
    }

    @Override
    public String getExtraDetails() {
        return "Truck Type: " + truckType;
    }
}

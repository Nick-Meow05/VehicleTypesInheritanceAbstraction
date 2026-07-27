package org.nicolas;

public class Car extends Vehicle {

    public enum WheelDrive {
        FRONT_WHEEL_DRIVE, REAR_WHEEL_DRIVE, FOUR_WHEEL_DRIVE
    }

    private String steeringWheel;
    private WheelDrive wheelDrive;

    public Car(String brand, String model, String engine, Integer wheel, String steeringWheel, WheelDrive wheelDrive) {
        super(brand, model, engine, wheel);
        this.steeringWheel = steeringWheel;
        this.wheelDrive = wheelDrive;
    }

    public String getSteeringWheel() {
        return steeringWheel;
    }

    public void setSteeringWheel(String steeringWheel) {
        this.steeringWheel = steeringWheel;
    }

    public WheelDrive getWheelDrive() {
        return wheelDrive;
    }

    public void setWheelDrive(WheelDrive wheelDrive) {
        this.wheelDrive = wheelDrive;
    }

    @Override
    public String getExtraDetails() {
        return "Steering Wheel: " + steeringWheel + "\n" +
                "Wheel Drive: " + wheelDrive;
    }

}
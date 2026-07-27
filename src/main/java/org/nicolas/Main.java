package org.nicolas;

public class Main {
    public static void main(String[] args) {

        Vehicle[] vehicles = {
                new Car("Toyota",
                        "VIOS",
                        "1.3-liter Dual VVT-i",
                        4,
                        "PNC 45100", Car.WheelDrive.FRONT_WHEEL_DRIVE),
                new Motorcycle("Honda",
                        "ADV",
                        "156.9cc",
                        2,
                        "28.6 mm Aluminum Handle Bar"),
                new Truck("Scania",
                        "770 S V8 Highline",
                        "DC16 123",
                        10,
                        Truck.TruckType.TEN_WHEELER),
                new Airplane("Boeing",
                        "777-300ER",
                        "General Electric GE90-115B",
                        14,
                        2,
                        436.8)

        };
//TEST
        for (Vehicle vehicle : vehicles) {
            if (vehicle instanceof Truck) {
                Truck truck = (Truck) vehicle;
                truck.setTruckType(Truck.TruckType.SIXTEEN_WHEELER);
            }
            vehicle.displayInformation();
        }
    }
}


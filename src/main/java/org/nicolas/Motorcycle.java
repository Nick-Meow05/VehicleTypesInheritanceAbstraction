package org.nicolas;

import java.util.Objects;

public class Motorcycle extends Vehicle{
    private String handleBar;

    public Motorcycle(String brand, String model, String engine, Integer wheel, String handleBar) {
        super(brand, model, engine, wheel);
        this.handleBar = handleBar;
    }

    public String getHandleBar() {
        return handleBar;
    }

    public void setHandleBar(String handleBar) {
        this.handleBar = handleBar;
    }

    @Override
    public String getExtraDetails(){
        return "Handle Bar: " + handleBar;
    }
}

package solid_principles_examples;

/**
 * Dependency Inversion Principle Example
 * 
 * This principle states that:
 * 1. High-level modules should not depend on low-level modules. Both should
 * depend on abstractions.
 * 2. Abstractions should not depend on details. Details should depend on
 * abstractions.
 */
public class DependencyInversionPrinciple {

    public static void main(String[] args) {
        System.out.println("Dependency Inversion Principle Example\n");

        // Bad approach: LightSwitchBad is directly dependent on LightBulb
        LightSwitchBad badSwitch = new LightSwitchBad();
        badSwitch.turnOn(); // Turns on a LightBulb
        badSwitch.turnOff();

        // Good approach: LightSwitch is dependent on SwitchableDevice interface
        SwitchableDevice bulb = new LightBulb();
        LightSwitch lightSwitch = new LightSwitch(bulb);
        lightSwitch.turnOn(); // Turns on whatever SwitchableDevice is passed
        lightSwitch.turnOff();

        // We can easily switch to a different device
        SwitchableDevice fan = new Fan();
        LightSwitch fanSwitch = new LightSwitch(fan);
        fanSwitch.turnOn(); // Turns on a Fan now
        fanSwitch.turnOff();
    }
}

// BAD APPROACH: High-level module (LightSwitchBad) directly depends on
// low-level module (LightBulbBad)

class LightBulbBad {
    public void turnOn() {
        System.out.println("LightBulb: Bulb turned on");
    }

    public void turnOff() {
        System.out.println("LightBulb: Bulb turned off");
    }
}

class LightSwitchBad {
    private LightBulbBad bulb;

    public LightSwitchBad() {
        // Direct dependency on LightBulb
        this.bulb = new LightBulbBad();
    }

    public void turnOn() {
        System.out.println("LightSwitch: Turning on");
        bulb.turnOn();
    }

    public void turnOff() {
        System.out.println("LightSwitch: Turning off");
        bulb.turnOff();
    }
}

// GOOD APPROACH: Both high and low-level modules depend on abstractions

// Abstract interface
interface SwitchableDevice {
    void turnOn();

    void turnOff();
}

// Low-level module that implements the abstraction
class LightBulb implements SwitchableDevice {
    @Override
    public void turnOn() {
        System.out.println("LightBulb: Bulb turned on");
    }

    @Override
    public void turnOff() {
        System.out.println("LightBulb: Bulb turned off");
    }
}

// Another low-level module that implements the same abstraction
class Fan implements SwitchableDevice {
    @Override
    public void turnOn() {
        System.out.println("Fan: Fan started rotating");
    }

    @Override
    public void turnOff() {
        System.out.println("Fan: Fan stopped");
    }
}

// High-level module that depends on the abstraction
class LightSwitch {
    private SwitchableDevice device;

    // Device is injected through constructor (dependency injection)
    public LightSwitch(SwitchableDevice device) {
        this.device = device;
    }

    public void turnOn() {
        System.out.println("LightSwitch: Turning on");
        device.turnOn();
    }

    public void turnOff() {
        System.out.println("LightSwitch: Turning off");
        device.turnOff();
    }
}

class Charge {
    int batteryLevel = 10;
    boolean isCharging = false;

    void startCharging() {
        batteryLevel += 50;
        isCharging = true;
        System.out.println("Charging has started successfully..");
    }

    void stopCharging() {
        isCharging = false;
        System.out.println("Charging has stopped successfully..");
    }

    @SuppressWarnings("unused")
    void showBatteryStatus() {
        System.out.println("Current Battery Level : " + batteryLevel);
    }

    boolean batteryHealth() {
        return (batteryLevel > 0);
    }
}

class Phone extends Charge {
    String brand = "Nokia";
    boolean isOn = false;

    void powerOn() {
        isOn = true;
    }

    void powerOff() {
        isOn = false;
    }

    void usePhone(int usageTime) {
        if (batteryHealth()) {
            if (usageTime < 1) {
                batteryLevel -= 10;
            } else if (usageTime > 1 && usageTime < 3) {
                batteryLevel -= 30;
            } else {
                batteryLevel -= 50;
            }
        }
    }
}

class SmartPhone extends Phone {
    int cameraMP = 108;
    boolean internetOn = true;

    void browseInternet(int time) {
        if (isOn) {
            if (batteryHealth()) {
                if (time < 1) {
                    batteryLevel -= 15;
                } else if (time > 1 && time < 3) {
                    batteryLevel -= 35;
                } else {
                    batteryLevel -= 55;
                }
            } else {
                System.out.println("Battery is 0");
            }
        } else {
            System.out.println("SmartPhone : Internet is Off");
        }
    }

    void takePhoto() {
        System.out.println("Photo taken successfully..");
    }

    void showDetails() {
        System.out.println("Battery Level : " + batteryLevel);
        System.out.println("Is Charging : " + isCharging);
        System.out.println("Brand : " + brand);
        System.out.println("Is On : " + isOn);
        System.out.println("Camera MP : " + cameraMP);
        System.out.println("Internet ON : " + internetOn);
    }
}

public class MultiLevelInheritance {
    public static void main(String[] args) {
        SmartPhone sp = new SmartPhone();

        sp.powerOn();
        sp.startCharging();
        sp.usePhone(2);
        sp.browseInternet(3);
        sp.stopCharging();
        sp.takePhoto();
        sp.showDetails();
        sp.powerOff();
    }
}
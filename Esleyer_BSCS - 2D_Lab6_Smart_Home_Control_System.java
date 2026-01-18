class Device {
    protected boolean isOn;

    public Device() {
        isOn = false;
    }

    public void turnOn() {
        isOn = true;
        showStatus();
    }

    public void turnOff() {
        isOn = false;
        showStatus();
    }

    public boolean getIsOn() {
        return isOn;
    }

    public void showStatus() {
        System.out.println("Device status");
    }

    static void toggleAll(Device[] list, boolean turnOn) {
        for (Device d : list) {
            if (turnOn) d.turnOn();
            else d.turnOff();
        }
    }

    static int countOn(Device[] list) {
        int count = 0;
        for (Device d : list) {
            if (d.getIsOn()) count++;
        }
        return count;
    }
}



class AirConditioner extends Device {
    private int fanSpeed;
    private int temperature;

    public AirConditioner(int fanSpeed, int temperature) {
        this.fanSpeed = fanSpeed;
        this.temperature = temperature;
    }

    public void setFanSpeed(int fanSpeed) {
        this.fanSpeed = fanSpeed;
        showStatus();
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
        showStatus();
    }

    @Override
    public void showStatus() {
        System.out.println("\n[Air Conditioner]");
        System.out.println("Power: " + (isOn ? "ON" : "OFF"));
        System.out.println("Fan Speed: " + fanSpeed);
        System.out.println("Temperature: " + temperature);
    }
}



class LampShade extends Device {
    private int brightness;
    private String lightColor;

    public LampShade(int brightness, String lightColor) {
        this.brightness = brightness;
        this.lightColor = lightColor;
    }

    public LampShade(LampShade other) {
        this.brightness = other.brightness;
        this.lightColor = other.lightColor;
    }

    public void setBrightness(int brightness) {
        this.brightness = brightness;
        showStatus();
    }

    public void setLightColor(String color) {
        this.lightColor = color;
        showStatus();
    }

    @Override
    public void showStatus() {
        System.out.println("\n[Lamp Shade]");
        System.out.println("Power: " + (isOn ? "ON" : "OFF"));
        System.out.println("Brightness: " + brightness);
        System.out.println("Light Color: " + lightColor);
    }
}



class Television extends Device {
    private int channel;
    private int volume;

    public Television(int channel, int volume) {
        this.channel = channel;
        this.volume = volume;
    }

    public void setChannel(int channel) {
        this.channel = channel;
        showStatus();
    }

    public void setVolume(int volume) {
        this.volume = volume;
        showStatus();
    }

    @Override
    public void showStatus() {
        System.out.println("\n[Television]");
        System.out.println("Power: " + (isOn ? "ON" : "OFF"));
        System.out.println("Channel: " + channel);
        System.out.println("Volume: " + volume);
    }
}



class Microwave extends Device {
    private int timer;
    private int heatLevel;

    public Microwave() {
        this.timer = 0;
        this.heatLevel = 0;
    }

    public void setTimer(int timer) {
        this.timer = timer;
        showStatus();
    }

    public void setHeatLevel(int heatLevel) {
        this.heatLevel = heatLevel;
        showStatus();
    }

    @Override
    public void showStatus() {
        System.out.println("\n[Microwave]");
        System.out.println("Power: " + (isOn ? "ON" : "OFF"));
        System.out.println("Timer: " + timer);
        System.out.println("Heat Level: " + heatLevel);
    }
}



public class Main {
    public static void main(String[] args) {

        AirConditioner ac = new AirConditioner(3, 24);

        LampShade lamp1 = new LampShade(100, "Yellow");
        LampShade lamp2 = new LampShade(lamp1);

        Television tv = new Television(1, 10);

        Microwave mw = new Microwave();

        Device[] devices = { ac, lamp1, lamp2, tv, mw };

        System.out.println("\nTurning all devices ON...");
        Device.toggleAll(devices, true);

        System.out.println("\nDevices powered ON: " + Device.countOn(devices));
    }
}

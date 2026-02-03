class Mobile {
    String brand;
    int batteryPercentage;
    void charge(int percent) {
        batteryPercentage = batteryPercentage + percent;

        if (batteryPercentage > 100) {
            batteryPercentage = 100;
        }

        System.out.println("Battery after charging: " + batteryPercentage + "%");
    }
    void useBattery(int percent) {
        batteryPercentage = batteryPercentage - percent;

        if (batteryPercentage < 0) {
            batteryPercentage = 0;
        }

        System.out.println("Battery after usage: " + batteryPercentage + "%");
    }
    public static void main(String[] args) {
        Mobile m = new Mobile();
        m.brand = "Samsung";
        m.batteryPercentage = 50;

        System.out.println("Mobile Brand: " + m.brand);
        System.out.println("Initial Battery: " + m.batteryPercentage + "%");

        m.charge(40);     
        m.useBattery(30); 
        m.charge(50);      
        m.useBattery(150);
    }
}

class Mobile {

    private int batteryLevel;

    public void charge(int amount) {
        batteryLevel = batteryLevel + amount;
        if (batteryLevel > 100) {
            batteryLevel = 100;
        }
    }

    public void use(int amount) {
        batteryLevel = batteryLevel - amount;
        if (batteryLevel < 0) {
            batteryLevel = 0;
        }
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }

    public static void main(String[] args) {

        Mobile m = new Mobile();

        m.charge(60);
        System.out.println(m.getBatteryLevel());

        m.use(30);
        System.out.println(m.getBatteryLevel());

        m.charge(100);
        System.out.println(m.getBatteryLevel());

        m.use(200);
        System.out.println(m.getBatteryLevel());
    }
}

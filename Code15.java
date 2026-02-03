class Car {

    private int speed;

    public void setSpeed(int speed) {
        if (speed >= 0 && speed <= 200) {
            this.speed = speed;
        }
    }

    public int getSpeed() {
        return speed;
    }

    public static void main(String[] args) {

        Car c = new Car();

        c.setSpeed(120);
        System.out.println(c.getSpeed());

        c.setSpeed(250);
        System.out.println(c.getSpeed());
    }
    }

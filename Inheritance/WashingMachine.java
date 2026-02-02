class Appliance {
    void turnOn() {
        System.out.println("Appliance ON");
    }
}

class WashingMachine extends Appliance {
    void washClothes() {
        System.out.println("Washing clothes");
    }

    public static void main(String[] args) {
        WashingMachine w = new WashingMachine();
        w.turnOn();
        w.washClothes();
    }
}

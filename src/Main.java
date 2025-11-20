public class Main {
    public static void main(String[] args) {
        GearBox gearBox = new GearBox();
        System.out.println(gearBox.getCurrentGear());
        gearBox.shiftUp();
        gearBox.shiftUp();
        gearBox.shiftUp();
        gearBox.shiftUp();
        gearBox.shiftUp();
        System.out.println(gearBox.getCurrentGear());
        gearBox.switchRear();
        System.out.println(gearBox.getCurrentGear());
        gearBox.gear = -1;
        System.out.println(gearBox.getCurrentGear());

    }
}

package task12;

public class Main {
    public static void main(String[] args) {
        printShapes();
        System.out.println();
        runTrafficLight(new TrafficLightSimulator(LightColor.RED));
    }

    private static void printShapes() {
        for (Shape shape : Shape.values()) {
            System.out.printf("Constant: %-10s Value: %-10s Ordinal: %d%n",
                    shape, shape.name(), shape.ordinal());
        }
    }

    private static void runTrafficLight(TrafficLightSimulator simulator) {
        while (true) {
            System.out.println(simulator);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
            simulator.changeColor();
        }
    }
}

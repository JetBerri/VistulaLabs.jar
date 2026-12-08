package task12;

public class TrafficLightSimulator {
    private LightColor currentColor;

    public TrafficLightSimulator(LightColor startColor) {
        this.currentColor = startColor;
    }

    public void changeColor() {
        switch (currentColor) {
            case RED:
                currentColor = LightColor.GREEN;
                break;
            case GREEN:
                currentColor = LightColor.YELLOW;
                break;
            case YELLOW:
                currentColor = LightColor.RED;
                break;
            default:
                throw new IllegalStateException("Unknown light color: " + currentColor);
        }
    }

    @Override
    public String toString() {
        return "Traffic light is now " + currentColor;
    }
}

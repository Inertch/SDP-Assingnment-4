public abstract class Drink {
    protected String temperature;
    protected boolean isCarbonated;
    protected Container container;

    public Drink(String temperature, boolean isCarbonated, Container container) {
        this.temperature = temperature;
        this.isCarbonated = isCarbonated;
        this.container = container;
    }

    public String getTemperature() {
        return temperature;
    }

    public boolean isCarbonated() {
        return isCarbonated;
    }

    public Container getContainer() {
        return container;
    }

    public abstract String serve();
}

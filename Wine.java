public class Wine extends Drink {

    public Wine(Container container) {
        super("cold", false, container);
    }

    @Override
    public String serve() {
        return "Serving Soda (" + temperature + ") in a " +
                container.material() + " can (" + container.volume() + "ml), sealed with a " +
                container.sealType() + ".";
    }
}

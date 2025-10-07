public class Soda extends Drink {

    public Soda(Container container) {
        super("cold", true, container);
    }

    @Override
    public String serve() {
        return "Serving Soda (" + temperature + ") in a " +
                container.material() + " can (" + container.volume() + "ml), sealed with a " +
                container.sealType() + ".";
    }
}

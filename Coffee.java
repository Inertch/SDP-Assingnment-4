public class Coffee extends Drink {

    public Coffee(Container container) {
        super("hot", false, container);
    }

    @Override
    public String serve() {
        return "Serving Soda (" + temperature + ") in a " +
                container.material() + " can (" + container.volume() + "ml), sealed with a " +
                container.sealType() + ".";
    }
}

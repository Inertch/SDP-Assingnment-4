class wineBottle implements Container{
    public String material() {
        return "Glass";
    }
    public double volume() {
        return 750;
    }
    public boolean isSealed(){
        return true;
    }
    public String sealType(){
        return "Cork";
    }
}

class Can implements Container{
    public String material() {
        return "Aluminum";
    }
    public double volume() {
        return 400;
    }
    public boolean isSealed(){
        return true;
    }
    public String sealType(){
        return "Pull Tab";
    }
}

class plasticBottle implements Container{
    public String material() {
        return "Plastic";
    }
    public double volume() {
        return 500;
    }
    public boolean isSealed(){
        return true;
    }
    public String sealType(){
        return "Plastic screw cap";
    }
}

class Mug implements Container{
    public String material() {
        return "Ceramic";
    }
    public double volume() {
        return 250;
    }
    public boolean isSealed(){
        return false;
    }
    public String sealType(){
        return "N/A";
    }
}
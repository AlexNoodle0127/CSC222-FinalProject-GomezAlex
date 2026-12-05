public class Components {
    private String id;
    private String name;
    private String componentType;
    private double price;
    private String brand;
    private String release;
    private String stock;
    private boolean required;

    public Components(String id, String name, String componentType, double price,
                      String brand, String release, String stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.brand = brand;
        this.release = release;
        this.stock = stock;
        this.componentType = componentType;
    }

    public String getID() { return id; }
    public String getName() { return name; }
    public String getComponentType() { return componentType; }
    public double getPrice() { return price; }
    public String getBrand() { return brand; }
    public String getRelease() { return release; }
    public String getStock() { return stock; }
    public boolean isRequired() { return required; }

}

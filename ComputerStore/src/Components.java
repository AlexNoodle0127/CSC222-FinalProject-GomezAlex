import java.util.Objects;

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

    public void DisplaySpecs() {
        System.out.println("================================================");
        System.out.println(name);
        System.out.println("================================================");
        System.out.println("Component Name: " + name);
        System.out.println("Component Type " + componentType);
        System.out.println("Component ID: " + id);
        System.out.println("================================================");
        System.out.println("Current Price: " + price);
        System.out.println("Brand: " + brand);
        System.out.println("Release Date: " + release);
        System.out.println("Current Stock: " + stock);
        System.out.println("================================================");
    }

    public void AddComponent() {

    }

    public void  readHardwareSpecs() {

        System.out.println("No Hardware Specs were found for this Component");
    }


}

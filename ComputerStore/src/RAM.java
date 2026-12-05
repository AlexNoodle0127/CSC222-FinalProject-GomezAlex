class RAM extends Components {
    private String type;
    private int frequency;
    private int size;

    public RAM(String id, String name, double price, String brand,
               String release, String stock, String type, int frequency, int size) {
        super(id, name, "RAM", price, brand, release, stock);
        this.type = type;
        this.frequency = frequency;
        this.size = size;
    }
}

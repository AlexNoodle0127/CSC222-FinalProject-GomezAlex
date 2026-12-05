class Storage extends Components {
    private String type;
    private int size;
    private int speed;

    public Storage(String id, String name, double price, String brand,
                   String release, String stock, String type, int size, int speed) {
        super(id, name, "Storage", price, brand, release, stock);
        this.type = type;
        this.size = size;
        this.speed = speed;
    }
}

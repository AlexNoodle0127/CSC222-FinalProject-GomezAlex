class PSU extends Components {
    private String tier;
    private int wattage;
    private boolean isModular;

    public PSU(String id, String name, double price, String brand,
               String release, String stock, String tier, int wattage, boolean isModular) {
        super(id, name, "PSU", price, brand, release, stock);

        this.tier = tier;
        this.wattage = wattage;
        this.isModular = isModular;
    }
}

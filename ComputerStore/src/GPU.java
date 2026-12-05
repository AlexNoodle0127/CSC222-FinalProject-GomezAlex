class GPU extends Components {
    private int vram;
    private String series;
    private int coreclock;
    private int memclock;

    public GPU(String id, String name, double price, String brand,
               String release, String stock, int vram, String series, int coreclock, int memclock) {
        super(id, name, "GPU", price, brand, release, stock);
        this.vram = vram;
        this.series = series;
        this.coreclock = coreclock;
        this.memclock = memclock;
    }
}

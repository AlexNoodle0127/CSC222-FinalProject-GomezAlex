class CPU extends Components {
    private int cores;
    private int threads;
    private int socket;
    private double frequency;

    public CPU(String id, String name, double price, String brand,
               String release, String stock, int cores, int threads, int socket, double frequency) {
        super(id, name, "CPU", price, brand, release, stock);
        this.cores = cores;
        this.threads = threads;
        this.socket = socket;
        this.frequency = frequency;
    }

}

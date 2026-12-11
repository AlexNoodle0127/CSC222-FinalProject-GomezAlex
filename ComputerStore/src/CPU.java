import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

class CPU extends Components {
    private String cores;
    private String threads;
    private String socket;
    private String frequency;

    public CPU(String id, String name, double price, String brand,
               String release, String stock, String cores, String threads, String socket, String frequency) {
        super(id, name, "CPU", price, brand, release, stock);
        this.cores = cores;
        this.threads = threads;
        this.socket = socket;
        this.frequency = frequency;
    }

    @Override
    public void DisplaySpecs() {
        System.out.println("========================================================================");
        System.out.println("Hardware Specifications");
        System.out.println("========================================================================");
        System.out.println("CPU Cores:" + cores);
        System.out.println("CPU Threads: " + threads);
        System.out.println("CPU Socket" + socket);
        System.out.println("Frequency: " + frequency);
        System.out.println("========================================================================");
    }

    @Override
    public void readHardwareSpecs() {

        String GPU_PATH = "src/data/GPU_specs.csv";
        File f = new File(GPU_PATH);

        if (!f.exists()) {
            System.out.println("==========================================");
            System.out.println("Could not find file in: " + GPU_PATH);
            System.out.println("==========================================");
        }


        try (Scanner file = new Scanner(f, "UTF-8")) {
            boolean firstLine = true;
            while (file.hasNextLine()) {
                String line = file.nextLine();

                if (firstLine) {
                    firstLine = false;
                    continue;
                }
                if (line.trim().isEmpty()) continue;


                String[] p = line.split(",", -1);
                if (p.length != 5) continue;

                String id = p[0].trim();
                String socket = p[1].trim();
                String frequency = p[2].trim();
                String cores = p[3].trim();
                String threads = p[4].trim();
                if (id.isEmpty()) continue;

                if (id.equals(String.valueOf(this.getID()))) {
                    this.socket = socket;
                    this.frequency = frequency;
                    this.cores = cores;
                    this.threads = threads;
                }


            }
        } catch (FileNotFoundException e) {
            System.out.println("Error when reading file: " + e.getMessage());
            return;
        }

    }

}
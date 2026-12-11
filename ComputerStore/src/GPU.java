import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

class GPU extends Components {
    private String vram;
    private String series;
    private String coreclock;
    private String memclock;

    public GPU(String id, String name, String componentType, double price, String brand,
               String release, String stock, String vram, String series, String coreclock, String memclock) {
        super(id, name, "GPU", price, brand, release, stock);
        this.vram = vram;
        this.series = series;
        this.coreclock = coreclock;
        this.memclock = memclock;
    }

    @Override
    public void DisplaySpecs() {

        super.DisplaySpecs();


        System.out.println("========================================================================");
        System.out.println("Hardware Specifications");
        System.out.println("========================================================================");
        System.out.println("VRAM: " + vram);
        System.out.println("Series: " + series);
        System.out.println("Core Clock: " + coreclock);
        System.out.println("Memory Clock: " + memclock);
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


                String [] p = line.split(",", -1);
                if (p.length != 5) continue;

                String id = p[0].trim();
                String vram = p[1].trim();
                String series = p[2].trim();
                String coreclock = p[3].trim();
                String memclock = p[4].trim();
                if (id.isEmpty()) continue;

                if (id.equals(String.valueOf(this.getID()))) {
                    this.vram = vram;
                    this.series = series;
                    this.coreclock = coreclock;
                    this.memclock = memclock;
                }



            }
        } catch (FileNotFoundException e) {
            System.out.println("Error when reading file: " + e.getMessage());
            return;
        }


    }
}

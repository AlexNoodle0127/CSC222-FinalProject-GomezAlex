import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

class RAM extends Components {
    private String type;
    private String frequency;
    private String size;

    public RAM(String id, String name, double price, String brand,
               String release, String stock, String type, String frequency, String size) {
        super(id, name, "RAM", price, brand, release, stock);
        this.type = type;
        this.frequency = frequency;
        this.size = size;
    }

    @Override
    public void DisplaySpecs() {
        super.DisplaySpecs();

        System.out.println("========================================================================");
        System.out.println("Hardware Specifications");
        System.out.println("========================================================================");
        System.out.println("RAM Type: " + type);
        System.out.println("RAM Frequency: " + frequency);
        System.out.println("RAM Capacity: " + size);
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
                String type = p[1].trim();
                String frequency = p[2].trim();
                String size = p[3].trim();
                if (id.isEmpty()) continue;

                if (id.equals(String.valueOf(this.getID()))) {
                    this.type = type;
                    this.frequency = frequency;
                    this.size = size;
                }


            }
        } catch (FileNotFoundException e) {
            System.out.println("Error when reading file: " + e.getMessage());
            return;
        }

    }
}


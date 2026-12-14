import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

class Storage extends Components {
    private String type;
    private String size;
    private String speed;

    public Storage(String id, String name, double price, String brand,
                   String release, String stock, String type, String size, String speed) {
        super(id, name, "Storage", price, brand, release, stock);
        this.type = type;
        this.size = size;
        this.speed = speed;
    }

    @Override
    public void DisplaySpecs() {
        super.DisplaySpecs();

        System.out.println("========================================================================");
        System.out.println("Hardware Specifications");
        System.out.println("========================================================================");
        System.out.println("Storage Type: " + type);
        System.out.println("Storage Size: " + size);
        System.out.println("Storage Speed: " + speed);
        System.out.println("========================================================================");
    }

    @Override
    public void readHardwareSpecs() {

        String STORAGE_PATH = "src/data/Storage_specs.csv";
        File f = new File(STORAGE_PATH);

        if (!f.exists()) {
            System.out.println("==========================================");
            System.out.println("Could not find file in: " + STORAGE_PATH);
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
                String type = p[1].trim();
                String size = p[2].trim();
                String speed = p[3].trim();
                if (id.isEmpty()) continue;

                if (id.equals(String.valueOf(this.getID()))) {
                    this.type = type;
                    this.size = size;
                    this.speed = speed;
                }



            }
        } catch (FileNotFoundException e) {
            System.out.println("Error when reading file: " + e.getMessage());
            return;
        }


    }
}



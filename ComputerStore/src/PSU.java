import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

class PSU extends Components {
    private String tier;
    private String wattage;
    private String isModular;

    public PSU(String id, String name, double price, String brand,
               String release, String stock, String tier, String wattage, String isModular) {
        super(id, name, "PSU", price, brand, release, stock);

        this.tier = tier;
        this.wattage = wattage;
        this.isModular = isModular;
    }

    @Override
    public void DisplaySpecs() {
        super.DisplaySpecs();

        System.out.println("========================================================================");
        System.out.println("Hardware Specifications");
        System.out.println("========================================================================");
        System.out.println("Power Tier: " + tier);
        System.out.println("Total Wattage" + wattage);
        System.out.println("Type of Power Supply" + isModular);
        System.out.println("========================================================================");
    }


    @Override
    public void readHardwareSpecs() {

        String PSU_PATH = "src/data/PSU_specs.csv";
        File f = new File(PSU_PATH);

        if (!f.exists()) {
            System.out.println("==========================================");
            System.out.println("Could not find file in: " + PSU_PATH);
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
                String tier = p[1].trim();
                String wattage = p[2].trim();
                String isModular = p[3].trim();
                if (id.isEmpty()) continue;

                if (id.equals(String.valueOf(this.getID()))) {
                    this.tier = tier;
                    this.wattage = wattage;
                    this.isModular = isModular;
                }



            }
        } catch (FileNotFoundException e) {
            System.out.println("Error when reading file: " + e.getMessage());
            return;
        }


    }
}



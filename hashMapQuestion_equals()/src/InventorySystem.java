import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

class PackageID {
    private String batchCode;
    private int sequenceNumber;

    public PackageID(String batchCode, int sequenceNumber) {
        this.batchCode = batchCode;
        this.sequenceNumber = sequenceNumber;
    }

    @Override
    public String toString() {
        return batchCode + "-" + sequenceNumber;
    }




    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PackageID my = (PackageID) o;
        return sequenceNumber == my.sequenceNumber && batchCode.equals(my.batchCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sequenceNumber, batchCode);
    }





}

public class InventorySystem {
    public static void main(String[] args) {
        Map<PackageID, String> inventory = new HashMap<>();

        PackageID originalKey = new PackageID("BATCH-X", 101);
        inventory.put(originalKey, "Shelf A-12");

        System.out.println("Stored package: " + originalKey);

        PackageID lookupKey = new PackageID("BATCH-X", 101);

        System.out.println("Looking up package: " + lookupKey);

        String location = inventory.get(lookupKey);

        if (location != null) {
            System.out.println("SUCCESS: Found package at: " + location);
        } else {
            System.out.println("FAILURE: Package not found! (Fix the PackageID class)");
        }
    }
}


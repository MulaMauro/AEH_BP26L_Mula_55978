public class myNinthApp {

    public static void main(String[] args) {

        Warehouse warehouse = new Warehouse();

        warehouse.setWarehouseNumber("WH-001");
        warehouse.setAvailableSpace(5000);
        warehouse.setOwnerName("Joao Silva");
        warehouse.setEmail("owner@warehouse.com");
        warehouse.setPhoneNumber("+48 111 222 333");

        warehouse.addGoods(3000);

        warehouse.removeGoods(1000);

        warehouse.addGoods(2500);

        warehouse.checkOccupancy();

        warehouse.updateContact(
                "James@magazyn.pl",
                "+48 523 486 989"
        );

        warehouse.addGoods(1000);
    }
}

class Warehouse {

    private String warehouseNumber;
    private int availableSpace;
    private int occupiedSpace;
    private String ownerName;
    private String email;
    private String phoneNumber;


    public String getWarehouseNumber() {
        return warehouseNumber;
    }

    public int getAvailableSpace() {
        return availableSpace;
    }

    public int getOccupiedSpace() {
        return occupiedSpace;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }


    public void setWarehouseNumber(String warehouseNumber) {
        this.warehouseNumber = warehouseNumber;
    }

    public void setAvailableSpace(int availableSpace) {
        this.availableSpace = availableSpace;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void addGoods(int amount) {

        if (amount <= availableSpace) {

            occupiedSpace += amount;
            availableSpace -= amount;

            System.out.println(
                    "Added " + amount +
                            " units of goods. Remaining warehouse space: "
                            + availableSpace + " units."
            );

        } else {

            System.out.println(
                    "Not enough space in the warehouse. Remaining warehouse space: "
                            + availableSpace + " units."
            );
        }
    }

    public void removeGoods(int amount) {

        if (amount <= occupiedSpace) {

            occupiedSpace -= amount;
            availableSpace += amount;

            System.out.println(
                    "Removed " + amount +
                            " units of goods. Remaining warehouse space: "
                            + availableSpace + " units."
            );

        } else {

            System.out.println(
                    "Cannot remove more goods than available."
            );
        }
    }

    public void checkOccupancy() {

        System.out.println(
                "Occupied warehouse space: "
                        + occupiedSpace + " units."
        );

        System.out.println(
                "Available warehouse space: "
                        + availableSpace + " units."
        );
    }

    public void updateContact(String newEmail, String newPhoneNumber) {

        email = newEmail;
        phoneNumber = newPhoneNumber;

        System.out.println("Owner's contact details updated.");
        System.out.println("New email: " + email);
        System.out.println("New phone number: " + phoneNumber);
    }
}
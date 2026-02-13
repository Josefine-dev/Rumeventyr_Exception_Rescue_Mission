package game.models;

public class Ship {
    private int fuel = 100;
    private int integrity = 100;
    private int spareParts = 10;
    private int shieldLevel = 0;
    private boolean repairKitUsed = false;

    //Tom konstruktør, som bruger default værdier, som allerede er blevet sat i attributterne
    public Ship() {
    }

    /// Getters
    public int getFuel() {
        return fuel;
    }

    public int getIntegrity() {
        return integrity;
    }

    public int getSpareParts() {
        return spareParts;
    }

    public int getShieldLevel() {
        return shieldLevel;
    }

    public boolean isRepairKitUsed() {
        return repairKitUsed;
    }

    /// Setters
    public void setFuel(int fuel) {
        this.fuel = fuel;
    }

    public void setIntegrity(int integrity) {
        this.integrity = integrity;
    }

    public void setSpareParts(int spareParts) {
        this.spareParts = spareParts;
    }

    public void setShieldLevel(int shieldLevel) {
        this.shieldLevel = shieldLevel;
    }

    public void setRepairKitUsed(boolean repairKitUsed) {
        this.repairKitUsed = repairKitUsed;
    }

    /// toString printer status på game.exceptions.models.Ship
    @Override
    public String toString() {
        //Udskriver String status på repairKit i stedet for Boolean
        String repairStatus;
        if (repairKitUsed) {
            repairStatus = "Brugt";
        } else {
            repairStatus = "Ikke brugt";
        }

        return "\n-----------------------------------\n" +
                "STATUS: \n" +
                "Brændstof: " + getFuel() + "\n" +
                "Integritet: " + getIntegrity() + "\n" +
                "Reservedele: " + getSpareParts() + "\n" +
                "Skjold: " + getShieldLevel() + "\n" +
                "Repair kit: " + repairStatus + "\n" +
                "-----------------------------------\n";
    }
}

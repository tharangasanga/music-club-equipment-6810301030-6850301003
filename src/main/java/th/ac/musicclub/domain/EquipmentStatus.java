package th.ac.musicclub.domain;

public enum EquipmentStatus {
    AVAILABLE("Available"),
    BORROWED("Borrowed"),
    UNDER_REPAIR("Under Repair");

    private final String displayName;

    EquipmentStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}

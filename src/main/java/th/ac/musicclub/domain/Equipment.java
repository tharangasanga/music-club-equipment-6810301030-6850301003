package th.ac.musicclub.domain;

import java.time.LocalDateTime;

public class Equipment {
    private final String id;
    private final String name;
    private EquipmentStatus status;
    private String borrower;
    private String location;
    private LocalDateTime returnTime;
    private String repairNote;

    public Equipment(String id, String name) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Equipment ID is required");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Equipment name is required");
        }
        this.id = id.trim();
        this.name = name.trim();
        this.status = EquipmentStatus.AVAILABLE;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public EquipmentStatus getStatus() {
        return status;
    }

    public String getBorrower() {
        return borrower;
    }

    public String getLocation() {
        return location;
    }

    public LocalDateTime getReturnTime() {
        return returnTime;
    }

    public String getRepairNote() {
        return repairNote;
    }

    void markBorrowed(String borrower, String location, LocalDateTime returnTime) {
        this.status = EquipmentStatus.BORROWED;
        this.borrower = borrower;
        this.location = location;
        this.returnTime = returnTime;
        this.repairNote = null;
    }

    void markReturned() {
        this.status = EquipmentStatus.AVAILABLE;
        this.borrower = null;
        this.location = null;
        this.returnTime = null;
    }

    void markUnderRepair(String note) {
        this.status = EquipmentStatus.UNDER_REPAIR;
        this.repairNote = note;
        this.borrower = null;
        this.location = null;
        this.returnTime = null;
    }
}

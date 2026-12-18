package th.ac.musicclub.domain;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class EquipmentCatalog {
    public static final int MAX_ITEMS_PER_MEMBER = 1;

    private final Map<String, Equipment> items = new LinkedHashMap<>();

    public void addEquipment(Equipment equipment) {
        if (equipment == null) {
            throw new IllegalArgumentException("Equipment cannot be null");
        }
        if (items.containsKey(equipment.getId())) {
            throw new IllegalArgumentException("Duplicate equipment ID: " + equipment.getId());
        }
        items.put(equipment.getId(), equipment);
    }

    public Optional<Equipment> findById(String id) {
        if (id == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(items.get(id.trim()));
    }

    public List<Equipment> listAll() {
        return List.copyOf(items.values());
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public long countBorrowedBy(String borrower) {
        if (borrower == null || borrower.isBlank()) {
            return 0;
        }
        String target = borrower.trim();
        return items.values().stream()
                .filter(item -> item.getStatus() == EquipmentStatus.BORROWED)
                .filter(item -> target.equalsIgnoreCase(item.getBorrower()))
                .count();
    }

    public void borrowEquipment(
            String equipmentId,
            String borrower,
            String location,
            LocalDateTime returnTime,
            LocalDateTime now) {
        if (borrower == null || borrower.isBlank()) {
            throw new IllegalArgumentException("Borrower name is required");
        }
        if (location == null || location.isBlank()) {
            throw new IllegalArgumentException("Usage location is required");
        }
        if (returnTime == null) {
            throw new IllegalArgumentException("Return time is required");
        }
        if (now == null || !returnTime.isAfter(now)) {
            throw new IllegalArgumentException("Return time must be in the future");
        }

        Equipment equipment = findById(equipmentId)
                .orElseThrow(() -> new IllegalArgumentException("Equipment not found: " + equipmentId));

        if (equipment.getStatus() == EquipmentStatus.BORROWED) {
            throw new IllegalStateException("Equipment is already borrowed");
        }
        if (equipment.getStatus() == EquipmentStatus.UNDER_REPAIR) {
            throw new IllegalStateException("Equipment is under repair and cannot be borrowed");
        }
        if (countBorrowedBy(borrower) >= MAX_ITEMS_PER_MEMBER) {
            throw new IllegalStateException("Member has reached the borrowing quota of 1 item");
        }

        equipment.markBorrowed(borrower.trim(), location.trim(), returnTime);
    }

    public void returnEquipment(String equipmentId) {
        Equipment equipment = findById(equipmentId)
                .orElseThrow(() -> new IllegalArgumentException("Equipment not found: " + equipmentId));

        if (equipment.getStatus() != EquipmentStatus.BORROWED) {
            throw new IllegalStateException("Equipment is not currently borrowed");
        }

        equipment.markReturned();
    }

    public void markUnderRepair(String equipmentId, String note) {
        if (note == null || note.isBlank()) {
            throw new IllegalArgumentException("Repair reason is required");
        }
        Equipment equipment = findById(equipmentId)
                .orElseThrow(() -> new IllegalArgumentException("Equipment not found: " + equipmentId));

        if (equipment.getStatus() == EquipmentStatus.BORROWED) {
            throw new IllegalStateException("Cannot mark borrowed equipment as under repair before returning it");
        }

        equipment.markUnderRepair(note.trim());
    }
}

package th.ac.musicclub;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import th.ac.musicclub.domain.Equipment;
import th.ac.musicclub.domain.EquipmentCatalog;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class EquipmentSteps {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private EquipmentCatalog catalog = new EquipmentCatalog();
    private LocalDateTime currentTime = LocalDateTime.of(2026, 12, 18, 10, 0);
    private List<Equipment> viewedItems = List.of();
    private String catalogNotice;
    private boolean lastOperationSucceeded;
    private String lastErrorMessage;

    @Given("the current time is {string}")
    public void theCurrentTimeIs(String dateTimeText) {
        currentTime = LocalDateTime.parse(dateTimeText, FORMATTER);
    }

    @Given("the club catalog has the following equipment:")
    public void theClubCatalogHasTheFollowingEquipment(DataTable table) {
        catalog = new EquipmentCatalog();
        for (Map<String, String> row : table.asMaps()) {
            catalog.addEquipment(new Equipment(row.get("id"), row.get("name")));
        }
    }

    @Given("the club catalog has no equipment")
    public void theClubCatalogHasNoEquipment() {
        catalog = new EquipmentCatalog();
    }

    @Given("{string} has borrowed {string} to use at {string} until {string}")
    public void memberHasBorrowedEquipment(String borrower, String equipmentId, String location, String returnTimeText) {
        LocalDateTime returnTime = LocalDateTime.parse(returnTimeText, FORMATTER);
        catalog.borrowEquipment(equipmentId, borrower, location, returnTime, currentTime);
    }

    @Given("{string} is marked under repair for {string}")
    public void equipmentIsMarkedUnderRepair(String equipmentId, String reason) {
        catalog.markUnderRepair(equipmentId, reason);
    }

    @When("a member views the equipment catalog")
    public void aMemberViewsTheEquipmentCatalog() {
        viewedItems = catalog.listAll();
        catalogNotice = viewedItems.isEmpty() ? "No equipment items in the catalog" : null;
    }

    @When("{string} borrows {string} to use at {string} until {string}")
    public void memberBorrowsEquipment(String borrower, String equipmentId, String location, String returnTimeText) {
        try {
            LocalDateTime returnTime = returnTimeText.isBlank()
                    ? null
                    : LocalDateTime.parse(returnTimeText, FORMATTER);
            catalog.borrowEquipment(equipmentId, borrower, location, returnTime, currentTime);
            lastOperationSucceeded = true;
            lastErrorMessage = null;
        } catch (IllegalArgumentException | IllegalStateException ex) {
            lastOperationSucceeded = false;
            lastErrorMessage = ex.getMessage();
        }
    }

    @When("{string} is returned")
    public void equipmentIsReturned(String equipmentId) {
        try {
            catalog.returnEquipment(equipmentId);
            lastOperationSucceeded = true;
            lastErrorMessage = null;
        } catch (IllegalArgumentException | IllegalStateException ex) {
            lastOperationSucceeded = false;
            lastErrorMessage = ex.getMessage();
        }
    }

    @Then("the catalog displays {int} equipment items")
    public void theCatalogDisplaysEquipmentItems(int expectedCount) {
        assertEquals(expectedCount, viewedItems.size());
    }

    @Then("equipment {string} is shown with status {string}")
    public void equipmentIsShownWithStatus(String equipmentId, String expectedStatus) {
        Equipment item = catalog.findById(equipmentId).orElseThrow();
        assertEquals(expectedStatus, item.getStatus().getDisplayName());
    }

    @Then("equipment {string} is shown with status {string} by {string} at {string} due {string}")
    public void equipmentIsShownWithBorrowingDetails(
            String equipmentId,
            String expectedStatus,
            String expectedBorrower,
            String expectedLocation,
            String expectedReturnTime) {
        Equipment item = catalog.findById(equipmentId).orElseThrow();
        assertEquals(expectedStatus, item.getStatus().getDisplayName());
        assertEquals(expectedBorrower, item.getBorrower());
        assertEquals(expectedLocation, item.getLocation());
        assertEquals(expectedReturnTime, item.getReturnTime().format(FORMATTER));
    }

    @Then("the member sees the message {string}")
    public void theMemberSeesTheMessage(String expectedMessage) {
        assertEquals(expectedMessage, catalogNotice);
    }

    @Then("the borrowing succeeds")
    public void theBorrowingSucceeds() {
        assertTrue(lastOperationSucceeded);
    }

    @Then("the return succeeds")
    public void theReturnSucceeds() {
        assertTrue(lastOperationSucceeded);
    }

    @Then("the request is rejected with message {string}")
    public void theRequestIsRejectedWithMessage(String expectedMessage) {
        assertFalse(lastOperationSucceeded);
        assertEquals(expectedMessage, lastErrorMessage);
    }

    @Then("equipment {string} has no active borrowing details")
    public void equipmentHasNoActiveBorrowingDetails(String equipmentId) {
        Equipment item = catalog.findById(equipmentId).orElseThrow();
        assertNull(item.getBorrower());
        assertNull(item.getLocation());
        assertNull(item.getReturnTime());
    }
}

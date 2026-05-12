// DroneHangarTest class - unit tests for the drone hangar system
// made by [kadeem]

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class DroneHangarTest {

    private DroneHangar hangar;

    @BeforeEach
    public void setUp() {
        hangar = new DroneHangar();
    }

    // -------------------------
    // CSV parsing tests
    // -------------------------

    @Test
    public void testCSV_validLines_loadsCorrectly() throws IOException {
        File csv = makeTempCSV("S,DJI,2021,12.5\nP,Skydio,2024,18.0\nS,Parrot,2019,5.2\n");
        DroneCSVLoader.loadFromFile(csv.getAbsolutePath(), hangar);
        assertEquals(3, hangar.getInventory().size());
    }

    @Test
    public void testCSV_invalidType_skipsLine() throws IOException {
        File csv = makeTempCSV("X,DJI,2021,12.5\n");
        DroneCSVLoader.loadFromFile(csv.getAbsolutePath(), hangar);
        assertEquals(0, hangar.getInventory().size());
    }

    @Test
    public void testCSV_wrongFieldCount_skipsLine() throws IOException {
        File csv = makeTempCSV("P,Skydio,2024\n");
        DroneCSVLoader.loadFromFile(csv.getAbsolutePath(), hangar);
        assertEquals(0, hangar.getInventory().size());
    }

    @Test
    public void testCSV_invalidPayload_skipsLine() throws IOException {
        File csv = makeTempCSV("S,DJI,2021,1O\n");
        DroneCSVLoader.loadFromFile(csv.getAbsolutePath(), hangar);
        assertEquals(0, hangar.getInventory().size());
    }

    @Test
    public void testCSV_duplicateDrone_notAdded() throws IOException {
        File csv = makeTempCSV("P,Autel,2022,9.0\nP,Autel,2022,9.0\n");
        DroneCSVLoader.loadFromFile(csv.getAbsolutePath(), hangar);
        assertEquals(1, hangar.getInventory().size());
    }

    // -------------------------
    // ID generation tests
    // -------------------------

    @Test
    public void testAddDrone_assignsIdStartingAtD1000() {
        hangar.addDrone(new StandardDrone("DJI", 2021, 12.5));
        assertEquals("D1000", hangar.getInventory().get(0).getDroneId());
    }

    @Test
    public void testAddDrone_secondDroneGetsD1001() {
        hangar.addDrone(new StandardDrone("DJI", 2021, 12.5));
        hangar.addDrone(new PriorityDrone("Skydio", 2024, 18.0));
        assertEquals("D1001", hangar.getInventory().get(1).getDroneId());
    }

    @Test
    public void testHashMap_lookupByID() {
        hangar.addDrone(new StandardDrone("DJI", 2021, 12.5));
        Drone found = hangar.getDroneMap().get("D1000");
        assertNotNull(found);
        assertEquals("DJI", found.getManufacturer());
    }

    // -------------------------
    // Search tests
    // -------------------------

    @Test
    public void testSearch_returnsMatchingDrones() {
        hangar.addDrone(new StandardDrone("DJI", 2021, 12.5));
        hangar.addDrone(new PriorityDrone("DJI", 2022, 9.0));
        ArrayList<Drone> results = hangar.searchByManufacturerAndType("DJI", "S");
        assertEquals(1, results.size());
        assertEquals("DJI", results.get(0).getManufacturer());
    }

    @Test
    public void testSearch_noMatches_returnsEmptyList() {
        hangar.addDrone(new StandardDrone("DJI", 2021, 12.5));
        ArrayList<Drone> results = hangar.searchByManufacturerAndType("Parrot", "S");
        assertEquals(0, results.size());
    }

    @Test
    public void testSearch_caseInsensitive() {
        hangar.addDrone(new StandardDrone("DJI", 2021, 12.5));
        ArrayList<Drone> results = hangar.searchByManufacturerAndType("dji", "s");
        assertEquals(1, results.size());
    }

    // -------------------------
    // Count by manufacturer tests
    // -------------------------

    @Test
    public void testCountByManufacturer_multipleMatches() {
        hangar.addDrone(new StandardDrone("DJI", 2021, 12.5));
        hangar.addDrone(new StandardDrone("DJI", 2020, 10.0));
        hangar.addDrone(new PriorityDrone("Skydio", 2024, 18.0));
        assertEquals(2, hangar.countByManufacturer("DJI"));
    }

    @Test
    public void testCountByManufacturer_caseInsensitive() {
        hangar.addDrone(new StandardDrone("DJI", 2021, 12.5));
        hangar.addDrone(new StandardDrone("DJI", 2020, 10.0));
        assertEquals(2, hangar.countByManufacturer("dji"));
    }

    @Test
    public void testCountByManufacturer_noMatches_returnsZero() {
        hangar.addDrone(new StandardDrone("DJI", 2021, 12.5));
        assertEquals(0, hangar.countByManufacturer("Parrot"));
    }

    @Test
    public void testCountByManufacturer_emptyInventory_returnsZero() {
        assertEquals(0, hangar.countByManufacturer("DJI"));
    }

    // -------------------------
    // Sort by payload tests
    // -------------------------

    @Test
    public void testSortByPayload_ascendingOrder() {
        hangar.addDrone(new StandardDrone("DJI", 2021, 12.5));
        hangar.addDrone(new PriorityDrone("Autel", 2022, 9.0));
        hangar.addDrone(new StandardDrone("Parrot", 2019, 5.2));

        ArrayList<Drone> sorted = hangar.getSortedByPayload();

        assertEquals(5.2, sorted.get(0).getPayloadKg(), 0.001);
        assertEquals(9.0, sorted.get(1).getPayloadKg(), 0.001);
        assertEquals(12.5, sorted.get(2).getPayloadKg(), 0.001);
    }

    @Test
    public void testSortByPayload_doesNotModifyOriginal() {
        hangar.addDrone(new StandardDrone("DJI", 2021, 12.5));
        hangar.addDrone(new StandardDrone("Parrot", 2019, 5.2));

        hangar.getSortedByPayload();

        assertEquals(12.5, hangar.getInventory().get(0).getPayloadKg(), 0.001);
        assertEquals(5.2, hangar.getInventory().get(1).getPayloadKg(), 0.001);
    }

    // -------------------------
    // Sort by year tests
    // -------------------------

    @Test
    public void testSortByYear_ascendingOrder() {
        hangar.addDrone(new PriorityDrone("Skydio", 2024, 18.0));
        hangar.addDrone(new StandardDrone("DJI", 2021, 12.5));
        hangar.addDrone(new StandardDrone("Parrot", 2019, 5.2));

        ArrayList<Drone> sorted = hangar.getSortedByYear();

        assertEquals(2019, sorted.get(0).getYear());
        assertEquals(2021, sorted.get(1).getYear());
        assertEquals(2024, sorted.get(2).getYear());
    }

    @Test
    public void testSortByYear_doesNotModifyOriginal() {
        hangar.addDrone(new PriorityDrone("Skydio", 2024, 18.0));
        hangar.addDrone(new StandardDrone("Parrot", 2019, 5.2));

        hangar.getSortedByYear();

        assertEquals(2024, hangar.getInventory().get(0).getYear());
        assertEquals(2019, hangar.getInventory().get(1).getYear());
    }

    // -------------------------
    // Queue tests
    // -------------------------

    @Test
    public void testMaintenanceQueue_addAndProcess() {
        hangar.addDrone(new StandardDrone("DJI", 2021, 12.5));
        hangar.addToMaintenance("D1000");
        Drone result = hangar.processNextMaintenance();
        assertNotNull(result);
        assertEquals("DJI", result.getManufacturer());
    }

    @Test
    public void testMaintenanceQueue_emptyReturnsNull() {
        Drone result = hangar.processNextMaintenance();
        assertNull(result);
    }

    @Test
    public void testMaintenanceQueue_invalidIdDoesNothing() {
        hangar.addToMaintenance("D9999");
        assertEquals(0, hangar.getMaintenanceQueueSize());
    }

    // -------------------------
    // helper method
    // -------------------------
    private File makeTempCSV(String content) throws IOException {
        File temp = File.createTempFile("drones_test", ".csv");
        temp.deleteOnExit();
        FileWriter writer = new FileWriter(temp);
        writer.write(content);
        writer.close();
        return temp;
    }

}
package logic;

import org.junit.jupiter.api.Test;
import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

public class FileStorageTest {

    private FileStorage storage = new FileStorage();
    private ArrayList readAllLines(String path) throws IOException {
        ArrayList lines = new ArrayList();
        BufferedReader reader = new BufferedReader(new FileReader(path));
        String line = reader.readLine();
        while (line != null) {
            lines.add(line);
            line = reader.readLine();
        }
        reader.close();
        return lines;
    }

    @Test
    public void saveInventory_writesOneCommaSeparatedLinePerPart() throws IOException {
        File tempFile = File.createTempFile("test_inventory", ".txt");
        tempFile.deleteOnExit();

        SparePart part = new SparePart("P001", "Piston", "Bajaj", 4500, 15, "ENGINE", "2023-01-01", "");
        SparePart[] items = {part};

        storage.saveInventory(items, tempFile.getPath());

        ArrayList lines = readAllLines(tempFile.getPath());
        assertEquals(1, lines.size());

        String line = (String) lines.get(0);
        assertTrue(line.contains("P001"));
        assertTrue(line.contains("Piston"));
        assertTrue(line.contains("Bajaj"));
        assertTrue(line.contains("ENGINE"));
    }

    @Test
    public void saveInventory_overwritesThePreviousContentsRatherThanAppending() throws IOException {
        File tempFile = File.createTempFile("test_inventory", ".txt");
        tempFile.deleteOnExit();

        SparePart[] firstSave = {
                new SparePart("P001", "Piston", "Bajaj", 4500, 15, "ENGINE", "2023-01-01", ""),
                new SparePart("P002", "Brake Pad", "TVS", 1250, 8, "BRAKES", "2023-01-01", "")
        };
        storage.saveInventory(firstSave, tempFile.getPath());

        SparePart[] secondSave = {
                new SparePart("P003", "Tyre", "Bajaj", 6500, 24, "BODYWORK", "2023-01-01", "")
        };
        storage.saveInventory(secondSave, tempFile.getPath());

        ArrayList lines = readAllLines(tempFile.getPath());

        assertEquals(1, lines.size());
        assertTrue(((String) lines.get(0)).contains("P003"));
    }

    @Test
    public void auditLog_appendsANewLineWithoutErasingPreviousEntries() throws IOException {
        File tempFile = File.createTempFile("test_audit_log", ".txt");
        tempFile.deleteOnExit();

        storage.auditLog("ADD_PART", "P001", 10, tempFile.getPath());
        storage.auditLog("CHECKOUT S001", "P001", 2, tempFile.getPath());

        ArrayList lines = readAllLines(tempFile.getPath());
        assertEquals(2, lines.size());
    }

    @Test
    public void auditLog_lineIncludesActionCodeAndQuantity() throws IOException {
        File tempFile = File.createTempFile("test_audit_log", ".txt");
        tempFile.deleteOnExit();

        storage.auditLog("DELETE_PART", "P005", 3, tempFile.getPath());

        ArrayList lines = readAllLines(tempFile.getPath());
        String line = (String) lines.get(0);

        assertTrue(line.contains("DELETE_PART"));
        assertTrue(line.contains("P005"));
        assertTrue(line.contains("quantity: 3"));
    }
}

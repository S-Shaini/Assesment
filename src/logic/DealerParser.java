package logic;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class DealerParser {
    public String[] splitData(String data) {
        String cleaned = data.replace("|", ",");
        cleaned = cleaned.replace(";", ",");
        String[] values = cleaned.split(",", -1);

        for (int i = 0; i < values.length; i++) {
            values[i] = values[i].trim();
        }
        if (values.length == 4) {
            String[] finalValues = new String[4];
            finalValues[0] = values[0];
            finalValues[1] = values[1];
            finalValues[2] = values[2];
            finalValues[3] = values[3];
            return finalValues;
        }
        return values;
    }

    public Dealer createDealers(String[] values) {
        if (values == null || values.length < 4) {
            return null;
        }
        String dealerCode = values[0].trim();
        if (dealerCode.equals("")) {
            return null;
        }
        String company = values[1].trim();
        if (company.equals("")) {
            company = "Not found";
        }
        String phoneNo = values[2].trim();
        if (phoneNo.equals("")) {
            phoneNo = "Not found";
        }
        String location = values[3].trim();
        if (location.equals("")) {
            location = "Not found";
        }
        Dealer dealer = new Dealer(dealerCode, company, phoneNo, location);
        return dealer;
    }
    public Dealer[] loadDealers(String filePath) {
        int capacity = 50;
        Dealer[] tempArray = new Dealer[capacity];
        int count = 0;

        try {
            File file = new File(filePath);
            if (!file.exists()) {
                System.out.println("Warning: File not found at " + filePath);
                return new Dealer[0];
            }
            Scanner fileReader = new Scanner(file);

            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine();
                if (!line.trim().equals("")) {
                    String[] values = splitData(line);
                    Dealer part = createDealers(values);
                    if (part != null) {
                        tempArray[count] = part;
                        count++;
                    }
                }
            }

            fileReader.close();

        } catch (IOException e) {
            System.out.println("Error reading dealers file: " + e.getMessage());
        }

        Dealer[] result = new Dealer[count];
        for (int i = 0; i < count; i++) {
            result[i] = tempArray[i];
        }
        return result;
    }
}




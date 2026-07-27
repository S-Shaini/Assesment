package logic;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;
public class InventoryParser {
    public String[] splitData(String data) {
        String cleaned = data.replace("|", ",");
        cleaned = cleaned.replace(";", ",");
        String[] values = cleaned.split(",", -1);

        for (int i = 0; i < values.length; i++) {
            values[i] = values[i].trim();
        }

        if (values.length == 9) {
            boolean lastFieldIsNumber = isWholeNumber(values[8]);

            if (!lastFieldIsNumber) {
                String mergeDate = values[6] + ", " + values[7];
                String[] finalValues = new String[8];
                finalValues[0] = values[0];
                finalValues[1] = values[1];
                finalValues[2] = values[2];
                finalValues[3] = values[3];
                finalValues[4] = values[4];
                finalValues[5] = values[5];
                finalValues[6] = mergeDate;
                finalValues[7] = values[8];
                return finalValues;
            }
        }

        return values;
    }

    private boolean isWholeNumber(String text) {
        if (text.equals("")) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }

    public boolean hasLetter(String text) {
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isLetter(c)) {
                return true;
            }
        }
        return false;
    }
    public boolean isDateLike(String text) {
        if (text.equals("")) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (!Character.isDigit(c) && c != '/' && c != '-') {
                return false;
            }
        }
        return true;
    }
    public String normalizeDate(String rawDate) {
        String date = rawDate.trim();
        if (date.equals("") || date.equalsIgnoreCase("Not found")) {
            return date;
        }

        String noComma = date.replace(",", "");
        String[] words = noComma.split(" ");
        if (words.length == 3) {
            int monthFromFirstWord = monthNumberFromName(words[0]);
            if (monthFromFirstWord != -1) {
                return formatTwoDigits(words[1]) + "/" + formatTwoDigits("" + monthFromFirstWord) + "/" + words[2];
            }
        }

        char separator = '/';
        if (date.indexOf('-') != -1) {
            separator = '-';
        }
        String[] parts = date.split(separator == '-' ? "-" : "/");
        if (parts.length != 3) {
            return date;
        }

        if (parts[0].length() == 4) {
            return formatTwoDigits(parts[2]) + "/" + formatTwoDigits(parts[1]) + "/" + parts[0];
        }

        int monthFromMiddle = monthNumberFromName(parts[1]);
        if (monthFromMiddle != -1) {
            return formatTwoDigits(parts[0]) + "/" + formatTwoDigits("" + monthFromMiddle) + "/" + parts[2];
        }

        return formatTwoDigits(parts[0]) + "/" + formatTwoDigits(parts[1]) + "/" + parts[2];
    }

    private int monthNumberFromName(String text) {
        String[] months = {"jan", "feb", "mar", "apr", "may", "jun", "jul", "aug", "sep", "oct", "nov", "dec"};
        String lower = text.toLowerCase();
        for (int i = 0; i < months.length; i++) {
            if (lower.startsWith(months[i])) {
                return i + 1;
            }
        }
        return -1;
    }

    private String formatTwoDigits(String number) {
        String trimmed = number.trim();
        if (trimmed.length() == 1) {
            return "0" + trimmed;
        }
        return trimmed;
    }
    public int textToInt(String text) {
        if (text.equals("")) {
            return -1;
        }
        int result = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (!Character.isDigit(c)) {
                return -1;
            }
            int digit = c - '0';
            result = (result * 10) + digit;
        }
        return result;
    }

    public double textToDouble(String text) {
        int dotIndex = text.indexOf('.');
        if (dotIndex == -1) {
            int whole = textToInt(text);
            if (whole == -1) {
                return -1;
            }
            return whole;
        }
        String wholePart = text.substring(0, dotIndex);
        String fractionPart = text.substring(dotIndex + 1);
        int whole = textToInt(wholePart);
        int fraction = textToInt(fractionPart);
        if (whole == -1 || fraction == -1) {
            return -1;
        }
        double fractionValue = fraction;
        for (int i = 0; i < fractionPart.length(); i++) {
            fractionValue = fractionValue / 10;
        }
        return whole + fractionValue;
    }

    public SparePart createSparePart(String[] values) {
        if (values == null || values.length < 7) {
            return null;
        }
        String code = values[0].trim();
        if (code.equals("")) {
            return null;
        }
        String name = values[1].trim();
        if (name.equals("") || !hasLetter(name)) {
            return null;
        }
        String brand = values[2].trim();
        if (brand.equals("") || !hasLetter(brand)) {
            brand = "Unknown";
        }
        String price = values[3].trim();
        price = price.replace("Rs.", "");
        price = price.replace("Rs", "");
        price = price.trim();
        if (price.equals("")) {
            return null;
        }
        double finalPrice = textToDouble(price);
        if (finalPrice == -1) {
            return null;
        }

        String quantity = values[4].trim();
        if (quantity.equals("")) {
            return null;
        }
        int finalQuantity = textToInt(quantity);
        if (finalQuantity == -1) {
            return null;
        }

        String category = values[5].trim();
        if (category.equals("") || !hasLetter(category)) {
            return null;
        } else {
            category = category.toUpperCase();
        }
        String date = values[6].trim();
        if (date.equals("")) {
            date = "Not found";
        } else {
            date = normalizeDate(date);
        }

        String image = "";
        if (values.length > 7) {
            image = values[7].trim();
        }

        SparePart item = new SparePart(code, name, brand, finalPrice, finalQuantity, category, date, image);
        if (values.length > 8 && !values[8].trim().equals("")) {
            int savedThreshold = textToInt(values[8].trim());
            if (savedThreshold == -1) {
                savedThreshold = 20;
            }
            item.setLowStockThreshold(savedThreshold);
        } else {
            int threshold = 20;
            if (category.equals("BRAKES")) {
                threshold = 8;
            } else if (category.equals("ENGINE")) {
                threshold = 4;
            } else if (category.equals("ELECTRICAL")) {
                threshold = 10;
            } else if (category.equals("BODYWORK")) {
                threshold = 15;
            }
            item.setLowStockThreshold(threshold);
        }
        return item;
    }

    public SparePart[] loadInventory(String filePath) {
        SparePart[] tempArray = new SparePart[50];
        int count = 0;

        try {
            File file = new File(filePath);
            Scanner fileReader = new Scanner(file);

            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine();
                if (!line.trim().equals("")) {
                    String[] values = splitData(line);
                    SparePart part = createSparePart(values);
                    if (part != null) {
                        tempArray[count] = part;
                        count++;
                    }
                }
            }

            fileReader.close();

        } catch (IOException e) {
            System.out.println("Error reading inventory file: " + e.getMessage());
        }

        SparePart[] result = new SparePart[count];
        for (int i = 0; i < count; i++) {
            result[i] = tempArray[i];
        }
        return result;
    }
}


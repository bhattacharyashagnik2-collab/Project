import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Set;
import java.util.LinkedHashSet;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class JSONValidator {

    public static void main(String[] args) {
        // Read required fields from template.json
        Set<String> requiredFields = readRequiredFields("template.json");

        // Remove dateOfBirth from required fields (since it's optional)
        requiredFields.remove("dateOfBirth");

        String[] testFiles = {
            "input.json",
            "test_string.json",
            "test_integer.json",
            "test_date.json",
            "test_missing.json",
            "test_valid.json",
            "test_extra.json"
        };

        for (String file : testFiles) {
            System.out.println("\n=== Checking file: " + file + " ===");
            try (FileReader reader = new FileReader(file)) {
                JSONObject obj = (JSONObject) new JSONParser().parse(reader);
                StringBuilder errors = new StringBuilder();

                // 1. Check for missing required fields
                for (String field : requiredFields) {
                    if (!obj.containsKey(field)) {
                        errors.append("Missing field: ").append(field).append(". ");
                    }
                }

                // 2. Check string fields (except age and isStudent)
                if (obj.containsKey("name") && !(obj.get("name") instanceof String)) {
                    errors.append("'name' must be a string. ");
                }
                if (obj.containsKey("email") && !(obj.get("email") instanceof String)) {
                    errors.append("'email' must be a string. ");
                }
                if (obj.containsKey("phone") && !(obj.get("phone") instanceof String)) {
                    errors.append("'phone' must be a string. ");
                }
                if (obj.containsKey("address") && !(obj.get("address") instanceof String)) {
                    errors.append("'address' must be a string. ");
                }
                if (obj.containsKey("city") && !(obj.get("city") instanceof String)) {
                    errors.append("'city' must be a string. ");
                }
                if (obj.containsKey("state") && !(obj.get("state") instanceof String)) {
                    errors.append("'state' must be a string. ");
                }
                if (obj.containsKey("country") && !(obj.get("country") instanceof String)) {
                    errors.append("'country' must be a string. ");
                }

                // 3. Check age is a number
                if (obj.containsKey("age") && !(obj.get("age") instanceof Number)) {
                    errors.append("'age' must be a number. ");
                }

                // 4. Check isStudent is a boolean
                if (obj.containsKey("isStudent") && !(obj.get("isStudent") instanceof Boolean)) {
                    errors.append("'isStudent' must be a boolean. ");
                }

                // 5. Check dateOfBirth is a string in YYYY-MM-DD format (if present)
                if (obj.containsKey("dateOfBirth")) {
                    Object dob = obj.get("dateOfBirth");
                    if (!(dob instanceof String) || !isValidDate((String) dob)) {
                        errors.append("'dateOfBirth' must be a string in YYYY-MM-DD format. ");
                    }
                }

                // 6. Check for extra fields (by iterating all keys)
                for (Object keyObj : obj.keySet()) {
                    String key = (String) keyObj;
                    boolean isRequired = requiredFields.contains(key) || key.equals("dateOfBirth");
                    if (!isRequired) {
                        errors.append("Extra field found: ").append(key).append(". ");
                    }
                }

                if (errors.length() == 0) {
                    System.out.println("✅ Valid JSON: " + obj.toJSONString());
                } else {
                    System.out.println("❌ Invalid JSON: " + errors.toString());
                }
            } catch (ParseException e) {
                System.out.println("❌ Invalid JSON syntax: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("❌ Error reading file: " + e.getMessage());
            }
        }
    }

    private static Set<String> readRequiredFields(String templateFile) {
        Set<String> fields = new LinkedHashSet<>();
        try (FileReader reader = new FileReader(templateFile)) {
            JSONObject template = (JSONObject) new JSONParser().parse(reader);
            fields.addAll(template.keySet());
        } catch (Exception e) {
            System.out.println("❌ Error reading template: " + e.getMessage());
        }
        return fields;
    }

    private static boolean isValidDate(String dateStr) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            sdf.setLenient(false);
            sdf.parse(dateStr);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}


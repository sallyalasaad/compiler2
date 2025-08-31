package SymbolTable;

import java.util.*;

public class CssPropertySymbolTable {
    private Map<String, Map<String, String>> ruleMap;
    private final Map<String, Map<String, String>> table = new HashMap<>();
    public CssPropertySymbolTable() {
        ruleMap = new HashMap<>();
    }


    public boolean addProperty(String selector, String property, String value) {
        Map<String, String> properties = table.computeIfAbsent(selector, k -> new HashMap<>());
        if (properties.containsKey(property)) {
            String existingValue = properties.get(property);
            if (!existingValue.equals(value)) {
                return true;
            } else {
                return false;
            }
        }
        properties.put(property, value);
        return false;
    }

    public void printSymbolTable() {
        System.out.println("=== Symbol Table css ===");
        for (Map.Entry<String, Map<String, String>> selectorEntry : table.entrySet()) {
            System.out.println("Selector: " + selectorEntry.getKey());
            for (Map.Entry<String, String> propertyEntry : selectorEntry.getValue().entrySet()) {
                String prop = propertyEntry.getKey().trim();
                String val = propertyEntry.getValue().trim().replaceAll("\\s+", " ");
                System.out.println("  " + prop + " : " + val);
            }
        }

        System.out.println("=============================");
    }

}

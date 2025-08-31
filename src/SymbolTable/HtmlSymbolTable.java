package SymbolTable;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class HtmlSymbolTable {

    private final Map<String, Integer> classDefinitions = new HashMap<>();


    public Integer addClassDefinition(String className, int lineNumber) {
        return classDefinitions.putIfAbsent(className, lineNumber);
    }

    public boolean hasClassDefinition(String className) {
        return classDefinitions.containsKey(className);
    }

    public Map<String, Integer> getClassDefinitions() {
        return Collections.unmodifiableMap(classDefinitions);
    }


    public void printSymbolTable() {
        System.out.println("=== HTML Class Symbol Table ===");
        if (!classDefinitions.isEmpty()) {
            for (var entry : classDefinitions.entrySet()) {
                System.out.println("Class: " + entry.getKey() + " defined at line " + entry.getValue());
            }
        } else {
            System.out.println("No class definitions found.");
        }
        System.out.println("===============================");
    }
}

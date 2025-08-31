package SymbolTable;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class SelectorSymbolTable {


    private final Map<String, Integer> table;

    public SelectorSymbolTable() {
        table = new HashMap<>();
    }


    public void addSelector(String selector) {
        table.put(selector, table.getOrDefault(selector, 0) + 1);
    }


    public boolean containsSelector(String selector) {
        return table.containsKey(selector);
    }


    public int getCount(String selector) {
        return table.getOrDefault(selector, 0);
    }


    public Set<String> getAllSelectors() {
        return table.keySet();
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Selector Symbol Table:\n");
        for (Map.Entry<String, Integer> entry : table.entrySet()) {
            sb.append(entry.getKey()).append(" => Count: ").append(entry.getValue()).append("\n");
        }
        return sb.toString();
    }
}

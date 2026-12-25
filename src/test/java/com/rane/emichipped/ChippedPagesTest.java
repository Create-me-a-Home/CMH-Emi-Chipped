package com.rane.emichipped;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ChippedPagesTest {
    private static Map<String, List<String>> oldRecipes(List<String> items) {
        Map<String, List<String>> recipes = new LinkedHashMap<>();
        for (String input : items) {
            List<String> outputs = new ArrayList<>();
            for (String output : items) {
                if (!output.equals(input)) {
                    outputs.add(output);
                }
            }
            if (!outputs.isEmpty()) {
                recipes.put(input, outputs);
            }
        }
        return recipes;
    }

    @Test
    void pagesPreserveOldRecipeGroupsAndItems() {
        for (int size = 0; size <= 40; size++) {
            List<String> items = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                items.add("item" + i);
            }
            Map<String, List<String>> old = oldRecipes(items);
            List<List<String>> pages = ChippedPages.pages(items, ChippedPages.PAGE_SIZE);
            assertEquals(old.isEmpty(), pages.isEmpty(), "size " + size);

            Set<String> oldOutputs = new HashSet<>();
            old.values().forEach(oldOutputs::addAll);
            Set<String> newOutputs = new HashSet<>();
            pages.forEach(newOutputs::addAll);
            assertEquals(oldOutputs, newOutputs, "size " + size);
            assertEquals(size < 2 ? Set.of() : new HashSet<>(items), newOutputs, "size " + size);

            Set<String> oldInputs = old.keySet();
            Set<String> newInputs = pages.isEmpty() ? Set.of() : new HashSet<>(items);
            assertEquals(oldInputs, newInputs, "size " + size);

            List<String> flattened = new ArrayList<>();
            for (List<String> page : pages) {
                assertTrue(page.size() >= 1 && page.size() <= ChippedPages.PAGE_SIZE);
                flattened.addAll(page);
            }
            assertEquals(size < 2 ? List.of() : items, flattened, "size " + size);
        }
    }

    @Test
    void rejectsZeroPageSize() {
        assertThrows(IllegalArgumentException.class, () -> ChippedPages.pages(List.of("a", "b"), 0));
    }
}

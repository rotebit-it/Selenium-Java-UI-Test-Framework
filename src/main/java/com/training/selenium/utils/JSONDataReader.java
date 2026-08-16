package com.training.selenium.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;

import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * Day 7: Hybrid framework - JSON test data handling.
 * Deserializes a JSON array file straight into a List of POJOs using
 * Jackson's ObjectMapper - the natural fit for nested test data (e.g. an
 * order with items + address + payment details) that a flat CSV can't
 * represent cleanly.
 */
public class JSONDataReader {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static <T> List<T> readJSONList(String filePath, Class<T> clazz) {
        try {
            CollectionType listType = mapper.getTypeFactory().constructCollectionType(List.class, clazz);
            return mapper.readValue(new File(filePath), listType);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read/parse JSON file: " + filePath, e);
        }
    }

    public static <T> T readJSONObject(String filePath, Class<T> clazz) {
        try {
            return mapper.readValue(new File(filePath), clazz);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read/parse JSON file: " + filePath, e);
        }
    }

    /** Turns a List<T> into the Object[][] shape TestNG's @DataProvider expects. */
    public static <T> Object[][] toDataProviderArray(List<T> items) {
        Object[][] data = new Object[items.size()][1];
        for (int i = 0; i < items.size(); i++) {
            data[i][0] = items.get(i);
        }
        return data;
    }
}

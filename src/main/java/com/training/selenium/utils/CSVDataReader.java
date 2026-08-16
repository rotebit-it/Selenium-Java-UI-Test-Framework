package com.training.selenium.utils;

import com.opencsv.CSVReader;

import java.io.FileReader;
import java.io.IOException;
import java.util.List;

/**
 * Day 7: Hybrid framework - CSV test data handling.
 * Reads a CSV file (first row = header, skipped) and returns the rows as
 * Object[][], the exact shape TestNG's @DataProvider expects.
 */
public class CSVDataReader {

    public static Object[][] readCSV(String filePath) {
        try (CSVReader reader = new CSVReader(new FileReader(filePath))) {
            List<String[]> rows = reader.readAll();

            // skip the header row
            Object[][] data = new Object[rows.size() - 1][];
            for (int i = 1; i < rows.size(); i++) {
                data[i - 1] = rows.get(i);
            }
            return data;
        } catch (IOException e) {
            throw new RuntimeException("Failed to read CSV file: " + filePath, e);
        } catch (com.opencsv.exceptions.CsvException e) {
            throw new RuntimeException("Failed to parse CSV file: " + filePath, e);
        }
    }
}

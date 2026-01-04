package com.redbus.utils;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.FileReader;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class TestDataReader {
    public static List<String[]> readSearchData(String filename) {
        List<String[]> data = new ArrayList<>();
        try (FileReader reader = new FileReader(Paths.get("src/test/resources/testdata", filename).toFile());
             CSVParser parser = CSVParser.parse(reader, CSVFormat.DEFAULT.withHeader())) {
            for (CSVRecord record : parser) {
                data.add(new String[]{record.get("source"), record.get("destination"), record.get("date")});
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to read CSV: " + filename, e);
        }
        return data;
    }
}
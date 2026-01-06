package com.parabank.provider;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.testng.annotations.DataProvider;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.List;
import java.util.Objects;

public class UserProvider {
    @DataProvider
    public Object[][] getCSV() {
        Object[][] data;

        try (Reader in = new InputStreamReader(Objects.requireNonNull(this.getClass().getClassLoader().getResourceAsStream("Data.csv")))) {
            CSVParser csvRecords = CSVFormat.DEFAULT.withFirstRecordAsHeader().parse(in);
            List<CSVRecord> csvRecords1 = csvRecords.getRecords();
            int recordCount = csvRecords1.size();
            data = new Object[recordCount][1];
            csvRecords1.stream()
                    .forEach(csvRecord -> {
                        int colSize = csvRecord.size();
                        Object[] row = new Object[colSize];
                        for (int i = 0; i < colSize; i++) {
                            row[i] = csvRecord.get(i);
                        }
                        data[(int) (csvRecord.getRecordNumber() - 1)] = row;
                    });
            return data;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return new Object[0][];
    }
    @DataProvider
    public Object[][] getLogin() {
        Object[][] data;

        try (Reader in = new InputStreamReader(Objects.requireNonNull(this.getClass().getClassLoader().getResourceAsStream("Data.csv")))) {
            CSVParser csvRecords = CSVFormat.DEFAULT.withFirstRecordAsHeader().parse(in);
            List<CSVRecord> csvRecords1 = csvRecords.getRecords();
            int recordCount = csvRecords1.size();
            data = new Object[recordCount][1];
            csvRecords1.stream()
                    .forEach(csvRecord -> {
                        //int colSize = csvRecord.size();
                        Object[] row = new Object[2];
//                        for (int i = 0; i < 2; i++) {
//                            row[i] = csvRecord.get(i);
//                        }
                        row[0]=csvRecord.get("username");
                        row[1]=csvRecord.get("password");
                        data[(int) (csvRecord.getRecordNumber() - 1)] = row;
                    });
            return data;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return new Object[0][];
    }
}

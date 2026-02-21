package db.migration;

import com.moniepointdreamdevscodechallenge.util.TypeParser;
import com.opencsv.CSVReader;
import org.flywaydb.core.api.migration.BaseJavaMigration;
import org.flywaydb.core.api.migration.Context;

import java.io.InputStreamReader;
import java.sql.PreparedStatement;

import java.util.UUID;

public class V3__Seed_CsvData_Into_Merchant_activities_Table extends BaseJavaMigration {

    @Override
    public void migrate(Context context) throws Exception {

        var input = Thread.currentThread()
                .getContextClassLoader()
                .getResourceAsStream("data/activities_20240101.csv"); // no leading slash


        if (input == null) {
            throw new IllegalStateException("CSV file not found: /data/activities_20240101.csv");
        }



        try(CSVReader csvReader = new CSVReader(new InputStreamReader(input));) {
            csvReader.readNext();

            String sqlQuery = "INSERT INTO merchant_activities (event_id, merchant_id, event_timestamp, product, event_type, amount, status, channel, region, merchant_tier) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement preparedStatement = context.getConnection().prepareStatement(sqlQuery);

            String[] line;
            while ((line = csvReader.readNext()) != null) {
                preparedStatement.setObject(1,  UUID.fromString(line[0]));
                preparedStatement.setString(2, line[1]);
                preparedStatement.setTimestamp(3, TypeParser.parseTimestamp(line[2]));
                preparedStatement.setString(4, line[3]);
                preparedStatement.setString(5, line[4]);
                preparedStatement.setBigDecimal(6, TypeParser.parseSafe(line[5]));
                preparedStatement.setString(7, line[6]);
                preparedStatement.setString(8, line[7]);
                preparedStatement.setString(9, line[8]);
                preparedStatement.setString(10, line[9]);
                preparedStatement.addBatch();
            }
              preparedStatement.executeBatch();
        }
    }
}

package db;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SchemaInitializer {

    public static void ensureSchema() {
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS flights (" +
                    "id INT PRIMARY KEY AUTO_INCREMENT, " +
                    "flight_number VARCHAR(50) UNIQUE NOT NULL, " +
                    "source VARCHAR(50) NOT NULL, " +
                    "destination VARCHAR(50) NOT NULL, " +
                    "departure_time VARCHAR(50) NOT NULL, " +
                    "seats INT NOT NULL, " +
                    "price DOUBLE DEFAULT 0)"
            );

            stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS bookings (" +
                    "booking_id INT PRIMARY KEY AUTO_INCREMENT, " +
                    "passenger_name VARCHAR(50) NOT NULL, " +
                    "flight_id INT NOT NULL, " +
                    "seats_booked INT NOT NULL DEFAULT 1, " +
                    "total DOUBLE NOT NULL DEFAULT 0)"
            );

            addColumnIfMissing(conn, "flights", "flight_number",
                    "ALTER TABLE flights ADD COLUMN flight_number VARCHAR(50) UNIQUE");
            addColumnIfMissing(conn, "flights", "departure_time",
                    "ALTER TABLE flights ADD COLUMN departure_time VARCHAR(50) NOT NULL DEFAULT 'TBD'");
            addColumnIfMissing(conn, "flights", "price",
                    "ALTER TABLE flights ADD COLUMN price DOUBLE NOT NULL DEFAULT 0");
            addColumnIfMissing(conn, "bookings", "seats_booked",
                    "ALTER TABLE bookings ADD COLUMN seats_booked INT NOT NULL DEFAULT 1");

            ensureNotNullDefaults(stmt, conn);
            ensureBookingForeignKey(stmt, conn);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to initialize database schema: " + e.getMessage(), e);
        }
    }

    private static void addColumnIfMissing(Connection conn, String tableName, String columnName, String alterSql)
            throws SQLException {
        DatabaseMetaData metaData = conn.getMetaData();
        try (ResultSet columns = metaData.getColumns(conn.getCatalog(), null, tableName, columnName)) {
            if (!columns.next()) {
                try (Statement stmt = conn.createStatement()) {
                    stmt.executeUpdate(alterSql);
                }
            }
        }
    }

    private static void ensureNotNullDefaults(Statement stmt, Connection conn) throws SQLException {
        if (columnExists(conn, "flights", "flight_number")) {
            stmt.executeUpdate("UPDATE flights SET flight_number = CONCAT('FL', id) WHERE flight_number IS NULL OR flight_number = ''");
            stmt.executeUpdate("ALTER TABLE flights MODIFY COLUMN flight_number VARCHAR(50) NOT NULL");
        }

        if (columnExists(conn, "flights", "departure_time")) {
            stmt.executeUpdate("UPDATE flights SET departure_time = 'TBD' WHERE departure_time IS NULL OR departure_time = ''");
            stmt.executeUpdate("ALTER TABLE flights MODIFY COLUMN departure_time VARCHAR(50) NOT NULL");
        }

        if (columnExists(conn, "bookings", "seats_booked")) {
            stmt.executeUpdate("UPDATE bookings SET seats_booked = 1 WHERE seats_booked IS NULL OR seats_booked <= 0");
            stmt.executeUpdate("ALTER TABLE bookings MODIFY COLUMN seats_booked INT NOT NULL DEFAULT 1");
        }

        if (columnExists(conn, "flights", "price")) {
            stmt.executeUpdate("UPDATE flights SET price = 0 WHERE price IS NULL OR price < 0");
            stmt.executeUpdate("ALTER TABLE flights MODIFY COLUMN price DOUBLE NOT NULL DEFAULT 0");
        }
    }

    private static void ensureBookingForeignKey(Statement stmt, Connection conn) throws SQLException {
        DatabaseMetaData metaData = conn.getMetaData();
        try (ResultSet foreignKeys = metaData.getImportedKeys(conn.getCatalog(), null, "bookings")) {
            while (foreignKeys.next()) {
                if ("flight_id".equalsIgnoreCase(foreignKeys.getString("FKCOLUMN_NAME"))) {
                    return;
                }
            }
        }
        stmt.executeUpdate("ALTER TABLE bookings ADD CONSTRAINT fk_bookings_flight FOREIGN KEY (flight_id) REFERENCES flights(id)");
    }

    private static boolean columnExists(Connection conn, String tableName, String columnName) throws SQLException {
        DatabaseMetaData metaData = conn.getMetaData();
        try (ResultSet columns = metaData.getColumns(conn.getCatalog(), null, tableName, columnName)) {
            return columns.next();
        }
    }
}

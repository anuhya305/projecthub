package task33;

import java.sql.*;

public class FullJDBCStackEngine {
    private static final String CONNECTION_STRING = "jdbc:sqlite:academic_records.db";

    public static void main(String[] args) {
        try (Connection databaseConnection = DriverManager.getConnection(CONNECTION_STRING)) {
            System.out.println("Database connection established.");
            
            // 31. DB Schema Initialization via Standard Statements
            try (Statement statement = databaseConnection.createStatement()) {
                statement.execute("""
                    CREATE TABLE IF NOT EXISTS elements_ledger (
                        uid INTEGER PRIMARY KEY, 
                        profile_name TEXT, 
                        liquidity REAL
                    );
                """);
            }

            // 32. Inserting & Updating records leveraging secure Parameterized Queries
            String parametersPipeline = "INSERT OR REPLACE INTO elements_ledger(uid, profile_name, liquidity) VALUES(?, ?, ?);";
            try (PreparedStatement preparedStatement = databaseConnection.prepareStatement(parametersPipeline)) {
                preparedStatement.setInt(1, 101);
                preparedStatement.setString(2, "Alice Rogers");
                preparedStatement.setDouble(3, 12500.50);
                preparedStatement.executeUpdate();

                preparedStatement.setInt(1, 102);
                preparedStatement.setString(2, "Bob Vance");
                preparedStatement.setDouble(3, 4300.00);
                preparedStatement.executeUpdate();
            }

            // 33. Transaction Isolation, Atomic State Control Boundaries, and Rollback Operations
            databaseConnection.setAutoCommit(false); // Disengage automated structural checkpoints
            try (Statement operationalStatement = databaseConnection.createStatement()) {
                // Execute a simulation balancing liquidity transactions between entity accounts
                operationalStatement.executeUpdate("UPDATE elements_ledger SET liquidity = liquidity - 500 WHERE uid = 101;");
                operationalStatement.executeUpdate("UPDATE elements_ledger SET liquidity = liquidity + 500 WHERE uid = 102;");
                
                databaseConnection.commit(); // Finalize ledger tracking states atomically
                System.out.println("Atomic transaction sets validated and committed.");
            } catch (SQLException executionAnomaly) {
                System.err.println("Anomaly discovered during operational state shifts. Reverting fields via Rollback.");
                databaseConnection.rollback();
            }

            // Retrieval and data projection sequence
            try (Statement validationQuery = databaseConnection.createStatement();
                 ResultSet resultsCollector = validationQuery.executeQuery("SELECT * FROM elements_ledger;")) {
                while (resultsCollector.next()) {
                    System.out.println("UID: " + resultsCollector.getInt("uid") +
                                       " | Profile: " + resultsCollector.getString("profile_name") +
                                       " | Account Liquidity: $" + resultsCollector.getDouble("liquidity"));
                }
            }
        } catch (SQLException globalDatabaseFault) {
            globalDatabaseFault.printStackTrace();
        }
    }
}

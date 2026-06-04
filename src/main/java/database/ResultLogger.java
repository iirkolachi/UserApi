package database;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class ResultLogger {

    public static void saveResult(String testName, String status, long durationMs) {
        String sql = """
                INSERT INTO test_results (test_name, status, execution_time, duration_ms)
                VALUES (?, ?, CURRENT_TIMESTAMP, ?)
                ON CONFLICT(test_name)
                DO UPDATE SET
                    status = excluded.status,
                    execution_time = CURRENT_TIMESTAMP,
                    duration_ms = excluded.duration_ms
                """;

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, testName);
            ps.setString(2, status);
            ps.setLong(3, durationMs);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("Failed to save test result for " + testName, e);
        }
    }
}

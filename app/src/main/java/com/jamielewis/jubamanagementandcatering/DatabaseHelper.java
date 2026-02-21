package com.jamielewis.jubamanagementandcatering;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DatabaseHelper {

    public Connection connectToMySQL() {
        try {
            String url = "jdbc:mysql://localhost:3306/jubamanagement";
            String user = "root";
            String password = "";
            Connection conn = DriverManager.getConnection(url, user, password);
            return conn;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void saveRegistration(int eventId, int participantId) {
        try {
            Connection conn = connectToMySQL();
            conn.setAutoCommit(false);

            PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO registrations (event_id, participant_id) VALUES (?, ?)");
            stmt.setInt(1, eventId);
            stmt.setInt(2, participantId);
            stmt.executeUpdate();

            conn.commit();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

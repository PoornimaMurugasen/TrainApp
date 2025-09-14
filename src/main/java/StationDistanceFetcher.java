
    import java.sql.*;
import java.util.*;

    public class StationDistanceFetcher {
        private static final String DB_URL = "jdbc:mysql://localhost:3306/train_db";
        private static final String USER = "root";
        private static final String PASSWORD = "Tharak";

        public static Map<String, Integer> fetchDistances(String trainTable) throws SQLException {
            Map<String, Integer> distanceMap = new HashMap<>();
            Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
            String query = "SELECT station_code, distance FROM " + trainTable;
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                distanceMap.put(rs.getString("station_code"), rs.getInt("distance"));
            }

            conn.close();
            return distanceMap;
        }
    }



import java.sql.SQLException;
import java.util.*;

public class TrainMergerApp {
    public static void main(String[] args) {
        try {
            Scanner scanner = new Scanner(System.in);

            // Read inputs
            String trainAInput = scanner.nextLine(); // e.g. TRAIN_A ENGINE NDL NDL KRN
            String trainBInput = scanner.nextLine(); // e.g. TRAIN_B ENGINE NJP GHY PTA

            List<String> trainABogies = new ArrayList<>(Arrays.asList(trainAInput.trim().split(" ")));
            List<String> trainBBogies = new ArrayList<>(Arrays.asList(trainBInput.trim().split(" ")));

            // ✅ Remove "TRAIN_A"/"TRAIN_B"
            if (!trainABogies.isEmpty()) trainABogies.remove(0);
            if (!trainBBogies.isEmpty()) trainBBogies.remove(0);

            // ✅ Ensure ENGINE is present, then remove it
            if (trainABogies.isEmpty() || trainBBogies.isEmpty() ||
                    !trainABogies.get(0).equals("ENGINE") || !trainBBogies.get(0).equals("ENGINE")) {
                System.out.println("Invalid input. ENGINE must be present as the first bogie.");
                return;
            }

            // Remove ENGINE
            trainABogies.remove(0);
            trainBBogies.remove(0);

            // Create Train objects
            Train trainA = new Train("TRAIN_A", trainABogies);
            Train trainB = new Train("TRAIN_B", trainBBogies);

            // Fetch distances from StationDistanceFetcher
            Map<String, Integer> trainADistanceMap = StationDistanceFetcher.fetchDistances("TrainAStations");
            Map<String, Integer> trainBDistanceMap = StationDistanceFetcher.fetchDistances("TrainBStations");

            // Merge distances
            Map<String, Integer> combinedDistanceMap = new HashMap<>(trainADistanceMap);
            combinedDistanceMap.putAll(trainBDistanceMap); // B overwrites duplicates like HYB, NGP

            // Get arrivals after HYB
            List<String> arrivalA = TrainMerger.getArrivalOrder(trainA, combinedDistanceMap);
            List<String> arrivalB = TrainMerger.getArrivalOrder(trainB, combinedDistanceMap);

            System.out.println("ARRIVAL TRAIN_A ENGINE" + (arrivalA.isEmpty() ? "" : " " + String.join(" ", arrivalA)));
            System.out.println("ARRIVAL TRAIN_B ENGINE" + (arrivalB.isEmpty() ? "" : " " + String.join(" ", arrivalB)));

            if (arrivalA.isEmpty() && arrivalB.isEmpty()) {
                System.out.println("DEPARTURE TRAIN_AB JOURNEY_ENDED");
            } else {
                List<String> departure = TrainMerger.getDepartureOrder(arrivalA, arrivalB, combinedDistanceMap);
                System.out.println("DEPARTURE TRAIN_AB ENGINE ENGINE " + String.join(" ", departure));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

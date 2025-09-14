
import java.util.*;
        import java.util.stream.Collectors;

public class TrainMerger {

    private static final String HYDERABAD = "HYB";

    public static List<String> getArrivalOrder(Train train, Map<String, Integer> distanceMap) {
        List<String> result = new ArrayList<>();
        result.add("ENGINE");

        for (String bogie : train.getBogies()) {
            if (distanceMap.containsKey(bogie) && distanceMap.get(bogie) > distanceMap.get(HYDERABAD)) {
                result.add(bogie);
            }
        }

        return result;
    }

    public static List<String> getDepartureOrder(List<String> trainABogies, List<String> trainBBogies,
                                                 Map<String, Integer> fullDistanceMap) {
        List<String> merged = new ArrayList<>();
        merged.add("ENGINE");
        merged.add("ENGINE");

        // Combine all bogies
        List<String> combined = new ArrayList<>();
        combined.addAll(trainABogies.subList(1, trainABogies.size()));
        combined.addAll(trainBBogies.subList(1, trainBBogies.size()));

        // Sort descending by distance
        combined.sort((a, b) -> fullDistanceMap.get(b) - fullDistanceMap.get(a));

        merged.addAll(combined);
        return merged;
    }
}

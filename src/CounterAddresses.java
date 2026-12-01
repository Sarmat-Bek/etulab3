import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class CounterAddresses {
    public Map<Address, Integer> countAddresses(List<Address> addresses) {
        Map<Address, Integer> counts = new HashMap<>();

        for (Address address : addresses) {
            counts.put(address, counts.getOrDefault(address, 0) + 1);
        }

        return counts;
    }
    public void printDuplicates(Map<Address, Integer> counts) {
        boolean found = false;

        for (Map.Entry<Address, Integer> entry : counts.entrySet()) {
            if (entry.getValue() > 1) {
                Address address = entry.getKey();
                int count = entry.getValue();

                System.out.println(
                        address.getCity() + " | " +
                                address.getStreet() + " | " +
                                address.getHouse() + " | " +
                                address.getFloor() +
                                " | Повторений: " + count
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("Дубликаты не найдены.");
        }
    }
    public Map<String, int[]> countFloorsByCity(List<Address> addresses) {
        Map<String, int[]> floorStatistics = new HashMap<>();

        for (Address address : addresses) {
            String city = address.getCity();
            int floor = address.getFloor();
            int[] counts = floorStatistics.computeIfAbsent(city, key -> new int[5]);
            if (floor >= 1 && floor <= 5) {
                counts[floor - 1]++;
            }
        }

        return floorStatistics;
    }
    public void printFloorStatistics(Map<String, int[]> floorStatistics) {
        for (Map.Entry<String, int[]> entry : floorStatistics.entrySet()) {
            String city = entry.getKey();
            int[] counts = entry.getValue();

            System.out.println("Статистика этажей для города: " + city);
            for (int i = 0; i < counts.length; i++) {
                System.out.println("Этаж " + (i + 1) + ": " + counts[i] + " зданий");
            }
            System.out.println();
        }
    }
}

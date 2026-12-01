
import java.io.IOException;
import java.util.List;
import java.util.Scanner;
import java.util.Map;
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        CounterAddresses counter = new CounterAddresses();

        while (true) {
            System.out.println("Введите путь к файлу или exit для выхода:");

            String filePath = scanner.nextLine().trim();

            if (filePath.equalsIgnoreCase("exit")) {
                System.out.println("Программа завершена.");
                break;
            }

            // Выбираем парсер
            AddressParser addressParser;

            if (filePath.toLowerCase().endsWith(".xml")) {
                addressParser = new XmlAddressParser();
            } else if (filePath.toLowerCase().endsWith(".csv")) {
                addressParser = new CsvAddressParser();
            } else {
                System.out.println("Неподдерживаемый формат файла.");
                continue;
            }

            try {
                long startTime = System.nanoTime();

                List<Address> addresses = addressParser.parse(filePath);

                System.out.println("Количество найденных адресов: " + addresses.size());

                Map<Address, Integer> counts = counter.countAddresses(addresses);
                counter.printDuplicates(counts);

                Map<String, int[]> floorStatistics =
                        counter.countFloorsByCity(addresses);

                counter.printFloorStatistics(floorStatistics);

                long endTime = System.nanoTime();
                long duration = (endTime - startTime) / 1_000_000;

                System.out.println("Время обработки файла: " + duration + " мс");

            } catch (IOException e) {
                System.out.println("Ошибка обработки файла: " + e.getMessage());
            }
        }
    }
}
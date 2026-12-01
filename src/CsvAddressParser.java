import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CsvAddressParser implements AddressParser {
    @Override
    public List<Address> parse(String filePath) throws IOException {
        List<Address> addresses = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new java.io.FileReader(filePath), 8192)) {
            String line = reader.readLine(); // читаем первую строку с заголовками

            while ((line = reader.readLine()) != null) {
                if(line.isBlank()) {
                    continue;
                }
                String[] parts = line.split(";");

                String city = parts[0].replace("\"", "");
                String street = parts[1].replace("\"", "");

                int house = Integer.parseInt(parts[2].replace("\"", ""));
                int floor = Integer.parseInt(parts[3].replace("\"", ""));

                Address address = new Address(city, street, house, floor);
                addresses.add(address);
            }
        }
        catch (IOException e) {
            throw new IOException("Ошибка при чтении CSV файла: " + e.getMessage(), e);
        }

        return addresses;
    }
}

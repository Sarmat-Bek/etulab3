import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CsvAddressParser implements AddressParser {
    @Override
    public List<Address> parse(String filePath) throws IOException {
        List<Address> addresses = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new java.io.FileReader(filePath));
        String line;

        return null;
    }
}

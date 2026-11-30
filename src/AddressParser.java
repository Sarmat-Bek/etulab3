import javax.xml.stream.XMLStreamException;
import java.io.IOException;
import java.util.List;

public interface AddressParser {
    List<Address> parse(String filePath) throws IOException, IOException, XMLStreamException;
}

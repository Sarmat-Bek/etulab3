import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamReader;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.XMLStreamException;
import java.io.InputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
public class XmlAddressParser implements AddressParser {

    @Override
    public List<Address> parse(String filePath) throws IOException {
        List<Address> addresses = new ArrayList<>();

        XMLInputFactory factory = XMLInputFactory.newInstance();
        factory.setProperty(XMLInputFactory.SUPPORT_DTD, false);
        factory.setProperty("javax.xml.stream.isSupportingExternalEntities", false);
        try (InputStream input = Files.newInputStream(Path.of(filePath))) {
            XMLStreamReader reader = factory.createXMLStreamReader(input);
            while (reader.hasNext()) {
                int event = reader.next();
                if (event == XMLStreamConstants.START_ELEMENT) {
                    if (reader.getLocalName().equals("item")) {
                        String city = reader.getAttributeValue(null, "city");
                        String street = reader.getAttributeValue(null, "street");
                        int house = Integer.parseInt(reader.getAttributeValue(null, "house"));
                        int floor = Integer.parseInt(reader.getAttributeValue(null, "floor"));
                        Address address = new Address(city, street, house, floor);
                        addresses.add(address);

                    }
                }
            }
            reader.close();
        }
        catch (XMLStreamException e) {
            throw new IOException("Ошибка при обработке XML: " + e.getMessage(), e);
        }
        return addresses;
    }
}

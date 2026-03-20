package se.yrgo.schedule.formatter;

import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import se.yrgo.schedule.model.Assignment;
import java.io.StringWriter;
import java.util.List;

public class XmlFormatter implements Formatter {
    @Override
    public String format(List<Assignment> assignments) {
        if (assignments.isEmpty()) {
            return "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<schedules></schedules>\n";
        }

        try {
            DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder docBuilder = docFactory.newDocumentBuilder();
            Document doc = docBuilder.newDocument();

            Element rootElement = doc.createElement("schedules");
            doc.appendChild(rootElement);

            for (Assignment assignment : assignments) {
                Element schedule = doc.createElement("schedule");
                schedule.setAttribute("date", assignment.date());
                rootElement.appendChild(schedule);

                Element school = doc.createElement("school");
                schedule.appendChild(school);

                Element schoolName = doc.createElement("school_name");
                schoolName.appendChild(doc.createTextNode(assignment.school().name()));
                school.appendChild(schoolName);

                Element address = doc.createElement("address");
                address.appendChild(doc.createTextNode(assignment.school().address()));
                school.appendChild(address);

                Element substitute = doc.createElement("substitute");
                schedule.appendChild(substitute);

                Element name = doc.createElement("name");
                name.appendChild(doc.createTextNode(assignment.teacher().name()));
                substitute.appendChild(name);
            }

            StringWriter xml = new StringWriter();
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();

            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty("{http://xml.apache.org}indent-amount", "2");

            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(xml);
            transformer.transform(source, result);

            return xml.toString();

        } catch (ParserConfigurationException | TransformerException e) {
            return "XML Error";
        }
    }
}

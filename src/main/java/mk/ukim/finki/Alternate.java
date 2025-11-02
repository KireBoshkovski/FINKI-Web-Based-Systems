package mk.ukim.finki;

import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Resource;
import org.apache.jena.vocabulary.VCARD;

import java.io.InputStream;

public class Alternate {
    public static void main(String[] args) {

        InputStream in = Alternate.class.getResourceAsStream("/pretty.xml");

        Model model = ModelFactory.createDefaultModel();
        model.read(in, null, "RDF/XML-ABBREV");
        model.write(System.out, "TTL");

        Resource resource = model.getResource("https://github.com/KireBoshkovski");

        System.out.println("Resource URI: " + resource.getURI());
        System.out.println("Full name: " + resource.getProperty(VCARD.FN).getString());
        System.out.println("Email: " + resource.getProperty(VCARD.EMAIL).getString());
        System.out.println("Organization: " + resource.getProperty(VCARD.Orgname).getString());
    }
}

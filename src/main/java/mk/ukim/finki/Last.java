package mk.ukim.finki;

import org.apache.jena.rdf.model.*;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class Last {
    public static void main(String[] args) {
        InputStream in = Alternate.class.getResourceAsStream("/hifm-dataset.ttl");

        Model model = ModelFactory.createDefaultModel();
        model.read(in, null, "TTL");

//        model.write(System.out, "RDF/XML-ABBREV");

        String drugBankOnt = "http://wifo5-04.informatik.uni-mannheim.de/drugbank/resource/drugbank/";
        Property drugName = model.createProperty(drugBankOnt + "genericName");

        String ontology = "http://purl.org/net/hifm/ontology#";
        Property priceWithVAT = model.createProperty(ontology + "refPriceWithVAT");
        Property similar = model.createProperty(ontology + "similarTo");
        Property id = model.createProperty(ontology + "id");

        List<String> drugs = new ArrayList<>();
        model.listStatements(null, drugName, (RDFNode) null).forEachRemaining(statement ->
                drugs.add(statement.getObject().asLiteral().getString()));

//        System.out.println("Number of drugs: " + drugs.size() + "\n");
//        drugs.stream().sorted().forEach(System.out::println);

        int targetId = 98175;
        Resource subject = model.listSubjectsWithProperty(id, model.createTypedLiteral(targetId)).nextResource();

        System.out.println("Listing all properties for: " + subject.getURI());
        subject.listProperties().forEachRemaining(statement -> {
            RDFNode object = statement.getObject();

            if (object.isLiteral()) {
                System.out.println(statement.getPredicate().getLocalName() + " → \"" + object.asLiteral().getString() + "\"");
            } else if (object.isResource()) {
                System.out.println(statement.getPredicate().getLocalName() + " → " + object.asResource().getURI());
            }
        });

        System.out.println("\nListing similar drugs with: " + subject.getURI());
        subject.listProperties(similar).forEachRemaining(statement -> {
            RDFNode obj = statement.getObject();
            if (obj.isResource()) {
                System.out.println("→ " + obj.asResource().getURI());
            } else {
                System.out.println("→ " + obj.toString());
            }
        });

        System.out.println("\nListing similar drugs with ordered by price: " + subject.getURI());
        subject.listProperties(similar).forEachRemaining(statement -> {
            Resource obj = statement.getObject().asResource();
            int price = obj.getProperty(priceWithVAT).getInt();
            System.out.println(obj.getURI() + " - $" + price);
        });
    }
}

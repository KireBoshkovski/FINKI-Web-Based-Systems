package mk.ukim.finki;

import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.RDFNode;
import org.apache.jena.rdf.model.Resource;
import org.apache.jena.vocabulary.VCARD;

public class Main {
    public static void main(String[] args) {
        Model model = ModelFactory.createDefaultModel();

        Resource resource = model.createResource("https://github.com/KireBoshkovski");

        resource.addProperty(VCARD.FN, "Kire Boshkovski")
                .addProperty(VCARD.EMAIL, "kire.boshkovski@students.finki.ukim.mk")
                .addProperty(VCARD.NICKNAME, "Kiki")
                .addProperty(VCARD.BDAY, "12.09.2003")
                .addProperty(VCARD.ADR, "Kavadarci")
                .addProperty(VCARD.Country, "Macedonia")
                .addProperty(VCARD.ORG, "https://finki.ukim.mk/")
                .addProperty(VCARD.Orgname, "FINKI - UKIM")
                .addProperty(VCARD.TITLE, "CSE Student")
                .addProperty(VCARD.TZ, "Europe/Skopje")
                .addProperty(VCARD.ADR, "Kavadarci");

        System.out.println("Printing with model.listStatements():");
        model.listStatements().forEachRemaining(statement -> {
            String subject = statement.getSubject().toString();
            String predicate = statement.getPredicate().toString();
            RDFNode object = statement.getObject();

            String objectValue = object.isLiteral()
                    ? "\"" + object.asLiteral().getString() + "\""
                    : object.toString();

            System.out.println(subject + " - " + predicate + " - " + objectValue);
        });

        System.out.println("Printing with model.write(), in Turtle:");
        model.write(System.out, "TTL");
        System.out.println();
        System.out.println("Printing with model.write(), in RDF/XML:");
        model.write(System.out, "RDF/XML");
        System.out.println();
        System.out.println("Printing with model.write(), in Pretty RDF/XML:");
        model.write(System.out, "RDF/XML-ABBREV");
        System.out.println();
        System.out.println("Printing with model.write(), in N-Triples:");
        model.write(System.out, "N-TRIPLES");
        System.out.println();
    }
}

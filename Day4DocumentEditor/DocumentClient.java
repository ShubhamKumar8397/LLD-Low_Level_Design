package Day4DocumentEditor;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

interface documentElement {
    public abstract String render();
}

class textElement implements documentElement {
    private String text;

    public textElement(String text) {
        this.text = text;
    }

    @Override
    public String render() {
        return text;
    }
}

class imgElement implements documentElement {
    private String path;

    public imgElement(String path) {
        this.path = path;
    }

    @Override
    public String render() {
        return "[Image: " + path + " ] ";
    }
}

class NewLineElement implements documentElement {
    @Override
    public String render() {
        return "\n";
    }
}

class Document {
    private ArrayList<documentElement> documentElements = new ArrayList<>();

    public void addElement(documentElement element) {
        
        documentElements.add(element);
        System.out.println(documentElements);  
    }

    public String render() {
        StringBuilder result = new StringBuilder();
        for (documentElement element : documentElements) {
            result.append(element.render());
        }
        return result.toString();
    }

}

// Persistence Interface
interface Persistence {
    void save(String data);
}

// FileStorage implementation of Persistence
class FileStorage implements Persistence {
    @Override
    public void save(String data) {
        try {
            FileWriter outFile = new FileWriter("document.txt");
            outFile.write(data);
            outFile.close();
            System.out.println("Document saved to document.txt");
        } catch (IOException e) {
            System.out.println("Error: Unable to open file for writing.");
        }
    }
}

// Placeholder DBStorage implementation
class DBStorage implements Persistence {
    @Override
    public void save(String data) {
        // Save to DB
    }
}

class DocumentEditor {
    private Document document;
    private Persistence storage;
    private String renderedDocument = "";

    public DocumentEditor(Document document, Persistence storage) {
        this.document = document;
        this.storage = storage;
    }

    public void addTextElement(String text) {
        document.addElement(new textElement(text));
    }

    public void addImageElement(String path) {
        document.addElement(new imgElement(path));
    }

        public void addNewLine() {
        document.addElement(new NewLineElement());
    }

    public String renderDocument() {
        if (renderedDocument.isEmpty()) {
            renderedDocument = document.render();
        }
        return renderedDocument;
    }

    public void save(){
        storage.save(renderedDocument);
    }

}

public class DocumentClient {
    public static void main(String[] args) {

        Document document = new Document();
        Persistence storage = new FileStorage();

        DocumentEditor editor = new DocumentEditor(document, storage);

        editor.addTextElement("htt Bawligand");
        editor.addNewLine();
        editor.addImageElement("htttp://laudalehsun.img");

        System.out.println(editor.renderDocument());
        editor.save();
    }
}
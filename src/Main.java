import ui.MainFrame;
import db.SchemaInitializer;

public class Main {
    
    public static void main(String[] args) {
        SchemaInitializer.ensureSchema();
        new MainFrame();
    }
}

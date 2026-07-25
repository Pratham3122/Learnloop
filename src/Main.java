
import gui.Splashscreen;

public class Main {

    public static void main(String[] args) {
        database.DatabaseInitializer.initializeDatabase();
        gui.UITheme.apply();
        new Splashscreen().setVisible(true);
    }

}
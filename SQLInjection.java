public class SQLInjection {
    public void queryDatabase(String userInput) {
        String query = "SELECT * FROM users WHERE username = '" + userInput + "';";
        // Assume connection and statement are already defined and initialized.
        // connection.prepareStatement(query).executeQuery();
    }
}
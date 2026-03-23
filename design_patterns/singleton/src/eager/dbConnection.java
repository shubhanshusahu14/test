package eager;

public class dbConnection {
    private static final dbConnection canObject = new dbConnection();

    private dbConnection(){};

    public static dbConnection getInstance(){
        return canObject;
    }
}

package lazy;

public class dbConnection {
    private static dbConnection canObject;
    private dbConnection(){};

    public final dbConnection getInstance(){
        if(canObject==null){
            canObject = new dbConnection();
        }
        return canObject;
    }
}

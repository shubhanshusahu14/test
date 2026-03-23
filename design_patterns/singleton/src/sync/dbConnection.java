package sync;

public class dbConnection {
    private static dbConnection obj;
    private dbConnection(){};

    synchronized public static dbConnection getInstance(){
        if(obj==null){
            obj = new dbConnection();
        }
        return obj;
    }
}

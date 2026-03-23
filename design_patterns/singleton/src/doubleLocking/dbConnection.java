package doubleLocking;

public class dbConnection {
    private static volatile dbConnection obj;
    private dbConnection(){};

    public static dbConnection getInstance(){
        if(obj==null){
            synchronized (dbConnection.class){
                if(obj==null){
                    obj = new dbConnection();
                }
            }
        }
        return obj;
    }

}

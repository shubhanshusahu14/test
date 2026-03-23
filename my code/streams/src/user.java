import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class user{
    private Integer id;
    private String name;

    public user(Integer id, String name){
        this.id = id;
        this.name = name;
    }

    public Integer getID(){
        return id;
    }
    public String getName(){
        return name;
    }
}





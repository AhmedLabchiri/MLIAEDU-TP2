package dao;
import org.springframework.stereotype.Component;
@Component ("dao")
public class Daoimpl  implements Idao{
    @Override
    public double getValue(){
        return 100.0;
    }

}

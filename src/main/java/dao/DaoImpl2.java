package dao;
import org.springframework.stereotype.Component;
@Component ("dao2")
public class DaoImpl2 implements Idao{
    @Override
    public double getValue(){
        return 150.0;
    }
}

package metier;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import dao.Idao;
@Component("metier")
public class MetierImpl implements Imetier{
    @Autowired
    @Qualifier("dao2")
    private Idao dao;
    @Override
    public double calcul(){
        return dao.getValue()*2.0;
    }
    public void setDao(Idao dao){
        this.dao = dao;
    }
}

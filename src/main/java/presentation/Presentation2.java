package presentation;
import metier.Imetier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
@ComponentScan(basePackages = {"dao","metier"})
public class Presentation2 {
    public static void main(String[] args){
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
        context.getEnvironment().setActiveProfiles("dev");  // Active le profil "dev"
        context.register((Presentation2.class));
        context.refresh();
        Imetier metier = context.getBean(Imetier.class);
        System.out.println("Resultat = "+ metier.calcul());


    }
}

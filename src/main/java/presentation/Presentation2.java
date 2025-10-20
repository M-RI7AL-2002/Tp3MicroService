package presentation;

import metier.IMetier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {"dao", "metier"})
public class Presentation2 {
    public static void main(String[] args) {
        // Création du contexte Spring avec activation du profil "dev"
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext();

        // Choix 1 (profils) : décommenter un profil pour tester
        // ctx.getEnvironment().setActiveProfiles("dev");   // -> DaoImpl2 (150) => 300
        // ctx.getEnvironment().setActiveProfiles("prod");  // -> DaoImpl  (100) => 200
        // ctx.getEnvironment().setActiveProfiles("file");  // -> DaoFile  (180) => 360
        // ctx.getEnvironment().setActiveProfiles("api");   // -> DaoApi   (220) => 440

        // Choix 2 (propriété externe) : laisser les profils vides,
        // PropertyDrivenConfig créera un bean "dao" selon app.properties

        ctx.getEnvironment().setActiveProfiles("dev");  // Active le profil "dev"
        ctx.register(Presentation2.class);
        ctx.refresh();

        // Récupération du bean IMetier
        IMetier metier = ctx.getBean(IMetier.class);


        // Exécution et affichage du résultat
        System.out.println("Résultat = " + metier.calcul());

        ctx.close();
    }
}
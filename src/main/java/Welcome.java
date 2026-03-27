import org.example.RealTimeProvider;
import org.example.TimeProvider;

import java.time.LocalDateTime;
import java.time.DayOfWeek;

public class Welcome {

    // Le fournisseur d'heure (réel ou simulé)
    private final TimeProvider timeProvider;

    // Constructeur SANS argument : utilise l'heure réelle
    // C'est ce constructeur qu'on utilise en conditions normales
    public Welcome() {
        this.timeProvider = new RealTimeProvider();
    }

    // Constructeur AVEC argument : permet d'injecter une fausse heure pour les tests
    // C'est l'injection de dépendance !
    public Welcome(TimeProvider timeProvider) {
        this.timeProvider = timeProvider;
    }

    // Retourne le message de bienvenue selon le jour et l'heure
    public String getMessage() {
        LocalDateTime dateTime = timeProvider.now();
        int heure = dateTime.getHour();
        DayOfWeek jour = dateTime.getDayOfWeek();

        // Vendredi 18h → Lundi 9h : Bon week-end
        boolean estWeekEnd =
                (jour == DayOfWeek.FRIDAY && heure >= 18) ||
                        jour == DayOfWeek.SATURDAY ||
                        jour == DayOfWeek.SUNDAY ||
                        (jour == DayOfWeek.MONDAY && heure < 9);

        if (estWeekEnd) {
            return "Bon week-end";
        }

        // Tranche 9h - 13h en semaine : Bonjour
        if (heure >= 9 && heure < 13) {
            return "Bonjour";
        }

        // Tranche 13h - 18h en semaine : Bon après-midi
        if (heure >= 13 && heure < 18) {
            return "Bon après-midi";
        }

        // Tranche 18h - 9h en semaine (lundi au jeudi) : Bonsoir
        return "Bonsoir";
    }

    // Faux fournisseur d'heure : on lui donne la date/heure qu'on veut
// Il est utilisé UNIQUEMENT dans les tests
    public static class FakeTimeProvider implements TimeProvider {

        // La date/heure simulée
        private final LocalDateTime dateTimeSimulee;

        // On passe la date/heure voulue au constructeur
        public FakeTimeProvider(LocalDateTime dateTimeSimulee) {
            this.dateTimeSimulee = dateTimeSimulee;
        }

        @Override
        public LocalDateTime now() {
            return dateTimeSimulee; // On retourne toujours la date simulée
        }
    }
}
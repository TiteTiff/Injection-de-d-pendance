import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class WelcomeTest {

    // Cas 1 : Mardi 10h → "Bonjour"
    @Test
    public void testBonjour() {
        Welcome.FakeTimeProvider faker = new Welcome.FakeTimeProvider(
                LocalDateTime.of(2026, 3, 24, 10, 0) // mardi 10h
        );
        Welcome welcome = new Welcome(faker);
        assertEquals("Bonjour", welcome.getMessage());
    }

    // Cas 2 : Mercredi 15h → "Bon après-midi"
    @Test
    public void testBonApresMidi() {
        Welcome.FakeTimeProvider faker = new Welcome.FakeTimeProvider(
                LocalDateTime.of(2026, 3, 25, 15, 0) // mercredi 15h
        );
        Welcome welcome = new Welcome(faker);
        assertEquals("Bon après-midi", welcome.getMessage());
    }

    // Cas 3 : Jeudi 20h → "Bonsoir"
    @Test
    public void testBonsoir() {
        Welcome.FakeTimeProvider faker = new Welcome.FakeTimeProvider(
                LocalDateTime.of(2026, 3, 26, 20, 0) // jeudi 20h
        );
        Welcome welcome = new Welcome(faker);
        assertEquals("Bonsoir", welcome.getMessage());
    }

    // Cas 4 : Vendredi 19h → "Bon week-end"
    @Test
    public void testBonWeekEndVendrediSoir() {
        Welcome.FakeTimeProvider faker = new Welcome.FakeTimeProvider(
                LocalDateTime.of(2026, 3, 27, 19, 0) // vendredi 19h
        );
        Welcome welcome = new Welcome(faker);
        assertEquals("Bon week-end", welcome.getMessage());
    }

    // Cas 5 : Samedi 14h → "Bon week-end"
    @Test
    public void testBonWeekEndSamedi() {
        Welcome.FakeTimeProvider faker = new Welcome.FakeTimeProvider(
                LocalDateTime.of(2026, 3, 28, 14, 0) // samedi 14h
        );
        Welcome welcome = new Welcome(faker);
        assertEquals("Bon week-end", welcome.getMessage());
    }

    // Cas 6 : Lundi 8h → "Bon week-end" (pas encore 9h)
    @Test
    public void testBonWeekEndLundiMatin() {
        Welcome.FakeTimeProvider faker = new Welcome.FakeTimeProvider(
                LocalDateTime.of(2026, 3, 23, 8, 0) // lundi 8h
        );
        Welcome welcome = new Welcome(faker);
        assertEquals("Bon week-end", welcome.getMessage());
    }
}
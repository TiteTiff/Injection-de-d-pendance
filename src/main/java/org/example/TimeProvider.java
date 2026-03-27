package org.example;

import java.time.LocalDateTime;

// Interface qui permet de fournir la date/heure
// On pourra la "remplacer" dans les tests par une fausse heure
public interface TimeProvider {
    LocalDateTime now();
}

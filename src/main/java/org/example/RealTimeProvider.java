package org.example;

import java.time.LocalDateTime;

// Implémentation réelle : retourne l'heure du système
public class RealTimeProvider implements TimeProvider {
    @Override
    public LocalDateTime now() {
        return LocalDateTime.now();
    }
}

package model;

import java.time.LocalDateTime;
public class Reservation {

    private int id;
    private Salle salle;
    private User client;
    private LocalDateTime debut;
    private int duree;
    private int participants;
    private String statut; // EN_ATTENTE, VALIDEE, ANNULEE

    // constructors + getters + setters
}

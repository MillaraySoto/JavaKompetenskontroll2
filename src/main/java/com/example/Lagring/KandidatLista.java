package com.example.Lagring;

import com.example.Data.Kandidater;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import com.example.Lagring.KandidatRepository;

// Denna klassen lagrar endast alla kandidater i en lista

//och får gjort det vi vill göra med lisatn

public class KandidatLista implements KandidatRepository {

    private List<Kandidater> kandidater = new ArrayList<>(); // självaste listan allt sparas i


        // metod för att lägga till någon i listan
    public void addKandidat(Kandidater kandidat) {
            kandidater.add(kandidat);

        }

       // metod frö att ta bort kandidat från listan vars namn machar
        public boolean removeKandidat(String namn) {
           return kandidater.removeIf(k -> k.getNamn().equalsIgnoreCase(namn)); // removeIf går igenom listan och tar bort självaste kandidaten med det namnet som användaren skriver in
        }
        // denna meroden visar hur listan ser ut efter vi har lagt till eller tagogt bort en kandidat (listan ggår ej attändar )

        public List<Kandidater> hamtaAllaKandidater() {
            return Collections.unmodifiableList(kandidater); // detta är vad som hämtar listan ige
        }
    }



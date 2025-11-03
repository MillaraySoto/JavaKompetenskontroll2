package com.example.Lagring;

import com.example.Data.Kandidater;

import java.util.List;

// mallen till alla  klasser som lagrar DATA ! visar hur lagringen ska fungera

public interface KandidatRepository {

        //Lägg till kandidat
        void addKandidat(Kandidater kandidat);

        //tar bort kandidat baserat på namn
        boolean removeKandidat(String namn);

        // hämtar hela listan med kandidaterna
        List<Kandidater> hamtaAllaKandidater();
    }


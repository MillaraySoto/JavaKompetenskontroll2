package com.example.Logik;
// denna klassen filtrera endast Erfarenhetn i vårt programme så när användaren trycker att den vill filtrera kandidaterna
// efter efraenhet gör denna klassen det och skickar ut informationen til metoderna med erfarenhet

import com.example.Data.Kandidater;

import java.util.List;
import java.util.stream.Collectors;

public class ErfarenhetFilter implements KandidatFilter {
    private final int minstaErfarenhet; // spara minsta antalet år

    public ErfarenhetFilter(int minstaErfarenhet) { // Instruktionen för att starta filtret. Här sparar vi minsta antal år vi ska söka efter.
        this.minstaErfarenhet = minstaErfarenhet;// Sparar in värdet i minnet så att filtret kommer ihåg det.
    }

    @Override
    public List<Kandidater> filtrera(List<Kandidater> kandidater) { // Metoden som gör jobbet. Den tar emot listan med alla kandidater.
        return kandidater.stream()// tar in listan av alla kanddaterna och gör om det till en steram och går igenom varje kandidat en för en
                .filter(k -> k.getErfarenhet() >= minstaErfarenhet) // Kollar varje kandidat. Släpper bara igenom de som har STÖRRE ÄN eller LIKA MED det antal år vi letar efter.
                .collect(Collectors.toList());// returnera en ny lista med kandidater som på det sättet användaren vill
    }



}

package com.example.Logik;

import com.example.Data.Kandidater;

import java.util.List;
import java.util.stream.Collectors;
//denna klassen filtrera endast brancher i vårt program så när användaren klickar in att den
// vill sortera kandidaterna beronden på branch gör denna klassen endast det och skickar tillbka infon till branch metoderna!"





public class BranschFilter implements KandidatFilter {

        private final String bransch; // skapar en speciell minnesplats inuti BranchFilter där den sparar den bransch som användaren vill filtrera efter

        public BranschFilter(String bransch) { // sätter igång filtreingen alltså letar efter rätt branch användaren har skrivit in
            this.bransch = bransch;//returnerar svare ypå branchsen som an vändaren har skrivit in
        }

        @Override
        public List<Kandidater> filtrera(List<Kandidater> kandidater) { // listan med alla kandidatrena
            return kandidater.stream() // gör litsn till ettlöpande band stream frö att kunna gå igenom en och en utav kandidaterna i listan
                    .filter(k -> k.getBransch().equalsIgnoreCase(bransch)) // filtrera går igenoom listan
                    .collect(Collectors.toList());// nya listan
        }
    }


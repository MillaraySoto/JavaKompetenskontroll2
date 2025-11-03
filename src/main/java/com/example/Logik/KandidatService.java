package com.example.Logik;
//ANSVAR: Bestämmer HUR data ska bearbetas.

// Använder KandidatLista (lagret) för att HÄMTA kandidater,

// och gör sedan allt jobb: filtrering, sortering, validering och loggning.

// kandidate service säger vad vi vill göra med kanidate list i kandidate list är där jobet blir gjort

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.example.Data.Kandidater;
import com.example.Lagring.KandidatRepository;
import com.example.Logik.KandidatFilter;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class KandidatService {

    private static final Logger log = LoggerFactory.getLogger(KandidatService.class);

    private final KandidatRepository repository; // tar in allt från klassen kandidat Lisat gör också det lättare att mocka senare ?


    // konstruktorn tar emot kandidatlistan och lägger in det som finns i kandidatlistan i variabeln lista
     public KandidatService(KandidatRepository repository) {
            this.repository = repository;
       }

        //metod som kollar om nanmet är i fyllt
        // Om namnet är OK, SPARA den i listan – även om t.ex. bransch saknas.
        //syftet är att validera att namnet är ifyllt

        public void addKandidat(Kandidater kandidater){
            if (kandidater.getNamn()==null||kandidater.getNamn().isEmpty()){

                log.warn("Försökte lägga till kandidat utan namn . Avbruten. ");
                return;

            }
            repository.addKandidat(kandidater); // annars lägg till kandidat i listan
            log.info(" Kandidat tillagd: {}", kandidater.getNamn());
     }
        //metod för att ta bort en kandidat
        public boolean removeKandidat(String namn){
          return  repository.removeKandidat(namn);

        }
        // denna meroden visar hur listan ser ut efter vi har lagt till eller tagogt bort en kandidat (listan ggår ej attändar )
        public List<Kandidater> hamtaAlla() {
            return repository.hamtaAllaKandidater();

        }
       // metod för att sortera kandiaterna efter namn i bokstavsording
        public List<Kandidater> sorteraEfterNamn() {

            return repository.hamtaAllaKandidater().stream()
                    .sorted(Comparator.comparing(Kandidater::getNamn)) // jämför med namn (A→Ö)
                    .collect(Collectors.toList()); // samlar resultatet som en ny List

        }
    public List<Kandidater> filtrera(KandidatFilter filter) { // självaste mansikne eller verktyget som filtrerar och tar in info till klasserna efarenhetfilet och ranschfilter
        return filter.filtrera(repository.hamtaAllaKandidater());
    }

    }




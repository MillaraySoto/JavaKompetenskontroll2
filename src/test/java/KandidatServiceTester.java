
// vi testar kanddiatservice för den håller all logik

import com.example.Data.Kandidater;
import com.example.Lagring.KandidatRepository;
import com.example.Logik.ErfarenhetFilter;
import com.example.Logik.KandidatService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

public class KandidatServiceTester {


        // Fejk repository (låtsas-lagring) som vi kan styra för att testa reglerna
        private KandidatRepository mockRepository;
    // Klassen vi testar (KandidatService) – den klass som har all logik sparad.
        private KandidatService service;


        @BeforeEach //@BeforeEach betyder: Gör detta INNAN varje test!

        void stallIordning() { // basically restera allt så inga tester intefeara med varandra

            // Skapa Fejk listan
            mockRepository = Mockito.mock(KandidatRepository.class);
            // Skapa service-klassen och ge den FUSK-listan.
            service = new KandidatService(mockRepository); // service = kanddateservice klassen
        }

        //1 Testa att det INTE sparas om namnet är tomt
        @Test
        void addKandidat_blankName_shouldNotCallRepository() {
            // Skapa en dålig kandidat utan namn
            Kandidater badKandidat = new Kandidater("", 25, "IT", 3);

            // Försök lägga till kandidaeService klassen ska stoppa detta!
            service.addKandidat(badKandidat);

            // KONTROLL Fråga Fejk listan: Fick du ordern att spara? Svaret måste vara NEJ!
            Mockito.verify(mockRepository, Mockito.never()).addKandidat(Mockito.any());
        }

        // 2 Testa att filtrering fungerar (Regel: Filtrering)
        @Test
        void filterCandidates_byExperience_returnsCorrectResult() {
            // Skapa en fejk lista: (Anna 5 år, Björn 2 år, Carl 7 år)
            List<Kandidater> mockList = List.of(
                    new Kandidater("Anna", 30, "IT", 5),
                    new Kandidater("Björn", 28, "HR", 2),
                    new Kandidater("Carl", 35, "IT", 7)
            );

            // Säg till fejk listan att svara med [Anna, Björn, Carl] när KandidatService frågar
            Mockito.when(mockRepository.hamtaAllaKandidater()).thenReturn(mockList);

            // kör testet Nu ber vi KandidatService (reglerna) att filtrera listan
            var result = service.filtrera(new ErfarenhetFilter(5));

            // kolla resultatet Vi förväntar oss exakt 2 personer i den filtrerade listan
            assertEquals(2, result.size());

            // KOLLA ATT DET ÄR RÄTT PERSONER  Anna och Carl ska finnas i listan, ingen annan
            List<String> names = result.stream().map(Kandidater::getNamn).collect(Collectors.toList());
            assertTrue(names.contains("Anna") && names.contains("Carl"));
        }

        // 3 Testa borttagning när personen finns i listan
        @Test
        void removeKandidat_whenFound_returnsTrue() {
            String nameToRemove = "TestName";

           // Säg till fejk listan att borttagningen ska lyckas svara 'true'
            Mockito.when(mockRepository.removeKandidat(nameToRemove)).thenReturn(true);

            // Kör borttagningsregeln i KandidatService
            boolean wasRemoved = service.removeKandidat(nameToRemove);

            // kollar om  KandidatService svara att borttagningen lyckades
            assertTrue(wasRemoved);

            // kollar om fejk listan fick ordern att ta bort
            Mockito.verify(mockRepository).removeKandidat(nameToRemove);
        }

        // 4 Testar borttagning när personen INTE finns i listan
        @Test
        void removeKandidat_whenNotFound_returnsFalse() {
            String nameToRemove = "UnknownName";

            //Säger till fejk listan att borttagningen ska misslyckas (svara 'false').
            Mockito.when(mockRepository.removeKandidat(nameToRemove)).thenReturn(false);

            // ANROPAR TESTET
            boolean wasRemoved = service.removeKandidat(nameToRemove);

            // KOLLAR Svarade KandidatService att borttagningen misslyckades
            assertFalse(wasRemoved);
        }
    }


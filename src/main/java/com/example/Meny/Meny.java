package com.example.Meny;

import com.example.Data.Kandidater;
import com.example.Logik.KandidatService;
import com.example.Logik.BranschFilter;
import com.example.Logik.ErfarenhetFilter;
import java.util.List;
import java.util.Scanner;

// menyn det visuella frö användaren // menyn ska endast hantera användarinput och användaroutput
// menyn ska inte hantera några logik
// all logiks sm att ta bort och sortera kandidat görs i klassen KandidatService
public class Meny {
    private KandidatService service;// tar in alla infro från kandidateService
    private Scanner scanner = new Scanner(System.in);
    private boolean running = true; // för att hålla igång programmet tru är programmet igång false stängs programmet av


    // konstrukortn

    public Meny(KandidatService service) { // tar in alla infro från kandidateService
        this.service = service;
    }

    public void start() { // självaste metoden som startar menyn

        while (running) { // loop som körs så länge running är true basically menyn
            System.out.println("--------Välkommen till menyn--------");
            System.out.println("1. Lägg till en ny kandidat ");
            System.out.println("2. Visa alla kandidater ");
            System.out.println("3. Sortera kandidater efter namn (A–Ö) ");
            System.out.println("4. Sortera kandidater efter bransch ");
            System.out.println("5. kandidater efter antal års erfarenhet ");
            System.out.println("6. Ta bort kandidat ");
            System.out.println("7. Avsluta ");
            System.out.println("Välj nummer (1-7) : ");

            int val = scanner.nextInt(); // vad användaren skriver in
            scanner.nextLine(); // tar bort radbrytning som blir kvar efter nextInt()

            // vad som kommer ut när användearen trycker på valen i menyn
            switch (val) {
                case 1:
                    laggTillKandidat();
                    break;
                case 2:
                    visaAlla();
                    break;
                case 3:
                    sorteraEfterNamn();
                    break;
                case 4:
                    sorteraEfterBransch();
                    break;
                case 5:
                    sorteraEfterErfarenhet();
                    break;
                case 6:
                    taBortKandidat();
                    break;
                case 7:
                    avsluta();
                    break;
                default:
                    System.out.println(" Fel val! Försök igen (1-7). ");
            }
        }
    }
    // 1.metod för att lägga till en kandidat i listan

    private void laggTillKandidat() {
        System.out.println("Du valde att lägga till en ny kandidat");

        System.out.print("Skriv in kandidatens namn: ");
        String namn = scanner.nextLine();

        System.out.print("Skriv in kandidatens ålder: ");
        int alder = scanner.nextInt();
        scanner.nextLine(); // rensar radbrytning

        System.out.print("Skriv in kandidatens bransch: ");
        String bransch = scanner.nextLine();

        System.out.print("Skriv in kandidatens yrkeserfarenhet (år): ");
        int erfarenhet = scanner.nextInt();
        scanner.nextLine();

        //Skapar ett nytt Kandidater-objekt
        Kandidater nyKandidat = new Kandidater(namn, alder, bransch, erfarenhet);

        // lägger till kandidate i listan och testar med try om dom har skrivt in rätt
        try {
            service.addKandidat(nyKandidat);
            System.out.println(" Kandidat tillagd! "); // skrivs ut om det är rätt
        } catch (IllegalArgumentException e) { // om dom inte har skrivit in rätt
            System.out.println("Fel vid tillägg: " + e.getMessage()); // skrivs detta ut
        }
    }

    //2. visa alla kandidater från Kandidat istan även fast vi har tagirt bort eller lag till och hämtar datan från kandidatservice
    private void visaAlla() {
        List<Kandidater> lista = service.hamtaAlla();

        if (lista.isEmpty()) {
            System.out.println("Det finns inga kandidater ännu.");

        } else {
            System.out.println(" Lista över kandidater:");
            visaKandidater(lista);
        }
    }

    // 3.metod som Sortera efter namn ch skicar datan till kandidatService
    private void sorteraEfterNamn() {
        List<Kandidater> sorteradLista = service.sorteraEfterNamn();
        System.out.println("andidater sorterade efter namn:");
        visaKandidater(sorteradLista);
    }

    // 4. metod frö att sorera brancher som sedan skickar metoden till KandidatService
    private void sorteraEfterBransch() {
        System.out.println("Skriv in branch att sortera efter");
        String bransch = scanner.nextLine();

        // skapar ett nytt filtervektyg och använder filteverktyget på branchFilter
        BranschFilter filterVerktyg = new BranschFilter(bransch);

        // anropar all infro frå kandidat service och sedan med den infon ber dom att filtrer a
        List<Kandidater> sorteradLista = service.filtrera(filterVerktyg);

        System.out.println(" Kandidater som matchar bransch : " + bransch);
        visaKandidater(sorteradLista); // för att kunna skriav ut listan
    }


    // 5.Sortera efter erfarenhet som sedan skickar in metoden till kandidatService
    private void sorteraEfterErfarenhet() {

        System.out.println(" Kandidater sorterade efter erfarenhet från minst till högst : ");

        // Hantera inputfel, t.ex. om användaren skriver text istället för nummer
        int minstaAr;// spara det användaren skriver in
        try {
            minstaAr = scanner.nextInt();
            scanner.nextLine(); // Rensar radbrytningen
        } catch (java.util.InputMismatchException e) {
            System.out.println("Ogiltig inmatning. Ange ett heltal.");
            scanner.nextLine();
            return;
        }
        //  Skapa filterverktyget (ErfarenhetFilter) och ge det vad användaren har skrivt in.
        ErfarenhetFilter filterVerktyg = new ErfarenhetFilter(minstaAr);

        // med den sparade infromationen längst upp i metoden sorteraEfterErfranehte ber vi nu kandidatservice att filtrera !
        List<Kandidater> sorteradLista = service.filtrera(filterVerktyg);

        System.out.println("Kandidater med minst " + minstaAr + " års erfarenhet:");
        visaKandidater(sorteradLista); // Använd din befintliga metod för att skriva ut listan
    }

    //6. metod som tar bort kandidat och skickar informationn till kandidatservice
    private void taBortKandidat() {
        System.out.print("Skriv in namnet på kandidaten du vill ta bort: ");
        String namn = scanner.nextLine();
        boolean borttagen = service.removeKandidat(namn);
        if (borttagen) {
            System.out.println(" Kandidaten togs bort!");
        } else {
            System.out.println(" Ingen kandidat hittades med det namnet.");
        }
    }
// 7. metod frö att avslua programmet

    private void avsluta() {
        System.out.println(" Programmet avslutas. Tack och välkommen igen!");
        running = false;

    } // skriver ut listan visaKandidater

    private void visaKandidater(List<Kandidater> kandidater) {
        for (Kandidater k : kandidater) {
            System.out.println(k);
        }
    }
}


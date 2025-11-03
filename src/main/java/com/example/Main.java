package com.example;

import com.example.Lagring.KandidatLista;
import com.example.Lagring.KandidatRepository;
import com.example.Logik.KandidatService;
import com.example.Meny.Meny;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

                //  Skapa den riktiga Listan, men ge den ett "mall-namn" (repository)
                // Detta är Listan innuti klassen kandidatLista där dina kandidater faktiskt sparas
                KandidatRepository repository = new KandidatLista();

        // Skapar logikdelen som hanterar alla kandidater (lägga till, ta bort, sortera m.m.)
      // och kopplar ihop den med lagret där kandidaterna sparas
                KandidatService service = new KandidatService(repository);

                // Starta programmet
                Meny meny = new Meny(service);
                meny.start();
            }
        }

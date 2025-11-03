package com.example.Data;

// Klassen Kandidater representerar en enskild kandidat i rekryteringssystemet.

// Den innehåller information om kandidatens namn, ålder, bransch och antal år av yrkeserfarenhet.

// Klassen används för att skapa, lagra och hämta data om kandidater i programmet.
// basically detta håller endast infromationen om kandiaterna

//KOM IHÅG DETTA ÄR FÖR EEEENNNNN KANDIDAT!

public class Kandidater {




        private String namn;

        private int alder;

        private String bransch;

        private int erfarenhet ; // antal år Yrkeserfarenhet



         //Konstruktor

        public Kandidater(String namn, int alder, String bransch, int erfarenhet) {

            this.namn = namn;

            this.alder = alder;

            this.bransch = bransch;

            this.erfarenhet = erfarenhet;

        }


             //getters för att hämta värdet för kandidaten som användearen skriver in

              // setters är för att ändra kandidatens värden


        public String getNamn() {

            return namn;

        }

        public void setNamn(String namn) {

            this.namn = namn;

        }

        public int getAlder() {

            return alder;

        }

        public void setAlder(int alder) {

            this.alder = alder;

        }

        public String getBransch() {

            return bransch;

        }

        public void setBransch(String bransch) {

            this.bransch = bransch;

        }

        public int getErfarenhet() {

            return erfarenhet;

        }

        public void setErfarenhet(int erfarenhet) {

            this.erfarenhet = erfarenhet;

        }

         // to string för att göra koden läsbar

        @Override // Säger till Java att vi ersätter (skriver över) den gamla toString()-metoden från Object-klassen med vår egen version

        public String toString() {

            return " Kandidater [namn=" + namn + ", alder=" + alder + ", bransch=" + bransch + ", erfarenhet=" + erfarenhet + "]";

        }
    }

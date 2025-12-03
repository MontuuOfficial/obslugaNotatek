/*
 * klasa: Notatka
 * opis: obsługa notatek
 * pola: liczbaNotatek - przechowuje liczbe wszystkich notatek w polu numerycznym
 *       idNotatki - przechowuje unikalny numer notatki w polu numerycznym
 *       tytulNotatki - przechowuje tytulNotatki w polu ciagu znakow
 *       trescNotatki - przechowuje trescNotatki w polu ciagu znakow
 * autor: 123
 */      
public class Notatka {
    private static int liczbaNotatek = 0;
    private int idNotatki;
    protected String tytulNotatki;
    protected String trescNotatki;

    public Notatka(String tytulNotatki, String trescNotatki) {
        liczbaNotatek++;
        this.idNotatki = liczbaNotatek;
        this.tytulNotatki = tytulNotatki;
        this.trescNotatki = trescNotatki;
    }

    public void wyswietlNotatke() {
        System.out.println(tytulNotatki + " " + trescNotatki);
    }
    public void diagnostyka() {
        System.out.println(liczbaNotatek + " " + idNotatki + " " + tytulNotatki + " " + trescNotatki);
    }
}


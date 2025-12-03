public class App {
    public static void main(String[] args) throws Exception {
        Notatka notatka1 = new Notatka("zloty cytat", "Kot ma Ale");
        Notatka notatka2 = new Notatka("null", "nulll");
        Notatka notatka3 = new Notatka(null, null);
        notatka1.diagnostyka();
        notatka1.wyswietlNotatke();
        notatka2.diagnostyka();
        notatka2.wyswietlNotatke();
        notatka3.diagnostyka();
        notatka3.wyswietlNotatke();
    }
}

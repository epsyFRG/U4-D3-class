public class RettangoloUtils {
    public static void stampaRettangolo(Rettangolo r) {
        System.out.println("rettangolo:");
        System.out.println("altezza: " + r.getAltezza());
        System.out.println("larghezza: " + r.getLarghezza());
        System.out.println("area: " + r.calcolaArea());
        System.out.println("perimetro: " + r.calcolaPerimetro());
    }

    public static void stampaDueRettangoli(Rettangolo r1, Rettangolo r2) {
        System.out.println("--- 1^ ---");
        stampaRettangolo(r1);
        System.out.println("--- 2^ ---");
        stampaRettangolo(r2);

        double sommaAree = r1.calcolaArea() + r2.calcolaArea();
        double sommaPerimetri = r1.calcolaPerimetro() + r2.calcolaPerimetro();

        System.out.println("somma aree: " + sommaAree);
        System.out.println("somma perimetri: " + sommaPerimetri);
    }
}



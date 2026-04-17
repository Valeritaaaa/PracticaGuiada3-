package parc2;

public class Main {
    public static void main(String[] args) {
        Enchufe enchufe = new AdaptadorEnchufe(new ExtranjeroEchufe()); 
        enchufe.conectarEnchufe();
    }
    
}

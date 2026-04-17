package parc2;

public class AdaptadorEnchufe implements Enchufe{
    private ExtranjeroEchufe extranjeroEchufe; 

     public AdaptadorEnchufe(ExtranjeroEchufe extranjeroEchufe){
        this.extranjeroEchufe = extranjeroEchufe; 
     }
      @Override
    public void conectarEnchufe() {
        extranjeroEchufe.info();
    }
    
}

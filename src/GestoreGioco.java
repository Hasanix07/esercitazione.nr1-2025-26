public class GestoreGioco {
    private int numeroVincente;

    public GestoreGioco() {
        numeroVincente = 19;
    }

    public void verifica(int num) {
        if (num == numeroVincente) {
            //verifica num
            System.out.println("Hai vinto, SFUMAZZI");
        }else{
            System.out.println("Hai perso, SCARSO AHAHAHAHAHAHHA");
        }
    }
}

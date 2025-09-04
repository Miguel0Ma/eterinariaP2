import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        
        Database database= new Database();
        //menuMascotas(database.mascotas);

    }

    public static void mostrarMascotas(ArrayList<Mascota>mascotas){
        for (Mascota m : mascotas){
            System.out.println(m.toString());
        }
    }
    public static void mostrarSchnauzer(ArrayList<Mascota> mascotas){
        
    }
}

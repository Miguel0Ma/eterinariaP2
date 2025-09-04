import java.util.ArrayList;

public class Database {
    ArrayList<Mascota>mascotas= new ArrayList<>();
    ArrayList<Veterinario>veterinarios= new ArrayList<>();

    public Database(){
        mascotas.add(new Mascota("fifi", 5, "Pinscher"));
        mascotas.add(new Mascota("lupe",13,"Schnauzer"));
        mascotas.add(new Mascota("tommy",7,"pitbull"));
        mascotas.add(new Mascota("pricensa",3,"Schnauzer"));
        veterinarios.add(new Veterinario("Lucy Fernandez","calle 6/66","300666666"));

    }



}

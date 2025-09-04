public class Veterinario {
    private String name;
    private String address;
    private String phone;

    public Veterinario(){

    }
    public Veterinario(String name, String address, String phone) {
        this.name = name;
        this.address = address;
        this.phone = phone;
    }
    public String getName() {
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getAddress(){
        return address;
    
    }
    @Override
    public String toString(){
        return name+ " " + address + " " + phone; 
    }

}

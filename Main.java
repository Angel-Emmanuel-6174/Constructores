public class Main{
     public static void main(String[] args){
        System.out.println("PELICULAS: ");
        Cancion cancion1 = new Cancion("Radio", "Rammstein", "Album sin titulo", "2019");
        Cancion cancion2 = new Cancion("Skinny Loser", "Sub Urban", "If Nevermore", "2025");
        Cancion cancion3 = new Cancion("Aztec Death Whistle", "Missio", "I Am Cinco", "2024");
        cancion1.mostrarInfo();
        cancion2.mostrarInfo();
        cancion3.mostrarInfo();
        

     }
}
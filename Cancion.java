public class Cancion{
    String song, artist, album, year;

    public Cancion(){

    }
    public Cancion(String song, String artist, String album, String year){
        this.song = song;
        this.artist = artist;
        this.album = album;
        this.year = year;
    }

    public void mostrarInfo(){
        System.out.println("NOMBRE: "+song);
        System.out.println("ARTISTA: "+artist);
        System.out.println("ALBUM: "+album);
        System.out.println("AÑO: "+year);
    }

}
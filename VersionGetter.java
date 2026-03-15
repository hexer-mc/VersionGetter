import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;

class VersionGetter{
    public static void main(String arg[]){

        String link = "https://byhex.it/hexycards/vers.txt";
        String appVersion = "1.0.0";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(link))
            .build();
        String webVersion = client.sendAsync(request, BodyHandlers.ofString())
            .thenApply(HttpResponse::body)
            .join();
        
        System.out.println("La versione attuale del programma è: v" + appVersion);
        System.out.println("La versione restituita è: v" + webVersion);

        if(webVersion.equals(appVersion)){
            System.out.println("Il programma è aggiornato all'ultima versione!");
        } else {
            System.out.println("Una nuova versione del programma è disponibile!");
        }
         
    }
}
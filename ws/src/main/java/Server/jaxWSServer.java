package Server;

import jakarta.xml.ws.Endpoint;
import ws.EbankServer;

public class jaxWSServer {
    public static void main(String[] args) {
        String url= "http://localhost:2480/";
        Endpoint.publish(url, new EbankServer());
        System.out.println("WebService: "+ url);
    }
}

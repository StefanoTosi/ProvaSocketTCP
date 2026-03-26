import java.io.*;
import java.net.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author stefano.tosi
 */
public class ClientTCP {
    private String indirizzoServer;
    private int portaServer;
    private Socket mioSocket;

    private BufferedReader inDalServer;
    private DataOutputStream outVersoServer;

    private String daInviare;
    private String ricevuta="";

    public ClientTCP(String nomeServer, int portaServer) {
        this.indirizzoServer = nomeServer;
        this.portaServer = portaServer;
    }

    public void connetti(){
        System.out.println("Client in esecuzione");

        try {
            mioSocket=new Socket(indirizzoServer, portaServer);

            inDalServer=new BufferedReader(new InputStreamReader(mioSocket.getInputStream()));
            outVersoServer=new DataOutputStream(mioSocket.getOutputStream());

        } catch (IOException ex) {
            System.err.println("Host sconosciuto.");
        }
    }

    public void comunica(){
        BufferedReader tastiera=new BufferedReader(new InputStreamReader(System.in));

        try {
            while(!ricevuta.equals("fine\n")){
                System.out.println("inserisci la parola");
                daInviare=tastiera.readLine();
                System.out.println("spedisco il messaggio");
                outVersoServer.writeBytes(daInviare+"\n");
                ricevuta=inDalServer.readLine();
                System.out.println("risposta dal Server: "+ricevuta);
            }
        } catch (IOException ex) {
            Logger.getLogger(ClientTCP.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

}


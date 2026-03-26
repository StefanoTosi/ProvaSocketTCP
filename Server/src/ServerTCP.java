import java.io.*;
import java.net.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author stefano.tosi
 */
public class ServerTCP {
    private ServerSocket socketServer;
    private Socket socketClient;

    private String ricevuta;
    private String daInviare="";

    private BufferedReader inDalClient;
    private DataOutputStream outDalServer;

    private int portaAscolto;

    public ServerTCP(int portaAscolto) {
        this.portaAscolto = portaAscolto;
    }

    public void attendi(){
        System.out.println("Server partito...");
        try {
            socketServer= new ServerSocket(portaAscolto);
            System.out.println("Server in attesa di connessione...");
            socketClient=socketServer.accept();
            System.out.println("Connessione avvenuta da: "+socketClient.getRemoteSocketAddress());
            socketServer.close();

            inDalClient=new BufferedReader(new InputStreamReader(socketClient.getInputStream()));
            outDalServer= new DataOutputStream(socketClient.getOutputStream());
        } catch (IOException ex) {
            Logger.getLogger(ServerTCP.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void comunica(){
        int vocali = 0;
        int consonanti = 0;
        try {
            while(!daInviare.equals("fine\n")){
                vocali=0;
                consonanti=0;
                System.out.println("inviami una parola");
                ricevuta=inDalClient.readLine();
                ricevuta=ricevuta.toLowerCase();
                System.out.println("ricevuta: "+ricevuta);
                for(int i=0;i<ricevuta.length();i++){
                    if(ricevuta.charAt(i)=='a'||ricevuta.charAt(i)=='e'||ricevuta.charAt(i)=='i'||ricevuta.charAt(i)=='o'||ricevuta.charAt(i)=='u'){
                        vocali++;
                    }else{
                        consonanti++;
                    }
                }
                System.out.println("Sto elaborando");
                if(!(consonanti==(vocali/2))){
                    daInviare="Consonanti: "+consonanti+" - Vocali: "+vocali+"\n";
                }else{
                    daInviare="fine\n";
                }
                outDalServer.writeBytes(daInviare);
                System.out.println("Messaggio inviato: "+daInviare);
            }
        } catch (IOException ex) {
            Logger.getLogger(ServerTCP.class.getName()).log(Level.SEVERE, null, ex);
            try {
                socketServer.close();
            } catch (IOException ex1) {
                Logger.getLogger(ServerTCP.class.getName()).log(Level.SEVERE, null, ex1);
            }
        }
    }

}


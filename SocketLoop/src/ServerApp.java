
/**
 *
 * @author stefano.tosi
 */
public class ServerApp {

    public static void main(String[] args) {
        ServerTCP server = new ServerTCP(6789);
        server.attendi();
        server.comunica();
    }

}

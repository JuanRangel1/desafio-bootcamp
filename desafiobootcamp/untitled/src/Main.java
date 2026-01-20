import java.util.Scanner;

/* =========================
   Singleton Pattern
   ========================= */
class Logger {
    private static Logger instance;

    private Logger() {}

    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String message) {
        System.out.println("[LOG] " + message);
    }
}

/* =========================
   Strategy Pattern
   ========================= */
interface StatusStrategy {
    String getStatus();
}

class EmAndamentoStrategy implements StatusStrategy {
    public String getStatus() {
        return "Em andamento";
    }
}

class ConcluidoStrategy implements StatusStrategy {
    public String getStatus() {
        return "Concluido";
    }
}

class PendenteStrategy implements StatusStrategy {
    public String getStatus() {
        return "Pendente";
    }
}

class CanceladoStrategy implements StatusStrategy {
    public String getStatus() {
        return "Cancelado";
    }
}

/* =========================
   Factory Method Pattern
   ========================= */
class ProjetoFactory {
    public static StatusStrategy criarProjeto(String nome) {
        return switch (nome) {
            case "Apollo" -> new EmAndamentoStrategy();
            case "Orion" -> new ConcluidoStrategy();
            case "Zeus" -> new PendenteStrategy();
            case "Hermes" -> new CanceladoStrategy();
            default -> null;
        };
    }
}

/* =========================
   Aplicação Principal
   ========================= */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Logger logger = Logger.getInstance();

        logger.log("Sistema iniciado");

        String projeto = sc.nextLine();

        StatusStrategy strategy = ProjetoFactory.criarProjeto(projeto);

        if (strategy == null) {
            logger.log("Projeto nao encontrado");
            System.out.println("Projeto nao encontrado");
        } else {
            logger.log("Projeto encontrado: " + projeto);
            System.out.println(strategy.getStatus());
        }

        logger.log("Sistema finalizado");
        sc.close();
    }
}

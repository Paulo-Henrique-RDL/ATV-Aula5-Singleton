import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;

public class LoginSystem {


    private static LoginSystem instance;

    private final Map<String, String> users = new HashMap<>();
    private String loggedUser = null;

    private LoginSystem() {
        users.put("admin",  "admin123");
        users.put("paulo",  "senha456");
        users.put("joao",   "joao789");
    }

    public static LoginSystem getInstance() {
        if (instance == null) {
            instance = new LoginSystem();
        }
        return instance;
    }

    private String generateCaptcha() {
        String chars = "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghjkmnpqrstuvwxyz23456789!@#$%&*";
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }

    private boolean verifyCaptcha(Scanner scanner) {
        String captcha = generateCaptcha();
        System.out.println("\n┌──────────────────────────────────┐");
        System.out.println("│  Verificação anti-bot (CAPTCHA)  │");
        System.out.println("│  Digite o código: " + captcha + "         │");
        System.out.println("└──────────────────────────────────┘");
        System.out.print("Código: ");
        String input = scanner.nextLine().trim();
        return captcha.equals(input);
    }

    public boolean login(String username, String password, Scanner scanner) {
        if (loggedUser != null) {
            System.out.println("[!] Já existe uma sessão ativa para: " + loggedUser);
            return false;
        }

        if (!verifyCaptcha(scanner)) {
            System.out.println("[✗] CAPTCHA incorreto. Acesso negado (possível bot).");
            return false;
        }

        if (!users.containsKey(username)) {
            System.out.println("[✗] Usuário não encontrado.");
            return false;
        }

        if (!users.get(username).equals(password)) {
            System.out.println("[✗] Senha incorreta.");
            return false;
        }

        loggedUser = username;
        System.out.println("[✓] Login realizado com sucesso! Bem-vindo, " + username + ".");
        return true;
    }

    public void logout() {
        if (loggedUser == null) {
            System.out.println("[!] Nenhuma sessão ativa.");
        } else {
            System.out.println("[✓] Sessão encerrada para: " + loggedUser);
            loggedUser = null;
        }
    }

    public String getLoggedUser() {
        return loggedUser;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LoginSystem system = LoginSystem.getInstance();

        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║    Sistema de Login — Singleton  ║");
        System.out.println("╚══════════════════════════════════╝");

        boolean running = true;
        while (running) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Login");
            System.out.println("2. Logout");
            System.out.println("3. Ver usuário logado");
            System.out.println("4. Sair");
            System.out.print("Opção: ");

            String option = scanner.nextLine().trim();

            switch (option) {
                case "1":
                    System.out.print("Usuário: ");
                    String user = scanner.nextLine().trim();
                    System.out.print("Senha: ");
                    String pass = scanner.nextLine().trim();
                    system.login(user, pass, scanner);
                    break;

                case "2":
                    system.logout();
                    break;

                case "3":
                    String logged = system.getLoggedUser();
                    if (logged != null) {
                        System.out.println("[i] Usuário logado: " + logged);
                    } else {
                        System.out.println("[i] Nenhum usuário logado.");
                    }
                    break;

                case "4":
                    running = false;
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("[!] Opção inválida.");
            }
        }

        scanner.close();
    }
}

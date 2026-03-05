package cajero;

public class Login {
    private String inputUsername;
    private String inputPassword;
    private int attemptCounter;

    public Login() {}

    public Login(String inputUsername, String inputPassword) {
        this.inputUsername = inputUsername;
        this.inputPassword = inputPassword;
        this.attemptCounter = 0;
    }

    public boolean validateCredentials() {
        System.out.println("Validando credenciales...");
        return true;
    }

    public void displayAttempts() {
        System.out.println("Número de intentos actuales: " + this.attemptCounter);
    }

    public void blockAccount() {
        System.out.println("Cuenta bloqueada. Ha superado el límite de 3 intentos.");
    }

    // Getters and Setters
    public String getInputUsername() {
        return inputUsername;
    }
    public void setInputUsername(String inputUsername) {
        this.inputUsername = inputUsername; }

    public String getInputPassword() {
        return inputPassword;
    }
    public void setInputPassword(String inputPassword) {
        this.inputPassword = inputPassword;
    }
    public int getAttemptCounter() {
        return attemptCounter;
    }
    public void setAttemptCounter(int attemptCounter) {
        this.attemptCounter = attemptCounter;
    }
}



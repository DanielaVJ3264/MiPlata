package cajero;

public class Registration {
    private int identification;
    private String username;
    private String email;
    private String password;
    private String repeatPassword;
    private float initialBalance;

    public Registration() {}

    public void registerUser(Registration data) {
        System.out.println("Iniciando registro : " + this.username);
        System.out.println("Usuario registrado exitosamente.");
    }

    public boolean validateRegistration() {
        if (this.password.equals(this.repeatPassword)) {
            System.out.println("Las contraseñas coinciden correctamente.");
            return true;
        } else {
            System.out.println("Error: Las contraseñas no coinciden.");
            return false;
        }
    }

    // Getters and Setters (ID, Username, Email, Password, etc.)...
    public int getIdentification() {
        return identification;
    }
    public void setIdentification(int identification) {
        this.identification = identification;
    }
}



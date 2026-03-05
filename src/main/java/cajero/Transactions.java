package cajero;

public class Transactions {
    // 1. Attributes
    private float currentBalance;
    private Movements[] movementsArray;

    // 2. Constructors
    public Transactions() {
    }

    public Transactions(float currentBalance, Movements[] movementsArray) {
        this.currentBalance = currentBalance;
        this.movementsArray = movementsArray;
    }

    // 3. Methods

    public void checkBalance() {

        System.out.println("Su saldo actual es: " + this.currentBalance);
    }

    public void depositMoney(float amount) {

        System.out.println("Consignación exitosa.");
    }

    public void withdrawMoney(float amount) {

        System.out.println("Retiro exitoso.");
    }


    public void consultMovements() {
        System.out.println("--- Historial de Movimientos ---");

    }

    public void logout() {
        System.out.println("Saliendo del sistema...");
    }

    // 4. Getters And Setters

    public float getCurrentBalance() {
        return currentBalance;
    }

    public void setCurrentBalance(float currentBalance) {
        this.currentBalance = currentBalance;
    }

    public Movements[] getMovementsArray() {
        return movementsArray;
    }

    public void setMovementsArray(Movements[] movementsArray) {
        this.movementsArray = movementsArray;
    }
}
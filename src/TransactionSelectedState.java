class TransactionSelectedState implements ATMState {
    private ATM atm;
    private String transactionType;
    private int amount;

    public TransactionSelectedState(ATM atm, String transactionType, int amount) {
        this.atm = atm;
        this.transactionType = transactionType;
        this.amount = amount;
    }

    public void insertCard() { System.out.println("Card already inserted."); }
    public void ejectCard() { System.out.println("Complete transaction before ejecting card."); }
    public void enterPIN(String pin) { System.out.println("Already authenticated."); }

    public void selectTransaction(String type, int amount) {
        System.out.println("Transaction already selected.");
    }

    public void dispenseCash(int amount) {
        if (transactionType.equalsIgnoreCase("withdraw")) {
            if (amount > atm.getBalance()) {
                System.out.println("Insufficient funds.");
                atm.setCurrentState(new IdleState(atm));
            } else {
                System.out.println("Dispensing cash: " + amount);
                atm.setBalance(atm.getBalance() - amount);
                atm.setCurrentState(new DispensingState(atm));
            }
        } else {
            System.out.println("Unsupported transaction.");
            atm.setCurrentState(new IdleState(atm));
        }
    }
}

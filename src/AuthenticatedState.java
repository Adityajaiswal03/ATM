class AuthenticatedState implements ATMState {
    private ATM atm;

    public AuthenticatedState(ATM atm) {
        this.atm = atm;
    }

    public void insertCard() { System.out.println("Card already inserted."); }
    public void ejectCard() {
        System.out.println("Card ejected.");
        atm.setCurrentState(new IdleState(atm));
    }
    public void enterPIN(String pin) { System.out.println("PIN already entered."); }

    public void selectTransaction(String type, int amount) {
        System.out.println("Transaction selected: " + type + " Amount: " + amount);
        atm.setCurrentState(new TransactionSelectedState(atm, type, amount));
    }

    public void dispenseCash(int amount) { System.out.println("Select transaction first."); }
}
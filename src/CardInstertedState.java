class CardInsertedState implements ATMState {
    private ATM atm;

    public CardInsertedState(ATM atm) {
        this.atm = atm;
    }

    public void insertCard() { System.out.println("Card already inserted."); }

    public void ejectCard() {
        System.out.println("Card ejected.");
        atm.setCurrentState(new IdleState(atm));
    }

    public void enterPIN(String pin) {
        if (BankServer.verifyPIN(pin)) {
            System.out.println("PIN verified.");
            atm.setCurrentState(new AuthenticatedState(atm));
        } else {
            System.out.println("Invalid PIN. Try again.");
        }
    }

    public void selectTransaction(String type, int amount) { System.out.println("Enter PIN first."); }
    public void dispenseCash(int amount) { System.out.println("Enter PIN first."); }
}
class IdleState implements ATMState {
    private ATM atm;

    public IdleState(ATM atm) {
        this.atm = atm;
    }

    public void insertCard() {
        System.out.println("Card inserted.");
        atm.setCurrentState(new CardInsertedState(atm));
    }

    public void ejectCard() { System.out.println("No card to eject."); }
    public void enterPIN(String pin) { System.out.println("Insert card first."); }
    public void selectTransaction(String type, int amount) { System.out.println("Insert card first."); }
    public void dispenseCash(int amount) { System.out.println("Insert card first."); }
}
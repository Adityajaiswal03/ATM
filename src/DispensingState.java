class DispensingState implements ATMState {
    private ATM atm;

    public DispensingState(ATM atm) {
        this.atm = atm;
    }

    public void insertCard() { System.out.println("Please wait, dispensing in progress."); }
    public void ejectCard() {
        System.out.println("Card ejected. Thank you!");
        atm.setCurrentState(new IdleState(atm));
    }
    public void enterPIN(String pin) { System.out.println("Please wait, dispensing in progress."); }
    public void selectTransaction(String type, int amount) { System.out.println("Please wait, dispensing in progress."); }

    public void dispenseCash(int amount) {
        System.out.println("Please take your cash. Remaining balance: " + atm.getBalance());
        atm.setCurrentState(new IdleState(atm));
    }
}

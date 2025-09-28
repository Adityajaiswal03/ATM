class BankServer {
    static int Balance = 1000; // mock balance

    public static boolean verifyPIN(String pin) {
        return pin.equals("1234"); // mock PIN check
    }
    public static boolean hasSufficientFunds(int amount) {
        return amount <= Balance; // mock balance check
    }
}

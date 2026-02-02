class Bank {
    int balance = 10000;
}

class SavingsAccount extends Bank {
    void addInterest() {
        balance += 500;
        System.out.println(balance);
    }

    public static void main(String[] args) {
        SavingsAccount s = new SavingsAccount();
        s.addInterest();
    }
}

class CurrentAccount extends Bank {
    void deductCharges() {
        balance -= 200;
        System.out.println(balance);
    }
}

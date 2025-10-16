class Account {
    private int account1;
    private int account2;

    private final Object MONITOR1 = new Object();
    private final Object MONITOR2 = new Object();

    public Account(int account1, int account2) {
        this.account1 = account1;
        this.account2 = account2;
    }

    void transferFrom1To2(int amount){
        synchronized (MONITOR1){
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if(amount <= account1){
                System.out.println("amount <= account1");
                synchronized (MONITOR2){
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    account1 -= amount;
                    account2 += amount;
                }
            } else {
                System.out.println("Not enough money");
            }
        }

    }

    void transferFrom2To1(int amount){
        synchronized (MONITOR2){
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if(amount <= account2){
                System.out.println("amount <= account2");
                synchronized (MONITOR1){
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    account1 += amount;
                    account2 -= amount;
                }
            } else {
                System.out.println("Not enough money");
            }
        }
    }
}

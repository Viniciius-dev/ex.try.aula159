package Account;


public class contaAccount {
    Integer number;
    String holder;
    double balance;
    double withdrawLimit;

    public contaAccount(){}
    public contaAccount(Integer number, String holder, double balance, double withdrawLimit) {
        this.number = number;
        this.holder = holder;
        this.balance = balance;
        this.withdrawLimit = withdrawLimit;

    }
    public void deposito(double amount){
        try{
            if(amount <= 0){
                throw new BusinessExeption("valor invalido");
            }
            this.balance += amount;
        } catch (BusinessExeption e){
            System.out.println("erro " + e.getMessage());
        }
    }
    public void saque(double amount){
        try{
            if(amount <=0 || amount > withdrawLimit){
                throw new BusinessExeption("O valor excede o limite do saque ");
            }
            this.balance -= amount;
        } catch (BusinessExeption e){
            System.out.println("erro " + e.getMessage());
        }
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public String getHolder() {
        return holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getWithdrawLimit() {
        return withdrawLimit;
    }

    public void setWithdrawLimit(double withdrawLimit) {
        this.withdrawLimit = withdrawLimit;
    }

    @Override
    public String toString() {
        return "contaAccount{" +
                "number=" + number +
                ", holder='" + holder + '\'' +
                ", balance=" + balance +
                ", withdrawLimit=" + withdrawLimit +
                '}';
    }
}

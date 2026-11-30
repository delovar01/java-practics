//Создайте иерархию Payment → CashPayment, CardPayment, BankTransferPayment.

//В базовом классе разместите сумму, дату и назначение платежа.
//Добавьте в наследников собственные параметры.
//        Реализуйте calculateCommission() и getDescription().
//Реализуйте toString(), equals() и hashCode() в базовом классе.
//В производных классах переопределяйте эти методы только при необходимости учитывать дополнительные поля.
//Создайте экземпляры всех производных классов и покажите полиморфный вызов общего метода.
//Если используется расчётная формула, выберите её самостоятельно и укажите в описании программы.
import java.util.Objects;
class Payment{
    double sum;
    String date;
    String reason;
    Payment(double sum, String date, String reason){
        this.sum = sum;
        this.date = date;
        this.reason = reason;

    }
    public void calculateCommission(){
        System.out.println("Комиссия расчитывается в зависимости от типа платежа");

    }
    public String getDescription(){
        return reason;
    }
    @Override
    public String toString(){
        return "Payment{sum='" + sum + "', date=" + date + "', reason=" + reason + "}";
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Payment)) return false;

        Payment p = (Payment) o;

        return sum == p.sum &&
                Objects.equals(date, p.date) &&
                Objects.equals(reason, p.reason);
    }
    @Override
    public int hashCode() {
        return Objects.hash(sum, date, reason);
    }

}
class CashPayment extends Payment{
    double received;
    CashPayment(double sum, String date, String reason, double received){
        super(sum, date, reason);
        this.received = received;

    }
    @Override
    public void calculateCommission(){
        System.out.println("Комиссия за наличку составляет 0%, поэтому ваша комиссия составит " + (sum*0 + ""));
    }
    @Override
    public String toString() {
        return "CashPayment{" + super.toString() +
                ", received=" + received + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        CashPayment p = (CashPayment) o;
        return Double.compare(received, p.received) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), received);
    }

}
class CardPayment extends Payment{
    int number;
    CardPayment(double sum, String date, String reason, int number){
        super(sum, date, reason);
        this.number = number;
    }
    @Override
    public void calculateCommission(){
        System.out.println("Комиссия за оплату картой составляет 1%, поэтому ваша комиссия составит " + (sum*0.01 + ""));
    }
    @Override
    public String toString() {
        return "CardPayment{" + super.toString() +
                ", cardNumber=****" + (number % 10000) + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        CardPayment p = (CardPayment) o;
        return number == p.number;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), number);
    }
}
class BankTransferPayment extends Payment{
    String name;
    BankTransferPayment(double sum, String date, String reason, String name){
        super(sum, date, reason);
        this.name = name;

    }
    @Override
    public void calculateCommission(){
        System.out.println("Комиссия за перевод составляет 2%, поэтому ваша комиссия составит " + (sum*0.02 + ""));
    }
    @Override
    public String toString() {
        return "BankTransferPayment{" + super.toString() +
                ", name='" + name + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        BankTransferPayment p = (BankTransferPayment) o;
        return Objects.equals(name, p.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), name);
    }
}




public class Task4_2 {
    public static void main(String[] args) {

        Payment[] payments = {
                new CashPayment(1000, "30.11.2026", "Продукты", 1500),
                new CashPayment(500, "30.11.2026", "Такси", 500),

                new CardPayment(2000, "30.11.2026", "Одежда", 123456789),
                new CardPayment(3000, "30.11.2026", "Техника", 987654321),

                new BankTransferPayment(5000, "30.11.2026", "Аренда", "Иван"),
                new BankTransferPayment(4000, "30.11.2026", "Коммунальные услуги", "Пётр")
        };

        double totalCommission = 0;

        for (Payment p : payments) {
            p.calculateCommission();

            if (p instanceof CardPayment) {
                totalCommission += p.sum * 0.01;
            }
            else if (p instanceof BankTransferPayment) {
                totalCommission += p.sum * 0.02;
            }

            System.out.println(p.getDescription());
            System.out.println(p.toString());
            System.out.println("----------------------------------------");
        }

        System.out.println("Общая сумма комиссий: " + totalCommission);
    }
}
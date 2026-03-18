public class Main {
    public static void main(String[] args) {
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        System.out.println("Чи є logger1 та logger2 одним об'єктом? " + (logger1 == logger2));

        logger1.log("Програма завантажена.");
        logger2.log("Користувач увійшов у систему.");

        Logger logger3 = Logger.getInstance();
        logger3.log("Виконано розрахунок даних.");

        logger1.showLogHistory();
    }
}
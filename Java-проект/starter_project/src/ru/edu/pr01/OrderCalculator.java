package ru.edu.pr01;

public class OrderCalculator {
    private static final double VAT_RATE = 20.0;
    private static final double FREE_THRESHOLD = 35.0;
    private static final double PROCESSING_FEE = 5.0;
    public static boolean isValid(int quantity, double unitPrice, double discountPercent) {
        return quantity >= 1 && quantity <= 10000
            && Double.isFinite(unitPrice) && unitPrice > 0 && unitPrice <= 5000000
            && Double.isFinite(discountPercent) && discountPercent >= 0 && discountPercent <= 30;
    }
    public static double calculateBase(int quantity, double unitPrice) {
        return quantity * unitPrice;
    }
    public static double applyDiscount(double base, double discountPercent) {
        return base - base * discountPercent / 100.0;
    }
    public static double calculateVat(double discounted, double vatPercent) {
        return discounted * vatPercent / 100.0;
    }
    public static double processingFee(double discounted) {
        return discounted >= FREE_THRESHOLD ? 0.0 : PROCESSING_FEE;
    }
    public static double calculateTotal(int quantity, double unitPrice, double discountPercent, double vatPercent) {
        if (!isValid(quantity, unitPrice, discountPercent)
                || !Double.isFinite(vatPercent) || vatPercent < 0)
            throw new IllegalArgumentException("Некорректные параметры заказа");
        double base = calculateBase(quantity, unitPrice);
        double discounted = applyDiscount(base, discountPercent);
        return discounted + calculateVat(discounted, vatPercent) + processingFee(discounted);
    }
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in)
            .useLocale(java.util.Locale.US);
        System.out.println("Введите количество, цену и скидку:");
        if (!sc.hasNextInt()) { System.out.println("Ошибка: количество"); return; }
        int quantity = sc.nextInt();
        if (!sc.hasNextDouble()) { System.out.println("Ошибка: цена"); return; }
        double price = sc.nextDouble();
        if (!sc.hasNextDouble()) { System.out.println("Ошибка: скидка"); return; }
        double discount = sc.nextDouble();
        if (!isValid(quantity, price, discount)) {
            System.out.println("Ошибка: количество 1–10000, цена (0; 5000000], скидка 0–30");
            return;
        }
        double base = calculateBase(quantity, price);
        double after = applyDiscount(base, discount);
        double total = calculateTotal(quantity, price, discount, VAT_RATE);
        System.out.printf(java.util.Locale.US,
            "База: %.2f руб.%nСкидка: %.2f руб.%nНДС: %.2f руб.%nОбработка: %.2f руб.%nИтого: %.2f руб.%n",
            base, base - after, calculateVat(after, VAT_RATE), processingFee(after), total);
    }
}

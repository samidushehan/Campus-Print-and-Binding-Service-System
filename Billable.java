public interface Billable {
    public abstract double calculateBill();
    default void printReceipt(){
        System.out.println("Receipt generate");
    }
    static void showPaymentPolicy(){
        System.out.println("All charges are in LKR.");
    }

    //void prinReceipt();
}

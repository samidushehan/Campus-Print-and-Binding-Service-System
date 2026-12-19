public class PrintServiceApp {
    public static void main(String[] args) {

        Billable.showPaymentPolicy();
        System.out.printf("Promotional Discount Rate: %.0f%%%n%n", Discountable.DISCOUNT_RATE * 100);

        Billable[] orders = new Billable[3];
        orders[0] = new DocumentPrint("Nimal", 40);
        orders[1] = new PosterPrint("Kamal", 3);
        orders[2] = new BindingOder("Amali", 4);

        double totalBill = 0.0;
        double totalDiscount = 0.0;
        int eligibleOrders = 0;

        System.out.println("=== Processing Orders ===");

        for (Billable order : orders) {
            double bill = order.calculateBill();
            totalBill += bill;

            if (order instanceof PrintJob) {
                PrintJob job = (PrintJob) order;
                System.out.println(job.toString());
            }

            System.out.printf("Payable Bill: Rs. %.2f%n", bill);
            order.printReceipt();

            if (order instanceof Discountable) {
                Discountable disc = (Discountable) order;
                double discount = disc.calculateDiscount();
                totalDiscount += discount;
                eligibleOrders++;
                System.out.printf("Discount Applied: Rs. %.2f%n", discount);
            }

            System.out.println("---------------------------");
        }
        System.out.println("=== Summary Report ===");
        System.out.printf("Overall Bill Total: Rs. %.2f%n", totalBill);
        System.out.printf("Total Discount Given: Rs. %.2f%n", totalDiscount);
        System.out.println("Discount-Eligible Orders: " + eligibleOrders);
        System.out.println("Total Print Jobs Created: " + PrintJob.getTotalPrintJobs());

        System.out.println("\n=== Invalid Input Tests ===");
        PosterPrint invalidPoster = new PosterPrint(" ", 0);
        BindingOder invalidBinding = new BindingOder(null, -1);

        System.out.printf("Invalid Poster Bill: Rs. %.2f%n", invalidPoster.calculateBill());
        System.out.printf("Invalid Binding Bill: Rs. %.2f%n", invalidBinding.calculateBill());
        System.out.println("Updated Total Print Jobs: " + PrintJob.getTotalPrintJobs());
    }
}

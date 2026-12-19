public class DocumentPrint extends PrintJob implements Billable{
    private int pages;
    public DocumentPrint(String customerName , int pages){
        super(customerName);
        if (pages < 1) {
            System.out.println("Warning: Number of pages must be at least 1. Setting to 1.");
            this.pages = 1;
        } else {
            this.pages = pages;
        }
    }
    @Override
    public double calculatePrintingCost(){
        return pages * 5.00;
    }

    @Override
    public double calculateBill(){
        return calculatePrintingCost();
    }
}

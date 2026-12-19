public class PosterPrint extends PrintJob implements Billable,Discountable{
    private int copies;

    public PosterPrint(String customerName , int copies){
        super(customerName);
    }
    @Override
    public double calculatePrintingCost(){
        return copies * 200.00;
    }
    @Override
    public double calculateDiscount(){
        return calculatePrintingCost() * DISCOUNT_RATE;
    }
    @Override
    public double calculateBill(){
        return calculatePrintingCost()-calculateDiscount();
    }

}

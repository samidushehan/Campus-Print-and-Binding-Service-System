public class BindingOder implements Billable,Discountable{
    private String customerName;
    private int books;

    public BindingOder(String customerName , int books){
        if (customerName == null || customerName.isEmpty()){
            System.out.println("Warning! Unknown Customer.");
            this.customerName = "Unknown Customer";
        }else{
            this.customerName = customerName;
        }
        if (books < 1  ){
            System.out.println("Warning! No books or invalid");
            this.books=1;
        }else{
           this.books = books;
        }
    }
    @Override
    public double calculateDiscount(){
        return (books * 150.00)*DISCOUNT_RATE;
    }
    @Override
    public double calculateBill(){
        return (books * 150.00) - calculateDiscount();
    }
    @Override
    public void printReceipt(){
        System.out.println("Binding receipt generated for "+customerName);
    }
}

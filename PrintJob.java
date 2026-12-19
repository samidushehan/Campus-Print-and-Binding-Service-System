public abstract class PrintJob {
    private final int jobId;
    private String customerName ;
    private static int totalPrintJobs = 0;

    public PrintJob( String customerName ){
        totalPrintJobs++;
        this.jobId = 1000 + totalPrintJobs;
        setCustomerName(customerName);
    }
    public int getJobId(){
        return jobId;
    }
    public String getCustomerName(){
        return customerName;
    }
    public void setCustomerName(String customerName){
        if (customerName == null || customerName.isEmpty()){
            System.out.println("Warning! Unknown Customer.");
            this.customerName = "Unknown Customer";
        }else{
            this.customerName = customerName;
        }
    }
    public static double getTotalPrintJobs(){
        return totalPrintJobs;
    }
    public abstract double calculatePrintingCost();

    @Override
    public String toString(){
        return "Job Id : "+jobId +" Customer Name : "+customerName + " Printing Cost : "+calculatePrintingCost();
    }


}

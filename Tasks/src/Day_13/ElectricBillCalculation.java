package Day_13;

public class ElectricBillCalculation {
    public static void main(String[] args) {
        ElectricBill eb = new ElectricBill("Mano",122,150);
        System.out.println("Electricity Bill Amount : "+eb.generateBill());
    }
}
class ElectricBill{
    private String name;
    private int customerId;
    private int totalUnits;

    public ElectricBill(String name, int customerId, int totalUnits) {
        this.name = name;
        this.customerId = customerId;
        this.totalUnits = totalUnits;
    }
    public double generateBill(){
        double result = 0;
        if(totalUnits<=50){
            result = totalUnits*3.0;
        }else if(totalUnits>50 && totalUnits<=100){
            result = (50*3.0)+(totalUnits-50)*5.0;
        }else if(totalUnits>100 && totalUnits<=200){
            result = (50*3.0)+(50*5.0)+(totalUnits-100)*7.0;
        }else{
            result = (50*3.0)+(50*5.0)+(100*7.0)+(totalUnits-200)*10.0;
        }
        return result;
    }
}

package Day_16;

interface ElectricityBill {
    double calculateTotalBillAmount(double totalUnits);
}
public class EBLambda {
    public static void main(String[] args) {
        ElectricityBill eb = (totalUnits) ->{
            if(totalUnits<=50){
                return totalUnits*3.0;
            }else if(totalUnits>50 && totalUnits<=100){
                return (50*3.0)+(totalUnits-50)*5.0;
            }else if(totalUnits>100 && totalUnits<=200){
                return (50*3.0)+(50*5.0)+(totalUnits-100)*7.0;
            }else{
                return  (50*3.0)+(50*5.0)+(100*7.0)+(totalUnits-200)*10.0;
            }
        };
        double totalUnits = 122.12;
        double result = eb.calculateTotalBillAmount(totalUnits);

        System.out.println("Total Amount : "+result);
    }
}

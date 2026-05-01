package Sept_10_25;

public class ShippingFee{

public static void calculateFee(Package pkg){
   if(pkg.getPackageWeight()<=5 && pkg.getPackageWeight()<=100){
     pkg.setFeeAmount(5);
   }
   else{
     pkg.setFeeAmount(10);
   } if(pkg.getPackageWeight()>5 && pkg.getPackageWeight()<=20 && pkg.getShippingDistance()<=100){
     pkg.setFeeAmount(10);
   }else{
     pkg.setFeeAmount(20);
   }
   if(pkg.getPackageWeight()>20 && pkg.getShippingDistance()<=100){
    pkg.setFeeAmount(20);
   }else{
    pkg.setFeeAmount(40);
   }
   
}
}
package Sept_10_25;

public class Package{
    private double packageWeight;
    private int shippingDistance;
    private double feeAmount;

    public void setpackageWeight(double packageWeight){
        if(packageWeight>0){
            this.packageWeight=packageWeight;
        }else{
            System.out.println("Invalid weight");
            System.exit(0);
        }
    }
    public void setShippingDistance(int shippingDistance){
        this.shippingDistance=shippingDistance;
    }

    public double getPackageWeight(){
        return packageWeight;
    }
    public double getShippingDistance(){
        return shippingDistance;
    }
    public void setFeeAmount(double feeAmount){
        this.feeAmount=feeAmount;
    }
    public double getFeeAmount(){
        return feeAmount;
    }
}

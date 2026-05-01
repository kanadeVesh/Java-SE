package Sept_08_25;

public class EmployeeSalaryCalculator {
    private double basicSalary;
    private double hra;
    private double da;
    private double taxPercentage;
    
    
    public void setBasicSalary(double basicSalary) {
		this.basicSalary = basicSalary;
	}
    public void setHra(double hra) {
		this.hra = hra;
	}
    public void setDa(double da) {
		this.da = da;
	}
    public void setTaxPercentage(double taxPercentage) {
		this.taxPercentage = taxPercentage;
	}
    
    public double getBasicSalary() {
		return basicSalary;
	}
    public double getHra() {
		return hra;
	}
    public double getDa() {
		return da;
	}
    public double getTaxPercentage() {
		return taxPercentage;
	}
    
    public double calculateGrossSalary() {
   double grossSalary=basicSalary+hra+da;
    	return grossSalary;
    }
    
    public double calculateNetSalary() {
    	double grossSalary=basicSalary+hra+da;
    	double netSalary= grossSalary-(grossSalary*taxPercentage/100);
    	return netSalary;
    }
    
}

package com.nit.mobileFunctions;

public class Mobile {
	private SIM sim;
public void insertSim(String simName) throws Exception{
	try {
		Class cls=Class.forName(simName);
		Object obj=cls.newInstance();
		
		if(obj instanceof SIM) {
			this.sim=(SIM)obj;
		}else {
			throw new Exception(simName+" is not a sim");
		}
	}catch(Exception e) {
		System.out.println(e.getMessage());
	}
}

public void recharge(double amount) {
	sim.recharge(amount);
}

public void currentbalance() {
	sim.currentBalance();
}

public String call(long mn) {
	return sim.call(mn);
}

public String sms(long mn,String msg) {
	return sim.sms(mn, msg);
}
}

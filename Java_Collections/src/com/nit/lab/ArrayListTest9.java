package com.nit.lab;

import java.util.ArrayList;

public class ArrayListTest9 {
public static void main(String[] args) {
	ArrayList<String> resignedEmp=new ArrayList<String>();
	resignedEmp.add("Riya");
	resignedEmp.add("Sonali");
	resignedEmp.add("Swati");
	resignedEmp.add("tanu");
	
	System.out.println("Employees resigned  list:");
	resignedEmp.forEach(System.out::println);
    resignedEmp.clear();
    System.out.println("Employee Exit List cleared. Size: "+resignedEmp.size());
	
}
}

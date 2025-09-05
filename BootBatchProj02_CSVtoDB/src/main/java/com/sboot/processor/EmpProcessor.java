package com.sboot.processor;

import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

import com.sboot.entity.Employee;

@Component("empProcessor")
public class EmpProcessor implements ItemProcessor<Employee, Employee> {

	@Override
	public Employee process(Employee item) throws Exception {
		
//		if(item.getEmpsal()>=100000.0)
//		{
//			item.setGrossSal(item.getEmpsal()+(item.getEmpsal()*0.4));
//			item.setNetSal(item.getGrossSal()-(item.getGrossSal()*0.2));
//			return item;
//		}
		
		if(item.getEmpno()<=100)
		{
			item.setEmpsal(item.getEmpsal()-100000.0);
			return item;
		}
		
		
		return null;
	}

}

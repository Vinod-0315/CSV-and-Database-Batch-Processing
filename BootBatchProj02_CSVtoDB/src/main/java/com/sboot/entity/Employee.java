package com.sboot.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name="Employee_Batch")
@NoArgsConstructor
@RequiredArgsConstructor
@AllArgsConstructor
@Data
public class Employee {

	@Id
	private Integer empno;
	@Column(length=30)
	@NonNull
	private String empname;
	@Column(length=30)
	@NonNull
	private String empadd;
	@NonNull
	private Double empsal;
	@NonNull
	private Integer empdeptno;
	@Column(length=30)
	@NonNull
	private String empgender;
	@Column
	private Double grossSal;
	@Column
	private Double netSal;
}

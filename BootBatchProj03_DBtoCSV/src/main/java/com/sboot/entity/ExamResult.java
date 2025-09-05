package com.sboot.entity;

import java.util.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class ExamResult {
	
	
	private Integer id;
	private Date dob;
	private Integer semester;
	private Float percentage;
	

}

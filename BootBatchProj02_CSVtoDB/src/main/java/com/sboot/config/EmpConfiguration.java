package com.sboot.config;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.batch.item.data.builder.RepositoryItemWriterBuilder;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.transaction.PlatformTransactionManager;

import com.sboot.entity.Employee;
import com.sboot.listener.JobListener;
import com.sboot.processor.EmpProcessor;
import com.sboot.repo.IEmployee;

@Configuration
public class EmpConfiguration {
	
	
	@Autowired
	private IEmployee empRepo;
	
	@Autowired
	private EmpProcessor processor;
	
	
	@Autowired
	private JobListener listener;
	
	@Bean(name="reader")
	public ItemReader createReader()
	{
		return new  FlatFileItemReaderBuilder<Employee>().name("file-reader").resource(new ClassPathResource("Employee_Info.csv")).delimited().names("empno","empname","empadd","empsal","empdeptno","empgender").targetType(Employee.class).build();
	}
	
	
	@Bean(name="writer")
	public RepositoryItemWriter<Employee> createWriter()
	{
		return new RepositoryItemWriterBuilder<Employee>().repository(empRepo).methodName("save").build();
	}
	
	@Bean(name="step")
	public Step creatStep(JobRepository repo,PlatformTransactionManager trans)
	{
		return new StepBuilder("step",repo).<Employee,Employee>chunk(3, trans).reader(createReader()).processor(processor).writer(createWriter()).build();
	}

	@Bean(name="job")
	public Job createJob(JobRepository repo,Step step)
	{
		
		return new JobBuilder("job",repo).incrementer(new RunIdIncrementer()).listener(listener).start(step).build();
	}
}

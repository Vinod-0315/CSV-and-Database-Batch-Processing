package com.sboot.config;

import javax.sql.DataSource;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.batch.item.database.builder.JdbcCursorItemReaderBuilder;
import org.springframework.batch.item.file.FlatFileItemWriter;
import org.springframework.batch.item.file.builder.FlatFileItemWriterBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import org.springframework.transaction.PlatformTransactionManager;

import com.sboot.entity.ExamResult;
import com.sboot.listener.JobListener;
import com.sboot.processor.ExamProcessor;

@Configuration
public class ExamResultConfiguration {
	
	
	@Autowired
	private ExamProcessor processor;
	
	@Autowired
	private DataSource ds;
	
	@Autowired
	private JobListener listener;
	
	@Bean(name="reader")
	public ItemReader createReader()
	{
		return new  JdbcCursorItemReaderBuilder().name("jdbc-reader").dataSource(ds).sql("select id,dob,percentage,semester from examresult").beanRowMapper(ExamResult.class).build();
	}
	
	 
	@Bean(name="writer")
	public FlatFileItemWriter<ExamResult> createWriter()
	{
		return new FlatFileItemWriterBuilder<ExamResult>().name("writer").resource(new FileSystemResource("topbrain.csv")).lineSeparator("\r\n").delimited().delimiter(",").names("id","dob","percentage","semester").build();
	}
	
	@Bean(name="step")
	public Step creatStep(JobRepository repo,PlatformTransactionManager trans)
	{
		return new StepBuilder("step",repo).<ExamResult,ExamResult>chunk(3, trans).reader(createReader()).processor(processor).writer(createWriter()).build();
	}

	@Bean(name="job")
	public Job createJob(JobRepository repo,Step step)
	{
		
		return new JobBuilder("job",repo).incrementer(new RunIdIncrementer()).listener(listener).start(step).build();
	}
}

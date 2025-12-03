package com.mongo.MongoDBConnection.Config;


import com.mongo.MongoDBConnection.Model.Product;
import com.mongo.MongoDBConnection.Service.ProductService;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;

@Configuration
public class BatchConfig {


    @Bean
    public FlatFileItemReader<Product> reader() {
        FlatFileItemReader<Product> reader = new FlatFileItemReader<>();
        reader.setResource(new ClassPathResource("Untitled spreadsheet - Sheet1.csv")); // CSV in src/main/resources
        reader.setLinesToSkip(1); // skip header

        // Line mapper
        DefaultLineMapper<Product> lineMapper = new DefaultLineMapper<>();

        // Tokenizer
        DelimitedLineTokenizer tokenizer = new DelimitedLineTokenizer();
        tokenizer.setDelimiter(",");
        tokenizer.setNames("id", "name", "subject", "age", "phno");
        lineMapper.setLineTokenizer(tokenizer);

        // Field mapper
        BeanWrapperFieldSetMapper<Product> fieldSetMapper = new BeanWrapperFieldSetMapper<>();
        fieldSetMapper.setTargetType(Product.class);
        lineMapper.setFieldSetMapper(fieldSetMapper);

        lineMapper.afterPropertiesSet();
        reader.setLineMapper(lineMapper);

        return reader;
    }

    // ========================= PROCESSOR =========================
    @Bean
    public ItemProcessor<Product, Product> processor() {
        return product -> {
            // Example: Convert name to uppercase before saving
            product.setName(product.getName().toUpperCase());
            return product;
        };
    }

    // ========================= WRITER =========================
    @Bean
    public ItemWriter<Product> writer(ProductService productService) {
        return items -> {
            for (Product product : items) {
                productService.saveProduct(product); // save to DB or do your custom logic
            }
        };
    }

    // ========================= STEP =========================
    @Bean
    public Step step(JobRepository jobRepository,
                     DataSourceTransactionManager transactionManager,
                     FlatFileItemReader<Product> reader,
                     ItemProcessor<Product, Product> processor,
                     ItemWriter<Product> writer) {
        return new StepBuilder("step1", jobRepository)
                .<Product, Product>chunk(5, transactionManager)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();
    }

    // ========================= JOB =========================
    @Bean
    public Job job(JobRepository jobRepository, JobCompletionNotificationImpl listener, Step step) {
        return new JobBuilder("productJob", jobRepository)
                .incrementer(new RunIdIncrementer())
                .listener(listener)
                .start(step)
                .build();
    }
}
package com.reconciliation.financial_reconciliation_engine.batch;

import com.reconciliation.financial_reconciliation_engine.domain.BankTransaction;
import com.reconciliation.financial_reconciliation_engine.domain.ReconciliationResult;
import com.reconciliation.financial_reconciliation_engine.exception.InvalidTransactionException;

import jakarta.persistence.EntityManagerFactory;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;

import org.springframework.batch.infrastructure.item.database.JpaCursorItemReader;
import org.springframework.batch.infrastructure.item.database.JpaItemWriter;
import org.springframework.batch.infrastructure.item.database.builder.JpaCursorItemReaderBuilder;
import org.springframework.batch.infrastructure.item.database.builder.JpaItemWriterBuilder;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.dao.TransientDataAccessException;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class ReconciliationBatchConfig {

    @Bean
    public JpaCursorItemReader<BankTransaction> bankTransactionReader(
            EntityManagerFactory entityManagerFactory) {

        return new JpaCursorItemReaderBuilder<BankTransaction>()
                .name("bankTransactionReader")
                .entityManagerFactory(entityManagerFactory)
                .queryString("""
                    SELECT b
                    FROM BankTransaction b
                    WHERE NOT EXISTS (
                        SELECT 1
                        FROM ReconciliationResult r
                        WHERE r.transactionId = b.transactionId
                    )
                    ORDER BY b.id
                    """)
                .build();
    }

    @Bean
    public JpaItemWriter<ReconciliationResult> reconciliationWriter(
            EntityManagerFactory entityManagerFactory) {

        return new JpaItemWriterBuilder<ReconciliationResult>()
                .entityManagerFactory(entityManagerFactory)
                .usePersist(true)
                .build();
    }

    @Bean
    public Step reconciliationStep(
            JobRepository jobRepository,
            PlatformTransactionManager transactionManager,
            JpaCursorItemReader<BankTransaction> bankTransactionReader,
            ReconciliationProcessor processor,
            JpaItemWriter<ReconciliationResult> reconciliationWriter,
            ReconciliationSkipListener skipListener) {

        return new StepBuilder("reconciliationStep", jobRepository)
                .<BankTransaction, ReconciliationResult>chunk(100)
                .transactionManager(transactionManager)

                .reader(bankTransactionReader)
                .processor(processor)
                .writer(reconciliationWriter)

                .faultTolerant()

                .retry(TransientDataAccessException.class)
                .retryLimit(3)

                .skip(InvalidTransactionException.class)
                .skipLimit(10)

                .listener(skipListener)

                .build();
    }

    @Bean
    public Job reconciliationJob(
            JobRepository jobRepository,
            Step reconciliationStep) {

        return new JobBuilder("reconciliationJob", jobRepository)
                .start(reconciliationStep)
                .build();
    }
}
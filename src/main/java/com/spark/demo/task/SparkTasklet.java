package com.spark.demo.task;

import org.apache.spark.sql.SparkSession;
import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.security.UserGroupInformation;

public class SparkTasklet implements Tasklet {

    @Override
    public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) {
        // Nécessaire sur Windows pour Spark (Hadoop + winutils.exe)
        System.setProperty("hadoop.home.dir", "C:\\hadoop\\hadoop-3.3.4");
        System.setProperty("HADOOP_USER_NAME", "root");
        System.setProperty("HADOOP_SECURITY_AUTHENTICATION", "simple");

        Configuration hadoopConf = new Configuration();
        hadoopConf.set("hadoop.security.authentication", "simple");
        UserGroupInformation.setConfiguration(hadoopConf);

        // Création de la session Spark
        SparkSession spark = SparkSession.builder()
                .appName("SpringBatchSparkJob")
                .master("local[*]") // mode local, utilise tous les cœurs dispo
                .config("spark.ui.enabled", "false") // désactive Spark UI
                .getOrCreate();

        // Exemple de lecture d’un fichier JSON depuis resources
        Dataset<Row> df = spark.read()
                .option("multiline", "true")   // indispensable avec un tableau JSON
                .json("src/main/resources/donnees.json");

        // Affiche le contenu du DataFrame
        df.show();

        // Arrêt de Spark
        spark.stop();

        return RepeatStatus.FINISHED;
    }
}

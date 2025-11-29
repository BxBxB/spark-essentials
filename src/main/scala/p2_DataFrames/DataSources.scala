package p2_DataFrames

import org.apache.spark.sql.classic.SparkSession

object DataSources extends App {
  /**
   * Exercise: read the movies DF, then write it as
   * - tab-separated values file
   * - snappy Parquet
   * - table "public.movies" in the Postgres DB
   */

  val spark = SparkSession.builder()
    .appName("DataSources")
    .config("spark.master", "local")
    .getOrCreate()

  val moviesDF = spark.read
    .format("json")
    .load("resources/data/movies.json")

  moviesDF.printSchema()
  moviesDF.show()

//  moviesDF.write.format("csv")
//    .option("sep", "\t")
//    .option("header", "true")
//    .save("src/main/resources/out/movies.csv")

  moviesDF.write
    .format("csv")
    .option("header", "true")
    .option("sep", "\t")
    .save("src/main/resources/data/movies.csv")


}

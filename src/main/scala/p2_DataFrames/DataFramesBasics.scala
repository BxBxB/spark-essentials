package p2_DataFrames

import org.apache.spark.sql.classic.SparkSession

object DataFramesBasics extends App {
  val spark = SparkSession.builder()
    .appName("DataFrames Basics")
    .config("spark.master", "local")
    .getOrCreate()

  val firstDF = spark.read
    .format("json")
    .option("inferSchema", "true")
    .load("src/main/resources/data/cars.json")

  firstDF.show()

  // 1
  import spark.implicits._

  val smartPhone = Seq(
    ("Samsung", "S21", 2342, 35),
    ("Xaiomi", "Note", 3544, 43),
    ("Apple", "iPhone", 5466, 54),
    ("Nothing", "Phone", 3455, 64)
  )

  val smartPhoneDF = smartPhone.toDF("make", "model", "screen_size", "megapixels")

  smartPhoneDF.show()

  // 2

  val moviesDF = spark.read
    .format("json")
    .option("inferSchema", "true")
    .load("src/main/resources/data/movies.json")

  moviesDF.printSchema()

  println(s"rows: ${moviesDF.count()}")
  moviesDF.show()

}

import org.scalatest.funsuite.AnyFunSuite
import org.apache.spark.sql.SparkSession

class TransformationsTest extends AnyFunSuite {

  val spark: SparkSession = SparkSession.builder()
    .master("local[*]")
    .appName("UnitTest")
    .getOrCreate()

  import spark.implicits._

  test("cleanData should filter out null and age <= 18, and capitalize names") {
    val inputDF = List(
      ("john", Some(25)),
      ("mike", Some(17)),
      ("lisa", None),
      ("sara", Some(30))
    ).toDF("name", "age")


    test("cleanData should filter out null and age <= 18, and capitalize names") {
      val data = List((1, "mohan", 15000), (2, "vinay", 56000), (3, "vijay", 4000))
        .toDF("id", "name", "salary")


      val resultDF = test3.cleanData(inputDF)


      val result = resultDF.select("name_cleaned", "age").collect().map(r => (r.getString(0), r.getInt(1))).toSet

      assert(result == Set(("John", 25), ("Sara", 30)))
    }
  }

}
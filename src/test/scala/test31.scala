import org.scalatest.funsuite.AnyFunSuite
import org.apache.spark.sql.SparkSession

class Transformations1Test extends AnyFunSuite {

  val spark: SparkSession = SparkSession.builder()
    .master("local[*]")
    .appName("UnitTest")
    .getOrCreate()

  import spark.implicits._

  test("cleanData should filter out null and age <= 18, and capitalize names") {
    val data=List((1,"vijay",180000),(2,"veer",560000),(3,"meera",4000))
      .toDF("id","name","salary")





      val resultDF = test3.salaryCategory(data)



      val result = resultDF.select("id", "name","salary","salary_category").collect().map(r => (r.getInt(0), r.getString(1),r.getInt(2),r.getString(3))).toSet

      assert(result == Set((1,"vijay",180000,"High"), (2,"veer",560000,"High"),(3,"meera",4000,"Low")))
    }




  }


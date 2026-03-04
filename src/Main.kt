import java.util.Locale.getDefault
import kotlin.random.Random

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
fun main() {
//    val a = 1
//    var b = 2
//    println("a = $a, b = $b")
//    println("a + b = ${a + b}")
//    intStudy() //有返回值，但是也可以不用变量接收
//    varAndVal()
//    stringStudy()
//    nullStudy()
//    getInput()
//    valSafe()

//    letOrRunOrApply()
//    eg1()
//    handleNullValues()
    useClass()

    val employeeGen = EmployeeGen(5000, 10000)
    val employee = employeeGen.generateEmployee()
    println("员工信息：$employee")
    employeeGen.minSalary = 10000
    employeeGen.maxSalary = 55000
    val employee2 = employeeGen.generateEmployee()
    println("员工信息：$employee2")
}

data class UserInfo(
    val name: String,
    val age: Int,
    val city: String?,
)

data class LoginInfo(
    val username: String,
    val password: String,
)

data class Orders(val id: String?, val items: MutableList<String>?)

data class EmpUser(
    val userInfo: UserInfo,
    val loginInfo: LoginInfo,
    val orders: Orders,
    var salary: Int?
)

class EmployeeGen(var minSalary: Int,var maxSalary: Int,) {
    fun generate(): Int {
        return Random.nextInt(minSalary, maxSalary)
    }

//  生成员工
    fun generateEmployee(): EmpUser {
        val salary = generate()
        return EmpUser(
            UserInfo("张三", 18, null),
            LoginInfo("张三", "123456"),
            Orders("A123", mutableListOf("Apple")),
            salary = salary
        )
    }
}

fun useClass() {
    val empUser = EmpUser(
        UserInfo("张三", 18, null),
        LoginInfo("张三", "123456"),
        Orders("A123", mutableListOf("Apple")),
        salary = null
    )

    println("empUser.userInfo.name = $empUser")
}


class Employee(val name: String, var salary: Int) {

}


//var 和 val 的区别
fun varAndVal() {
    var a = 1
    val b = 2
    a += 1
//    b += 1  // val 不能改变
}

fun stringStudy() {
    val a = "hello"
    val b = "world"
    val c = a + b

    val d = """
        |多行字符串
        |多行字符串
    """.trimMargin() // trimMargin 删除 |

    val e = """
        >多行字符串
        >多行字符串
    """.trimMargin(">") // trimMargin 删除 >

    println("d = $d")
    println("e = $e")

    val f = 'a' //字符 不能用 ""
    val g = 'b'
    val h =
        println("f + g = $f$g")


    println("a + b = $c")
}


//kotlin int类型 Short Int Long Byte Float Double
//    Short 不能赋值Int,小类型不能赋给大类型
fun intStudy(): Int {
    val a = 1
    val b = 2
    val c = a + b

    val e: Short = 10000 //区间 short最小值：-32768 short最大值：32767
    val f: Int = 1000000000 //区间 int最小值：-2147483648 int最大值：2147483647
    val g: Long = 1000000000000000000 //区间 long最小值：-9223372036854775808 long最大值：9223372036854775807
    val h: Byte = 127 //区间 byte最小值：-128 byte最大值：127
    val i: Float = 1.0f //区间 float最小值：-3.4028235E38 float最大值：3.4028235E38
    val j: Double = 1.0 //区间 double最小值：-1.7976931348623157E308 double最大值：1.7976931348623157E308

    println("a + b = $c")

    return a + b
}

//空类型安全
fun nullStudy() {
    var a: String? = "hello"
    a = null
    a = "world"
    println(getDefault())
    println(a?.length)
    println(a?.uppercase(getDefault()))
    // a.uppercase(getDefault()) 是为什么？ ？. 表示 a 不为 null 时调用 uppercase() 方法，
    println(a?.uppercase(getDefault()) ?: "a is null")
}

fun getInput(): String? {
    val input = readlnOrNull()
    println("input = $input")
    return input
}

fun valSafe() {
    var c: Int? = null
    var b = c?.plus(1) ?: 0
    println("b = $b")
}

data class Person(
    val name: String,
    val age: Int,
    val height: Int?
)

class Person2 {
    var name: String = ""
    var age: Int = 0
    fun log() = println("name = $name, age = $age")
}

fun letOrRunOrApply() {
    val a: String? = "hello"
    val b = a?.let {
        println("it = $it")
        it.length
    } ?: 0
    println("b = $b")

    val c = a?.run {
        println("this = $this")
        this.length
    } ?: "a is null"
    println("c = $c")

    val d = a?.apply {
        println("this = $this")
    } ?: "a is null"
    println("d = $d")

    val my: Person? = Person("张三", 18, 1)
    val desc = my?.run {
        if (height != null) {
            "我的名字是$name,我的年龄是$age,我的身高是$height"
        } else {
            "我的名字是$name,我的年龄是$age"
        }
    } ?: "暂时没有数据"
    println("desc = $desc")

    val my2: Person2 = Person2()
    my2.apply {
        name = "张三"
        age = 181
        log()
    }.log()

    val my3: Person2? = Person2()
    my3.apply {
        this?.name = "张三2"
        this?.age = 160
//        log()
        this!!.log()
    }?.log() ?: "暂时没有数据"
}

data class Order(val id: String?, val items: MutableList<String>?)

var currentOrder: Order? = Order("A123", mutableListOf("Apple"))

fun eg1() {

    currentOrder?.id?.let {
        println("当前订单的ID是：$it")
    }
//    val itemCount = currentOrder?.items?.size ?: 0
//    val itemCount = currentOrder?.items?.size ?: run {
//        println("当前订单没有商品")
//        0
//    }
    val itemCount = currentOrder?.run {
        items?.size ?: 0
    } ?: 0

    println("当前订单的商品数量是：$itemCount")

    val newItems = currentOrder?.apply {
        items?.add("Orange")
    }?.run {
        items?.size ?: 0
    }
    val newItems2 = currentOrder?.apply {
        items?.add("Orange")
    }?.let {
        println("最新商品是：${it.items}")
    }
    println("最新商品是：$newItems")
    println("最新商品是：$newItems2")

    // 测试空值情况
    currentOrder = null
    currentOrder?.apply {
        // 这行代码完全不会执行
        println("这行不会打印")
    }
    println("程序安全结束，没有崩溃！")
}

data class User(val name: String, val age: Int, val city: String?, val country: String, val email: String?)

//处理空值
fun handleNullValues() {
    val user = User("张三", 18, null, "中国", "")
    println("用户名：${user.name}")
    println("年龄：${user.age}")
    user.city?.let {
        println("城市：$it")
    } ?: println("没有城市")
    user.email?.let {
        println("邮箱：$it")
    } ?: println("没有邮箱")
    println("国家：${user.country}")
    println("邮箱：${user.email ?: "没有邮箱"}")

    val userDesc = user.run {
        var desc = "用户名：$name 年龄：$age"
        if (city != null) {
            desc += " 城市：$city"
        }
        if (email != null) {
            desc += " 邮箱：$email"
        }
        desc += " 国家：$country"
        desc
    }
    println("用户描述：$userDesc")
}
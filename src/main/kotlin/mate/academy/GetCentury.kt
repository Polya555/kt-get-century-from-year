package mate.academy

fun getCentury(year: Int) : Int {
    val CenturySize = 100
    var Century = 0
    if (!(year % CenturySize == 0)) {
        Century = year / CenturySize + 1
    } else {
        Century = year / CenturySize
    }
    return Century
}

package mate.academy

fun getCentury(year: Int) : Int {
    val centurySize = 100
    var century = 0
    if (!(year % centurySize == 0)) {
        century = year / centurySize + 1
    } else {
        century = year / centurySize
    }
    return century
}

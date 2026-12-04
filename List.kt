fun main() {
    val theList = listOf("one", "two", "three", "four")
    println(theList)
    val theMutableList = mutableListOf("one", "two", "three", "four")
    println(theMutableList)
    theMutableList.add("Five")
    println(theMutableList)

    //Method1
    for (i in theList.indices) {
        println(theList[i])
    }

    //Method2
    val itr = theList.listIterator()
    while (itr.hasNext()) {
        println(itr.next())
    }
    theList.forEach { println(it) }
}
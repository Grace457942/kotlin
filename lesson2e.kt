fun main (){
    // when statement-replaces if else if

    val marks=103

    when(marks){
        in 0..30->println("Below average")
        in 31..50->println("Average")
        in 51..70->println("Above average")
        in 71..100->println("Passed")

        else->println("invalied marks")
    }

    val day=4
    when (day){
        1->println("monday")
        2->println("tuesday")
        3->println("wednesday")
        4->println("thursday")
        5->println("friday")
        6->println("saturday")
    }
}
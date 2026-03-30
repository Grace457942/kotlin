fun main(){
    // using  if statment or when statment,create a program to find if given year is leap or not
   val year=1990
   if (year%4==0){
    println("this is a leap year")
   }
   else{
    println("this is not a leap year")
   }
   //when
   
   when (year%4){
    0->println("this is a leap year")
    else->println("this is not a leap year")
   }

}
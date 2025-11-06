public class statements {
    public static void main(String[] args) {
        // int age = 12;

        // if(age>=18){
            // System.out.println("you are eligible to vote ");             ///// IF STATEMENT
        // }else{
            // System.out.println("You are not eligible to vote");
        // }
        // int a = 12;
        // int b = 13;
        // if(a<b && a>=b){
            // System.out.println("hello!");                           //// IF - ELSE STATEMENT
        // }else{
            // System.out.println("dobbey");
        // }
        // int p = 8;
        // int q = 7;
        // int r = 9;
        // if(p>q && p>r){
            // System.out.println("greatest");
        // }else if(q>p && q>r){                                                   //// IF - ELSE - IF STATEMENT
            // System.out.println("smallest");
        // }else{
            // System.out.println("dumb");
        // }


        // int a1=5;
        // int result ;
        // result = a1%2 == 0?20:10;               ///TERNARY OPERATOR    if a1 %2 == 0 is true then it executes and gives the value after question mark
        // System.out.println(result);




        // int n= 15;
        // switch (n){
            // case 1:
            // System.out.println("january");
            // break;
            // case 2:
            // System.out.println("february");
            // break;
            // case 3:
            // System.out.println("march");
            // break;
            // case 4:
            // System.out.println("april");
            // break;
            // case 5:
            // System.out.println("may");
            // break;
            // case 6:
            // System.out.println("june");
            // break;
            // case 7:
            // System.out.println("july");
            // break;
            // case 8:
            // System.out.println("august");
            // break;
            // case 9:
            // System.out.println("september");
            // break;
            // case 10:
            // System.out.println("october");
            // break;
            // case 11:
            // System.out.println("november");
            // break;
            // case 12:
            // System.out.println("december");
            // break;
        // default:
            // System.out.println("choose the correct option");
        // }
        // }


        String day = "sunday";
        String result="ha";

        switch (day) {
            case "sunday", "monday" -> result="6:00 am";
            case "tuesday" -> result="7:00 am ";
            default-> result="8:00 am";     
        }
        System.out.println(result);

        

    }
    


}



package co.istad.throwwException;

public class throwException {
    public static void main(String[] args) {
//        try{
//            double divides = divide(10.0,0.0);
//            System.out.println(divides);
//        }catch (ArithmeticException e){
//            System.out.println(e.getMessage());
//        }
//
//
//        try{
//            double result = divide2(10,0);
//            System.out.println("result : " + result);
//        }catch (Exception e){
//            System.out.println(e.getMessage());
//        }

    }



    private static double divide(double x , double y){
        if(y == 0)
            throw new ArithmeticException("divide by zero is not allow");
        return  x/y ;
    }

    private static double divide2(double x , double y)throws Exception{
        if(y == 0)
            throw new Exception("hey it can not devide by 0!");
        return x / y ;
    }

}

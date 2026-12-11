public class Dsa {

    static int factorial(int n) {
        if(n == 0 || n == 1){
            return 1;
        }
        return n * factorial(n -1);
    }

    static int sumDigit(int n) {
        if(n == 0){
            return 0;
        }
        return (n % 10) + sumDigit(n /10);
    }
}

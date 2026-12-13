public class Calculator {
    public int add(int a, int b){
        return a + b;
    }
    public int dif(int a, int b){
        return a - b;
    }
    public int div(int a, int b){
        return a / b;
    }
    public int times(int a, int b){
        return a * b;
    }
    public int solver_kos(){
        return add(times(25, 2), 3);
    }

    public int solver_kor() {
        return div(dif(11, 3), 2);
    }
}
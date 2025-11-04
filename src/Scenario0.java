public class Scenario0 {
    public static void main(String[] args){
        // (a) myArr length is 6
        // (b) value of the first element is 4
        // (c) index of the last element is 5
        // (d) value of the third element is 15
        // (e) value of myArr[3] is 16
        // If we try to access myArr[10], it causes a runtime error: ArrayIndexOutOfBoundsException

        int[] myArr = {4, 8, 15, 16, 23, 42};

        System.out.println("(a) length of myArr: " + myArr.length);
        System.out.println("(b) first element: " + myArr[0]);
        System.out.println("(c) index of last element: " + (myArr.length - 1));
        System.out.println("(d) third element: " + myArr[2]);
        System.out.println("(e) value of myArr[3]: " + myArr[3]);

        System.out.println("Now trying myArr[10]...");
        System.out.println(myArr[10]);

        //sonda bilerek hata yapıldı.
    }
}


class GFG {
    public static void main(String[] args) {
        int[] scores = {80, 90, 85};

        ArrayBounds obj = new ArrayBounds();
        obj.printScore(scores);
    }
}

class ArrayBounds {
    void printScore(int[] scores) {
        try {
            System.out.println(scores[4]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("index out of range");
        } finally {
            System.out.println("the code is successfully been executed");
        }
    }
}

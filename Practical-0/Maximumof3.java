class Maximumof3 {
    int a;
    int b;
    int c;
    int l;

    public void check() {
        if (this.a >= this.b && this.a >= this.c) {
            l = a;
        } else if (this.b >= this.c && this.b >= this.a) {
            l = b;
        } else {
            l = c;
        }
    }
}

class Main {
    public static void main(String[] args) {
        Maximumof3 obj = new Maximumof3();

        // Assign values directly
        obj.a = 12;
        obj.b = 25;
        obj.c = 7;

        obj.check();

        System.out.println("The maximum value is: " + obj.l);
    }
}

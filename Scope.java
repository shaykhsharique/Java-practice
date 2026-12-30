public class Scope {
    public static void main(String[] args) {
        int a = 10; // Method scope: poora main() mein accessible
        int b = 20;
        String name = "Kunal";

        // --- 1. BLOCK SCOPE ---
        {
            // int a = 78; // ❌ error: bahar pehle se declared hai
            a = 100; // ✅ reassign kar sakte ho
            System.out.println(a); // 100
            int c = 99; // Block scope: sirf isi { } ke andar
            name = "Rahul";
            System.out.println(name); // Rahul
        }
        System.out.println(a); // 100
        System.out.println(name); // Rahul
        // System.out.println(c); // ❌ error: block ke bahar use nahi ho sakta

        // --- 2. FOR LOOP SCOPE ---
        for (int i = 0; i < 4; i++) {
            System.out.println(i);
            int num = 90;
            // int a = 10; // ❌ error: main() mein pehle se hai
        }
        // System.out.println(i); // ❌ error: loop ke bahar 'i' nahi hai
 
        // Method scope wala function call
        random(95);
    }

    // --- 3. METHOD SCOPE ---
    static void random(int marks) {
        int num = 67; // 'num' aur 'marks' sirf random() ke andar hi zinda hain
        System.out.println(num);   // 67
        System.out.println(marks); // 95
        // System.out.println(a);  // ❌ error: 'a' main() ka variable hai, yahan nahi milega
    }
}

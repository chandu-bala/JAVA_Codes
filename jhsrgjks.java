import java.util.*;

class jhsrgjks {
//     public static List<List<String>> check(String[] names) {
//         if (names == null || names.length == 0) {
//             return null;
//         }
//         List<List<String>> res = new ArrayList<>();
//         int n = names.length;
//         for (int i = 0; i < n - 1; i++) {
//             String s1 = names[i];
//             String s2 = names[i + 1];
//             int k = s1.length();
//             if (s1.charAt(k - 1) == s2.charAt(0)) {
//                 res.add(Arrays.asList(names[i], names[i + 1]));
//             } else {
//                 break;
//             }
//         }
//         return res;
//     }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//         List<String> names = new ArrayList<>();
        int v = sc.nextInt();
        int w=sc.nextInt();
        int w2=(w-2*v)/2;
        System.out.println("two wheele's : "+w2+ "Four wheels : "+(v-w2));
//         while (!s.equals("####")) {
//             names.add(s);
//             s = sc.nextLine();
//         }
//         System.out.println(check(names.toArray(new String[0])));
    }
}


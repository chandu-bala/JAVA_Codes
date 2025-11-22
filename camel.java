// import java.util.ArrayList;
// import java.util.Scanner;

// public class camel {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
//         int T = scanner.nextInt();
//         scanner.nextLine(); // Consume newline character
//         while (T-- > 0) {
//             int n = scanner.nextInt();
//             scanner.nextLine(); // Consume newline character
//             ArrayList<String> dictionary = new ArrayList<>();
//             for (int i = 0; i < n; i++) {
//                 dictionary.add(scanner.next());
//             }
//             String pattern = scanner.next();
//             ArrayList<String> matches = findMatches(dictionary, pattern);
//             if (matches.isEmpty()) {
//                 System.out.println("No match found");
//             } else {
//                 for (String match : matches) {
//                     System.out.println(match);
//                 }
//             }
//         }
//         scanner.close();
//     }

//     private static ArrayList<String> findMatches(ArrayList<String> dictionary, String pattern) {
//         ArrayList<String> matches = new ArrayList<>();
//         for (String word : dictionary) {
//             if (matchesPattern(word, pattern)) {
//                 matches.add(word);
//             }
//         }
//         return matches;
//     }

//     private static boolean matchesPattern(String word, String pattern) {
//         int patternIndex = 0;
//         for (int i = 0; i < word.length(); i++) {
//             if (patternIndex < pattern.length() && word.charAt(i) == pattern.charAt(patternIndex)) {
//                 patternIndex++;
//             }
//         }
//         return patternIndex == pattern.length();
//     }
// }
// Java to find CamelCase Pattern
// matching
import java.util.*;

class GFG {
	static void CamelCase(ArrayList<String> words,
						String pattern)
	{
		Map<String, List<String> > map
			= new HashMap<String, List<String> >();

		for (int i = 0; i < words.size(); i++) {

			String str = "";
			int l = words.get(i).length();
			for (int j = 0; j < l; j++) {

				if (words.get(i).charAt(j) >= 'A'
					&& words.get(i).charAt(j) <= 'Z') {
					str += words.get(i).charAt(j);
					map.put(str, list(map.get(str),
									words.get(i)));
				}
			}
		}

		boolean wordFound = false;

		for (Map.Entry<String, List<String> > it :
			map.entrySet()) {

			if (it.getKey().equals(pattern)) {
				wordFound = true;
				for (String s : it.getValue())
					System.out.print(s + "\n");
			}
		}

		// If word not found print
		// "No match found"
		if (!wordFound) {
			System.out.print("No match found");
		}
	}

	private static List<String> list(List<String> list,
									String str)
	{
		List<String> temp = new ArrayList<String>();
		if (list != null)
			temp.addAll(list);
		temp.add(str);
		return temp;
	}

	// Driver's Code
	public static void main(String[] args)
	{
		String arr[]
			= { "Hi",		 "Hello", "HelloWorld",
				"HiTech",	 "HiGeek", "HiTechWorld",
				"HiTechCity", "HiTechLab" };

		ArrayList<String> words
			= new ArrayList<String>(Arrays.asList(arr));

		// Pattern to be found
		String pattern = "HA";

		// Function call to find the
		// words that match to the
		// given pattern
		CamelCase(words, pattern);
	}
}

// This code is contributed by PrinciRaj1992

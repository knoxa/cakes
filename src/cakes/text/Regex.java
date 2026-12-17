package cakes.text;

import java.util.HashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Regex {

	public static Set<String> getAllMatches(Pattern pattern, String text) {
		
		return getAllMatches(pattern, text, 0);
	}

	
	public static Set<String> getAllMatches(Pattern pattern, String text, int groupNum) {
		
		Set<String> results = new HashSet<String>();
		Matcher matcher = pattern.matcher(text);

		while ( matcher.find() ) {
			results.add(matcher.group(groupNum).toLowerCase().replaceAll("\\s+", " ").trim());
		}
		
		return results;
	}

}

package cakes.files;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashSet;
import java.util.Set;

public class ListFiles {

	public static Set<String> processDirectory(File dir) throws FileNotFoundException {
		
		Set<String> results = new HashSet<String>();
		
		if ( !dir.isDirectory() ) {
			
			System.err.println("Error: \"" + dir.getAbsolutePath() + "\" is not a directory.");
			return results;
		}
		
		for ( File file : dir.listFiles() ) {
			
			if ( file.isDirectory() )  results.addAll(processDirectory(file));	
			else  results.add(processFile(file));
		}
		
		return results;
	}
	
	private static String processFile(File file) throws FileNotFoundException {
		
		return file.getAbsolutePath();
	}
}

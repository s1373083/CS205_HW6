package edu.monmouth.hw6;

import java.io.*;
import java.util.*;
import edu.monmouth.library.*;

public class HW6 {

	public static void main(String[] args) {
		
		if (args.length !=1) {
			System.err.println("Provide properties file");
			System.exit(1);
		}
		
		Properties props = new Properties();
		
		try {
			FileInputStream fis = new FileInputStream(args[0]);
			props.load(fis);
			
			String logFile = props.getProperty("log_file_name");
			String dataFile = props.getProperty ("libraryItem_file_name");
			String delimiter = props.getProperty ("delimiter");
			
			//Redirect the output 
			System.setOut(new PrintStream(logFile));
			System.setErr(new PrintStream(logFile));
			
			//Tree Sets
			Set <Book> bookSet = new TreeSet<>();
			Set<Journal> journalSet = new TreeSet<>();
			
			BufferedReader br = new BufferedReader(new FileReader(dataFile));
			String line;
			
			while ((line = br.readLine()) != null)  {
				try {
					String[] parts = line.split(delimiter);
					
					if (parts.length < 5) continue;
					
					String type = parts[0];
					
					if (type.equals("b")) {
						Book b = new Book(parts[1],parts[2],Integer.parseInt(parts[3]),StatusType.valueOf(parts[4]));
					bookSet.add(b);
				}
					else if (type.equals("j")) {
						Journal j = new Journal(parts[1],parts[2],Integer.parseInt(parts[3]),StatusType.valueOf(parts[4]));
					journalSet.add(j);
				}
			} catch (Exception e) {
				System.err.println("Bad record: " + line);
			}
		} 
			br.close();
		
			//compareTo: Print Books
			System.out.println("Books sorted by author/title:");
			for (Book b : bookSet) {
				System.out.println(b);
			}
			//by title 
			Set<Book> titleSet = new TreeSet<>(new BookTitle());
			titleSet.addAll(bookSet);
			
			System.out.println("\nBooks sorted by title: ");
			for (Book b : titleSet) {
				System.out.println(b);
			}
		
			//sort journals by editor 
			Set<Journal> editorSet = new TreeSet<>(new JournalEditor());
			editorSet.addAll(journalSet);
			
			System.out.println("\nJournals sorted by editor: ");
			for (Journal j : editorSet) {
				System.out.println(j);
			}
			
	} catch (Exception e) {
		e.printStackTrace();
	}
}
}

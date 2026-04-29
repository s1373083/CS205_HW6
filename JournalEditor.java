package edu.monmouth.hw6;

import java.util.Comparator;
import edu.monmouth.library.Journal;

public class JournalEditor implements Comparator<Journal> {
	@Override
	public int compare(Journal j1, Journal j2) {
		return j1.getEditor().compareTo(j2.getEditor());
	}

}

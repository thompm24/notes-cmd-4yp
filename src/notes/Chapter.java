package notes;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.file.Path;

public class Chapter {
	String lessonTitle;
	Data data;
	
	public Chapter(String lessonTitle, String lectureTitle) throws Exception {
		this.lessonTitle = lessonTitle;
		try {
		InputStream textFileInput = new FileInputStream("lectures/" + lectureTitle + "/lessons/" + lessonTitle + ".class");
		InputStream csvFileInput = new FileInputStream(lectureTitle + "/lessons/" + lessonTitle + ".csv");
		} catch (FileNotFoundException e) {
			throw new FileNotFoundException("File for " + lectureTitle + "/" + lessonTitle + ".txt/.csv doesn't exist");
		}
	}
	public String getTitle() {
		return lessonTitle;
	}
}
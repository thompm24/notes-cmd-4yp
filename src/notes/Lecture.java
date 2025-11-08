package notes;
import java.util.Scanner;

import java.util.List;

public class Lecture {
	String title;
	String data;
	List<Chapter> lessonPlan;
	public Lecture(String title, String data, List<Chapter> lessonPlan) {
		this.title = title;
		this.data = data;
		this.lessonPlan = lessonPlan;
	}
	
	public void run() throws Exception {
		System.out.println(title);
		System.out.println();
		
		Scanner scanner = new Scanner(System.in);
		
		int i = 0;
		for(Chapter lesson : lessonPlan) {
			System.out.println(Integer.toString(i) + " " + lesson.getTitle());
		}
		
		
		String chosenChapterString;
		int chosenChapterNumber;
		while (true){
			System.out.println("\nWhich chapter would you like to read?: ");
			chosenChapterString = scanner.nextLine().strip();
		
			try {
				chosenChapterNumber = Integer.parseInt(chosenChapterString);
			} catch (NumberFormatException e) {
				System.out.println("Chosen chapter must be numeric.");
				continue;
			}
			Chapter chosenChapter = lessonPlan.get(chosenChapterNumber);
			chosenChapter.run(); // Runs until complete.
			
		}
		
		
	}
}

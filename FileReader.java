//Wynter Cohen CSCI232

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileReader {
	public static void addFileToTree(File file, BST bst) throws FileNotFoundException { //in case something goes wrong with the file this method will throw a file not found
		Scanner fileScanner = new Scanner(file);
		while(fileScanner.hasNextLine()) {
			String line = fileScanner.nextLine();
			//System.out.println(line);
			int value = Integer.parseInt(line.substring(0, line.indexOf(',')));
			String name = line.substring(line.indexOf(',')+1);
			bst.insert(value, name);
		}
		fileScanner.close();
	}
	public static void overWriteFileWithNewTree(File file, BST bst) throws IOException{
		BufferedWriter writer = new BufferedWriter(new FileWriter(file));
		String string = bst.getStringOfTree();
		//System.out.println("this is the new tree:\n"+string);
		writer.write(string);
		writer.close();
		
	}
}

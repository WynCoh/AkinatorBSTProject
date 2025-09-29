//Wynter Cohen CSCI232

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class BSTDemo {

	public static void main(String[] args) throws IOException {
		System.out.println("I am Akinator, I know all");
		BST bst = new BST();
		File file = new File("src/tree.txt");
		FileReader.addFileToTree(file, bst);
		//System.out.println(bst.getStringOfTree());
		Boolean running = true;
		Scanner userInput = new Scanner(System.in);
		//bst.inOrder(bst.getRoot());
		//System.out.println();
		//bst.breadthFirst();		
		while(running) {
			Node currentNode = bst.getRoot();
			System.out.println("Do you have a character to identify? (Y/N)");
			String response = userInput.next();
			//lets see if they want to play the game
			if (response.equalsIgnoreCase("n")) { //i guess they don't
				System.out.println("Very well, goodbye");
				running = false;
			} 
			//this is if they do want to play the game
			else  if (response.equalsIgnoreCase("y")){
				//start with our while variable
				Boolean guessingCharacter = true;
				String userSays;
				
				//this will be the loop for narrowing down our options
				while (guessingCharacter) { //begin narrowing down the characters
					if (currentNode.getYes() == null && currentNode.getNo() == null) {
						System.out.println("Hmmm... I think I know.");
					}
					//this is the prompt for searching the binary tree
					System.out.print("Is this character ");
					System.out.print(currentNode.getName()+" ");
					System.out.println("(Y/N)");
					
					//this is the user response to the prompt
					userSays = userInput.next();
					userInput.nextLine();
					
					//if the user says yes to the prompt:
					if (userSays.equalsIgnoreCase("y")) {
						//check if this node has a yesChild
						if (currentNode.getYes() == null) { //if no, we have found the character
							System.out.println("Good! All done");
							guessingCharacter = false;
							
						} else { //if yes, continue to yes child
							currentNode = currentNode.getYes();
						}						
					}
					
					//if the user says no to the prompt
					else if (userSays.equalsIgnoreCase("n")) { 
						//check if this node has a noChild
						if (currentNode.getNo() == null) { //if no, get new child to add to tree
							
							//System.out.println("This is where I would collect data for the new character, not yet implemented");
							
							System.out.println("I was wrong...");
							String path = bst.getPath(currentNode);
							System.out.println("I dont know any characters that are "+path);
							
							
							
							System.out.println("What is the new character?");
							String newCharacterName = userInput.nextLine();
							System.out.println("What characteristic does "+newCharacterName+" that "+currentNode.getName()+" does not?");
							String newCharChar = userInput.nextLine();
							//System.out.println("collected "+ newCharChar);
							//Node newNode = new Node()
							//System.out.println("passed "+currentNode.getName()+" and "+newCharacterName+" and "+newCharChar+" to the add method");
							bst.add(currentNode, newCharacterName, newCharChar);
							guessingCharacter = false;
							
							
						} else { //if yes, continue to no child
							currentNode = currentNode.getNo();
							
						}
						
						
					} 
					
					//if the user gives a response other than y/n
					else {
						System.out.println("Invalid response, we'll start back at the beginning");
						guessingCharacter = false;
					
					}
				}
			}
			else {
				System.out.println("Invalid response, try again");
			}
		}
			
			
			
		FileReader.overWriteFileWithNewTree(file, bst);
		
		//bst.inOrder(bst.getRoot());
		userInput.close();
		
		
		
		
		
		
		
		/*
		bst.insert(44);
		bst.insert(17);
		bst.insert(88);
		bst.insert(8);
		bst.insert(32);
		bst.insert(65);
		bst.insert(97);
		bst.insert(27);
		bst.insert(54);
		bst.insert(82);
		bst.insert(93);
		bst.insert(21);
		bst.insert(29);
		bst.insert(76);
		bst.insert(28);
		bst.insert(68);
		bst.insert(80);
		
		System.out.println("In order traversal");
		System.out.println("----------------------------------------");
		bst.inOrder(bst.getRoot());
		
		System.out.println();
		
		System.out.println("Breadth-first traversal");
		System.out.println("----------------------------------------");
		bst.breadthFirst();
		
		System.out.println();		
	
		int min = bst.getMin();
		System.out.println("The minimum value is: " + min);
		
		int max = bst.getMax();
		System.out.println("The maximum value is: " + max);
		
		System.out.println();
		
		System.out.println(bst.find(44).getValue());
		System.out.println(bst.find(93).getValue());
		System.out.println(bst.find(21).getValue());
		System.out.println(bst.find(1));
		*/
		
				
		
		

	}

}

//Wynter Cohen CSCI232
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class BST {

	private Node root;
	private static int counter = 1;
	private String stringOfTree;
	
	public BST() {
		this.root = null;
	}
	public String getStringOfTree() {
		stringOfTree = "";
		this.breadthFirstStringOfTree();
		return stringOfTree;
	}
	
	public void insert(int newValue, String newName) {
		
		if(root == null) {
			root = new Node(newValue, newName);
		}
		else {
			
			Node currentNode = root;
			boolean placed = false;
			
			while(!placed) {
				
				if(currentNode.getValue() == newValue) {
					//cant do this
					placed = true;
					System.out.println("error: attempted to insert duplicate tag number, use add method instead");
				}
				else if(newValue < currentNode.getValue()) {
					//move left
					if(currentNode.getYes() == null) {
						// cant move left, so we found insertion spot
						//insert Node
						currentNode.setYes(new Node(newValue, newName));
						currentNode.getYes().setParent(currentNode);
						placed = true;
					}
					else {
						// otherwise move left
						currentNode = currentNode.getYes();
					}
				}
				else {
					//move right
					if(currentNode.getNo() == null) {
						//cant move right, insert new node
						currentNode.setNo(new Node(newValue, newName));
						currentNode.getNo().setParent(currentNode);
						placed = true;
					}
					else {
						//move right
						currentNode = currentNode.getNo();
					}
				}	
			}		
		}	
	}
	public void add(Node oldChild, String newChildName, String newCharacteristicName) {
		//System.out.println("this is the original tree:");
		//this.inOrder(this.root);
		
		//get the parent node of where we are adding
		Node parentNode = oldChild.getParent();
		int oldParentTag = parentNode.getValue();
		//System.out.println("The parent node is "+parentNode.getName());
		
		//save the original tag number, run method to alter all larger tag numbers
		this.alterHigherValues(parentNode, 2); //alter all higher tags than old parent tag by a factor of +2
		
		//parent node needs new tag of originalTag + 2
		int newParentTag = oldParentTag + 2;
		
		
		//new node char replaces oldChild (name: newCharacteristic, tag: parentTag -2 )
		Node newCharacteristic = new Node(oldParentTag, newCharacteristicName);
		newCharacteristic.setParent(parentNode);
		//System.out.println("the new characteristic is: "+newCharacteristic.getName());
		//System.out.println("with a parent of: "+newCharacteristic.getParent().getName());
		
		
		if (parentNode.getYes() == oldChild) { //if the starting point was a yesChild to the parent
			//System.out.println("the old child: "+oldChild.getName()+" is the yesChild of the parent so the new yes child is "+newCharacteristic.getName());
			parentNode.setYes(newCharacteristic); //set the new Char as the yesChild
		} else { //if the starting point was a noChild
			//System.out.println("the old child "+ oldChild.getName()+" is the noChild of the parent so the new no child is "+newCharacteristic.getName());
			parentNode.setNo(newCharacteristic); //set the new Char as the noChild
		}
		
		//oldChild is now char noChild (name: oldChild, tag: char +1 )
		newCharacteristic.setNo(oldChild);
		//System.out.println("the new noChild of "+newCharacteristic.getName()+" is "+oldChild.getName());
		oldChild.setValue(newCharacteristic.getValue() + 1);
		oldChild.setParent(newCharacteristic);
		
		//newChild is now char yesChild (name: newChildName, tag: char -1)
		Node newChild = new Node(newCharacteristic.getValue() - 1, newChildName);
		//System.out.println("the new yesChild of "+newCharacteristic.getName()+" is "+newChild.getName());
		newChild.setParent(newCharacteristic);
		newCharacteristic.setYes(newChild);
		
		//System.out.println("This is the new tree:");
		//this.breadthFirst();
		//this.inOrder(this.root);
		
		
	}
	
	public Node getRoot() {
		return this.root;
	}
	
	
	//These are the four methods you need to write for lab 4. You are welcome to make additional changes to the BST class.
	
	public void inOrder(Node n) {
		if (n.getYes() != null) {
			inOrder(n.getYes());
		}
		
		printNode(n);
		
		if (n.getNo() != null) {
			inOrder(n.getNo());
		}
		
		
		
	}
	/*
	private void fillStringOfTree(Node n) {
		if (n.getYes() != null) {
			fillStringOfTree(n.getYes());
		}
		
		stringOfTree += n.getValue() + ","+n.getName()+"\n";
		
		if (n.getNo() != null) {
			fillStringOfTree(n.getNo());
		}
	}
	*/
	public void breadthFirstStringOfTree() {
		Queue<Node> queue = new LinkedList<>();
		if(root != null) {
			queue.add(root);
			while(!queue.isEmpty()) {
				Node node = queue.remove();
				stringOfTree+= node.getValue()+","+node.getName() +"\n";
				if (node.getYes() != null) {
					queue.add(node.getYes());
				}
				if (node.getNo() != null) {
					queue.add(node.getNo());
				}
				
			}
		}
		
	}


	public void breadthFirst() {
		Queue<Node> queue = new LinkedList<>();
		if(root != null) {
			queue.add(root);
			while(!queue.isEmpty()) {
				Node node = queue.remove();
				printNode(node);
				if (node.getYes() != null) {
					queue.add(node.getYes());
				}
				if (node.getNo() != null) {
					queue.add(node.getNo());
				}
				
			}
		}
		
	}

	
	public int getMin() {
		Node currentNode = root;
		while (currentNode.getYes() != null) {
			currentNode = currentNode.getYes();
		}
		
		return currentNode.getValue();
	}

	
	public int getMax() {
		Node currentNode = root;
		while (currentNode.getNo() != null) {
			currentNode = currentNode.getNo();
		}
		
		return currentNode.getValue();
	}
	
	public Node find(int value) {
		//boolean found = false;
		Node currentNode = root;
		
		while(true) {
			if (currentNode.getValue() == value) {
				return currentNode;
			} else if (currentNode.getValue() < value) {
				if (currentNode.getNo() == null) {
					return null;
				} else {
					currentNode = currentNode.getNo();
				}
			} else if (currentNode.getValue() > value){
				if (currentNode.getYes() == null) {
					return null;
				} else {
					currentNode = currentNode.getYes();
				}
				
			}
		}
	}
	
	public static void printNode(Node theNode) {
		System.out.println(counter+". "+theNode.getValue()+", "+theNode.getName());	
		counter++;
	}
	
	public void alterHigherValues(Node startingNode, int factor) {
		
		//find every node with a value higher than the given node and alter the value by the given factor
		Node currentNode = this.root;
		int value = startingNode.getValue();
		alterHigherValuesHelper(currentNode, value, factor);
		
		
		
		
	}
	private static void alterHigherValuesHelper(Node currentNode, int value, int factor) {
		if (currentNode.getValue() == value) {
			currentNode.setValue(currentNode.getValue()+factor);
			if (currentNode.getNo() != null) {
				alterHigherValuesHelper(currentNode.getNo(), value, factor);
			}
		} else if (currentNode.getValue() < value) {
			if (currentNode.getNo() != null) {
				alterHigherValuesHelper(currentNode.getNo(), value, factor);
			}	
		} else if (currentNode.getValue() > value) {
			currentNode.setValue(currentNode.getValue()+factor);
			if (currentNode.getYes() != null) {
				alterHigherValuesHelper(currentNode.getYes(), value, factor);

			}
			if (currentNode.getNo() != null) {
				alterHigherValuesHelper(currentNode.getNo(), value, factor);
			}
		}
	}
	public String getPath(Node node) {
		Stack<String> traits = new Stack<>();
		String path = "";
		traits.push("and not "+node.getName()+".");
		while(node.getParent() != null) {
			if (node.getParent().getNo() == node) {
				traits.push("not "+node.getParent().getName()+", ");
			} else {
				traits.push(node.getParent().getName()+", ");
			}
			node = node.getParent();
		}
		
		while (!traits.isEmpty()) {
			path += traits.pop();
		}
		return path;
	}
	

	
}

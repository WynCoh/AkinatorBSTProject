//Wynter Cohen CSCI232

public class Node {
	
	private int value;
	private String name;
	private Node noChild;
	private Node yesChild;
	private Node parent;
	
	public Node(int newValue, String name) {
		this.value = newValue;
		this.name = name;
	}
	
	
	public int getValue() {
		return this.value;
	}
	public String getName() {
		return this.name;
	}
	
	public Node getNo() {
		return this.noChild;
	}
	
	public Node getParent() {
		return this.parent;
	}
	
	public void setParent(Node newParent) {
		this.parent = newParent;
	}
	
	public void setName(String newName) {
		this.name = newName;
	}
	
	public void setNo(Node newNode) {
		this.noChild = newNode;
	}
	
	public void setYes(Node newNode) {
		this.yesChild = newNode;
	}
	
	public void setValue(int newValue) {
		this.value = newValue;
	}


	public Node getYes() {
		return this.yesChild;
	}


	
}

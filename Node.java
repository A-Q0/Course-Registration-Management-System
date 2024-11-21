public class Node {
    String Name;
    String Id;
    String Status;
    Node next;

    public Node(String data){ //Array to divide data and store it within variables
        String[] divided = data.split(",");
        Name = divided[0].strip();
        Id = divided[1].strip();
        Status = divided[2].strip();
    }

    @Override
    public String toString() {
        return "Name: " + this.Name + ", ID: " + this.Id + ", Status: " + this.Status;

    }
}

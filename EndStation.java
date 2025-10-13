public class EndStation extends Station {
    public EndStation(String color, String name) {
        super(color, name);
    }
    public void makeEnd() {
        if (next == null && prev != null) {
            next = prev;
        } 
        else if (prev == null && next != null) {
            prev = next;
        }
    }
    @Override
    public String toString() {
        String prevName;
        if (prev == null) {
            prevName = "none";
        } else {
            prevName = prev.name;
        }
        String nextName;
        if (next == null) {
            nextName = "none";
        } else {
            nextName = next.name;
        }
        return "ENDSTATION " + name + ": " + color + " line, in service: " + inService + ", previous station: " + prevName + ", next station: " + nextName;
    }
}

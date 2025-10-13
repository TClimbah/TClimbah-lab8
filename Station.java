import java.util.HashSet;
import java.util.Set;


public class Station {
    protected String color;
    protected String name;
    protected boolean inService;
    protected Station prev;
    protected Station next;

    public Station(String color, String name) {
        this.color = color;
        this.name = name;
        this.inService = true;
        this.prev = null;
        this.next = null;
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
        return "STATION " + name + ": " + color + " line, in service: " + inService + ", previous station: " + prevName + ", next station: " + nextName;
    }
    public void addNext(Station s) {
        this.next = s;
        if (s != null) {
            s.prev = this;
        }
    }

    public void addPrev(Station s) {
        this.prev = s;
        if (s != null) {
            s.next = this;
        }
    }

    public boolean isAvailable() {
        return inService;
    }
    public void switchAvailable() {
        inService = !inService;
    }
    public void connect(Station s) {
        this.addNext(s);
    }
    public boolean equals(Station s) {
        if (s == this) {
            return true;
        }
        // Check if s is an instance of Station
        if (!(s instanceof Station)) {
            return false;
        }
        Station s2 = (Station) s;
        return this.color.equals(s2.color) && this.name.equals(s2.name);
    }

    public int tripLength(Station dStation) {
        // Use a set to keep track of visited stations, to avoid inf loops
        Set<Station> visited = new HashSet<>();
        // Call the second method with recursion
        return tripLength2(dStation, visited);
    }

    public int tripLength2(Station dStation, Set<Station> visited) {
        // Base case: if this station is the destination station, return 0
        if (this.equals(dStation)) {
            return 0;
        }
        // Mark this station as visited
        visited.add(this);
        // Recursive case: check the previous and next stations
        if (this.next != null && !visited.contains(this.next)) {
            int d = this.next.tripLength2(dStation, visited);
            if (d >= 0) {
                // If the destination station is found in the next station's path, return the distance + 1
                return d + 1;
            }
        }
        return -1;
    }
}

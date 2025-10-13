import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class TransferStation extends Station {
    
    public ArrayList<Station> otherStations;
    public TransferStation(String color, String name) {
        super(color, name);
        otherStations = new ArrayList<Station>();
    }

    public void appendTransfers(StringBuilder sb) {
        for (Station s : otherStations) {
            sb.append("\t").append(s).append("\n");
            if (s instanceof TransferStation) sb.append("\tTransfers:\n\n");
        }
    }

    public void tostring() {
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
        StringBuilder sb = new StringBuilder();
        sb.append("TRANSFERSTATION ").append(name).append(": ").append(color).append(" line, in service: ").append(inService).append(", previous station: ").append(prevName).append(", next station: ").append(nextName).append("\n\tTransfers: \n");

    appendTransfers(sb);
    System.out.print(sb.toString());
    }

    public void addTransferStationPrev(Station s) {
        s.addNext(this);
        otherStations.add(s);
    }
    public void addTransferStationNext(Station s) {
        this.addNext(s);
        otherStations.add(s);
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
        if (next != null && !visited.contains(next)) {
            int d = next.tripLength2(dStation, visited);
            if (d >= 0) {
                // If the destination station is found in the next station's path, return the distance + 1
                return d + 1;
            }
        // tries all other stations connected to the transfer station
        for (Station s : otherStations) {
                if (!visited.contains(s)) {
                    d = s.tripLength(dStation);
                    if (d >= 0) return 1 + d;
                }
            }
        }
        return -1;
    }
}

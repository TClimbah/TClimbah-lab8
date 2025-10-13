import java.util.ArrayList;

public class TransferStation extends Station {
    
    public ArrayList<Station> otherStations;
    public TransferStation(String color, String name) {
        super(color, name);
        otherStations = new ArrayList<Station>();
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
        return 0;
    }
}

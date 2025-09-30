package IndividualProject;

public class ThuCung {

    private static int counter = 1;
    private int id;
    private String name;
    private String species;
    private int ownerId; 

    public ThuCung(String name, String species, int ownerId) {
        this.id = counter++;
        this.name = name;
        this.species = species;
        this.ownerId = ownerId;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSpecies() {
        return species;
    }

    public int getOwnerId() {
        return ownerId;
    }

    @Override
    public String toString() {
        return String.format("PetID:%d | %s (%s) | OwnerID:%d", id, name, species, ownerId);
    }
}

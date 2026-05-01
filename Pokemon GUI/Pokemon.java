// Author: Eva Peck
// Date: 3/26/2026

public class Pokemon {
    private String name;
    private String type1;
    private String description;
    private String image;

    public Pokemon(String name, String type1, String description, String image) {
        this.name = name;
        this.type1 = type1;
        this.description = description;
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public String getType1() {
        return type1;
    }

    public String getDescription() {
        return description;
    }   

    public String getImage() {
        return image;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType1(String type1) {
        this.type1 = type1;
    }   

    public void setDescription(String description) {
        this.description = description;
    }   

    public void setImage(String image) {
        this.image = image;
    }

    public String toString() {
        return "Name: " + name + "\nType: " + type1 + "\nDescription: " + description;
    }
}
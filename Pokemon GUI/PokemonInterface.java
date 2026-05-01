import helper_classes.*;
import java.awt.Color;
import java.awt.Image;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;
import java.util.*;
import javax.imageio.ImageIO;
import javax.swing.*;

// Author: Eva Peck
// Date: 3/26/2026

public class PokemonInterface {

    private static JLabel nameLabel = new JLabel("Name: ");
    private static JLabel typeLabel = new JLabel("Type: ");
    private static JLabel descLabel = new JLabel("Description: ");
    private static JLabel imageFileLabel = new JLabel("Image: ");

    private static Pokemon[] pokemonArray = new Pokemon[152];
    private static int index = 0;
    private static String filename = "C:\\Users\\evalp\\Java\\Pokemon GUI\\pokemon_data.csv";

public void loadFile() throws IOException {
        Scanner scan = new Scanner(new File(filename));
        
        index = 0;
        
        if (scan.hasNextLine())
            scan.nextLine();
        
        while (scan.hasNextLine() && index < pokemonArray.length)
        {
            String line = scan.nextLine();
            String[] data = line.split(",");
            
            // assign each category
            String name = data[1];
            String type1 = data[2];
            String image = data[8];
            String desc = data[9];
            
            pokemonArray[index] = new Pokemon(name, type1, desc, image);
            index++;
        }
        index = 0;
        scan.close();
}

public static void showPokemon() {
    Pokemon currentPokemon = pokemonArray[index];
    if (currentPokemon == null) {
        System.out.println("No Pokemon data available.");
        return;
    }
    String name = currentPokemon.getName();
    nameLabel.setText(name);
    String type = currentPokemon.getType1();
    typeLabel.setText(type + " type");
    String description = currentPokemon.getDescription();
    // consulted chatgpt for html formatting to make the description text wrap within the label
    descLabel.setText("<html><body style='width: 150px'>" + description + "</body></html>");
    String imageFile = currentPokemon.getImage();
    try { // consulted chatgpt for code to read and scale the image to fit within the label
    Image image = ImageIO.read(new java.net.URL(imageFile));
    Image scaled = image.getScaledInstance(332, 243, Image.SCALE_SMOOTH);
    imageFileLabel.setIcon(new ImageIcon(scaled));
    } catch (Exception e) {
        System.out.println("Image not found: " + imageFile);
    }
}

  public static void main(String[] args) {
    // Load the pokemon data from the file
    PokemonInterface app = new PokemonInterface();
    try {
        app.loadFile();
    } catch (IOException e) {
        e.printStackTrace();
    }

    // Frame and panel setup
     JFrame frame = new JFrame("Pokedex");
     frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
     frame.setSize(938, 507);
     JPanel panel = new JPanel();
     panel.setLayout(null);
     panel.setBackground(Color.decode("#1e1e1e"));

    // Name Label Attributes
     nameLabel.setBounds(442, 102, 174, 81);
     nameLabel.setFont(CustomFontLoader.loadFont("./resources/fonts/Lato.ttf", 14));
     nameLabel.setForeground(Color.decode("#D9D9D9"));
     panel.add(nameLabel);

     // Type Label Attributes
     typeLabel.setBounds(440, 160, 175, 69);
     typeLabel.setFont(CustomFontLoader.loadFont("./resources/fonts/Lato.ttf", 14));
     typeLabel.setForeground(Color.decode("#D9D9D9"));
     panel.add(typeLabel);

    // Description Label Attributes
     descLabel.setBounds(443, 240, 190, 75);
     descLabel.setFont(CustomFontLoader.loadFont("./resources/fonts/Lato.ttf", 14));
     descLabel.setForeground(Color.decode("#D9D9D9"));
     panel.add(descLabel);
    
    // Image File Label Attributes
     imageFileLabel.setBounds(60, 104, 332, 243);
     imageFileLabel.setFont(CustomFontLoader.loadFont("./resources/fonts/Lato.ttf", 14));
     imageFileLabel.setForeground(Color.decode("#D9D9D9"));
     panel.add(imageFileLabel);

    // Next pokemon button
     JButton nextButton = new JButton("Next");
     nextButton.setBounds(720, 199, 112, 47);
     nextButton.setBackground(Color.decode("#2e2e2e"));
     nextButton.setForeground(Color.decode("#D9D9D9"));
     nextButton.setFont(CustomFontLoader.loadFont("./resources/fonts/Lato.ttf", 14));
     nextButton.setBorder(new RoundedBorder(4, Color.decode("#979797"), 1));
     nextButton.setFocusPainted(false);
     OnClickEventHelper.setOnClickColor(nextButton, Color.decode("#232323"), Color.decode("#2e2e2e"));
     panel.add(nextButton);
     // On click event for next button
     nextButton.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent e) {
            // Code to display the next Pokemon's information
                index++;
                if (index >= pokemonArray.length) {
                    index = 0;
                }
                showPokemon();
         }
     });

     frame.add(panel);
     frame.setVisible(true);
         
     // Show first pokemon on opening
     showPokemon();

  }
}
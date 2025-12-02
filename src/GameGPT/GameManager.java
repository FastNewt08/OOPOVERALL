package GameGPT;
import java.util.ArrayList;
import java.util.Scanner;
class GameCharacter{
    private String name;
    private int level;
    private double health;

    public GameCharacter(String name, int level, double health) {
        this.name = name;
        this.level = level;
        this.health = health;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getLevel() {
        return level;
    }
    public void setLevel(int level) {
        this.level = level;
    }
    public double getHealth() {
        return health;
    }
    public void setHealth(double health) {
        this.health = health;
    }
    public String attack(){
        return "Attack: ";
    }
    public String getStats(){
        return "Level: " + level + ", Health: " + health;
    }
    public String toString(){
        return "Character Name: " + getName() +
                "\nLevel: " + getLevel() +
                "\nHealth: " + getHealth()+
                "\nAttack: " + attack()+
                "\nStats: " + getStats();
    }
}
class Warrior extends GameCharacter{
    private String weaponType;

    public Warrior(String name, int level, double health, String weaponType) {
        super(name, level, health);
        this.weaponType = weaponType;
    }
    public String getWeaponType() {
        return weaponType;
    }
    @Override
    public String attack(){
       return super.attack() + "Warrior swings a sword!";
    }
    @Override
    public String getStats(){
        return super.getStats() + ", Weapon: " + getWeaponType();
    }

}
class Mana extends GameCharacter{
    private double mana;

    public Mana(String name, int level, double health, double mana) {
        super(name, level, health);
        this.mana = mana;
    }
    public double getMana() {
        return mana;
    }
    @Override
    public String attack(){
        return super.attack() + "Mage casts a powerful spell!";
    }
    @Override
    public String getStats(){
        return super.getStats();
    }
}
class PlayerProfile{
    private String username;
    private ArrayList<GameCharacter> characters;

    public PlayerProfile(String username) {
        this.username = username;
        this.characters = new ArrayList<>();
    }
    public String getUsername() {
        return username;
    }
    public void addCharacter(GameCharacter character){
        characters.add(character);
    }
    public int getCharacterCount(){
        return characters.size();
    }
    public GameCharacter getStrongestCharacter(){
       if (characters.isEmpty()){
           return null;
       }
       GameCharacter strongest = characters.get(0);

       for (GameCharacter character : characters){
           if (character.getLevel() > strongest.getLevel()){
               strongest = character;
           }
       }
       return strongest;
    }
    public String listCharacters(){
        return characters.toString();
    }
    @Override
    public String toString(){
        return "Username: "+ getUsername()
                + "\nCharacters: " + listCharacters()
                + "\nStrongest Character: " + getStrongestCharacter();
    }
    static class Stats{
        private static int totalPlayers = 0;
        private static int totalCharacters = 0;

        public static void incrementPlayers(){
            totalPlayers++;
        }
        public static void incrementCharacters(){
            totalCharacters++;
        }
        public static String getStatsSummary() {
            return "Total Players: " + totalPlayers +
                    "\nTotal Characters: " + totalCharacters;
        }
    }
}
public class GameManager {
    public static ArrayList<PlayerProfile> players = new ArrayList<>();
    public static Scanner sc = new Scanner(System.in);

    public static void addPlayer(){
        System.out.println("Enter Player name: ");
        String userName = sc.nextLine();

        PlayerProfile player = new PlayerProfile(userName);
        players.add(player);
        PlayerProfile.Stats.incrementPlayers();
        System.out.println("Player Added.");
    }
    public static void addCharacterToPlayer(){
        if (players.isEmpty()) {
            System.out.println("No players yet. Add one first!");
            return;
        }

        System.out.print("Enter Player Name: ");
        String playerName = sc.nextLine();

        PlayerProfile found = null;
        for (PlayerProfile player : players) {
            if (player.getUsername().equalsIgnoreCase(playerName)) {
                found = player;
                break;
            }
        }

        if (found == null) {
            System.out.println("Player not found!");
            return;
        }
        System.out.println("Enter Character Name: ");
        String name = sc.nextLine();
        System.out.println("Enter Character Level: ");
        int level = sc.nextInt(); sc.nextLine();
        System.out.println("Enter Character Health: ");
        double health = sc.nextDouble(); sc.nextLine();

        GameCharacter character = new GameCharacter(name, level, health);
        found.addCharacter(character);
        PlayerProfile.Stats.incrementCharacters();
        System.out.println("Character '" + name + "' added to " + found.getUsername());
    }
    public static void viewPlayers(){
        if (players.isEmpty()){
            System.out.println("Empty List");
            return;
        }
        for (PlayerProfile playerProfile : players){
            System.out.println(playerProfile.toString());
        }
    }
    public static GameCharacter findStrongestCharacter(){
        GameCharacter strongest = null;

        for (PlayerProfile player : players){
            GameCharacter current = player.getStrongestCharacter();
            if (current != null){
                if (strongest == null || current.getLevel() > strongest.getLevel()){
                    strongest = current;
                }
            }
        }
        return strongest;
    }
    public static void showOverallStats(){
        if (players.isEmpty()){
            System.out.println("Empty list.");
            return;
        }
        System.out.println(PlayerProfile.Stats.getStatsSummary());
    }
    public static void displayMenu(){
        System.out.println("=== GAME MANAGER ===");
        System.out.println("1. Add Player");
        System.out.println("2. Add Character to Player");
        System.out.println(" 3. View All Players");
        System.out.println("4. View Strongest Character");
        System.out.println("5. View Game Stats");
        System.out.println("6. Exit");
        System.out.println("Enter Choice: ");
    }

    public static void main(String[] args) {
        int choice;

        do{
            displayMenu();
            choice = sc.nextInt(); sc.nextLine();
            switch (choice){
                case 1:
                    addPlayer();
                    break;
                case 2:
                    addCharacterToPlayer();
                    break;
                case 3:
                    viewPlayers();
                    break;
                case 4:
                    GameCharacter strong = findStrongestCharacter();
                    if (strong != null)
                        System.out.println("Strongest Character: " + strong.getName() +
                                " (Level: " + strong.getLevel() + ")");
                    else
                        System.out.println("No characters yet!");
                    break;
                case 5:
                    showOverallStats();
                    break;

            }
        }while (choice != 6);
        System.out.println("Exiting...");
    }
}

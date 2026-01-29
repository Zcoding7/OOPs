class Player{
    static string tournament="T20 Cricket World Cup 2026";
    static String format="T20";
    String name;
    String country;
    String group;
    Sting role; // Batsman, Bowler
    void display(){
        System.out.println("Tournament: " + tournament);
        System.out.println("Format: " + format);
        System.out.println("Player Name: " + name);
        System.out.println("Player Country: " + country);
        System.out.println("Player Group: " + group);
        System.out.println("Player Role: " + role);
    }
}

public class Cricket {
    public static void main(String[] args) {
        Player p1 = new Player();
        p1.name = "Virat Kohli";
        p1.country = "India";
        p1.group = "A";
        p1.role = "Batsman";
        p1.display();

        Player p2 = new Player();
        p2.name = "Mitchell Starc";
        p2.country = "Australia";
        p2.group = "B";
        p2.role = "Bowler";
        p2.display();
    }
}
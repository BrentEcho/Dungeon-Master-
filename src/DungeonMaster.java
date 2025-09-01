//Brent Echols 9/15/2024
//Learn about inheritance and polymorphism
//no inputs the outputs is the taunt of the characters and their damage as well as the level
public class DungeonMaster{
    public static class Main{
        public static void main(String[] args){
            Mage mageTen = new Mage(10,5); //creates the objects with the distinction of level and class
            Mage mageFive = new Mage(5,5);
            Mage mageSix = new Mage(6,5);
            Warrior warriorTen = new Warrior(10,5);
            Warrior warriorFive = new Warrior(5,5);

            Character[] characters = {mageTen,mageFive,mageSix,warriorTen,warriorFive};

            for (Character character : characters){
                System.out.println(character.toString());
                System.out.println(character.taunt());
                System.out.println("Damage: " + character.getDamage());
                System.out.println("Do I get to level up? True/False");
                character.increaseLevel();
                System.out.println(" ");
            }
        }
    }
}
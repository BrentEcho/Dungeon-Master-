//Parent class of the characters defines level and damage
import java.util.Scanner;
public abstract class Character implements CharacterActions{

        private int level;
        private double damage;
        Scanner input = new Scanner(System.in);
        private boolean levelUp = false;
        public Character(int level, int damage) {
            this.level = level;
            this.damage = damage;
        }
        //Getters and Setters
        public int getLevel() { //gets the level
            return level;
        }
        public void setLevel(int level) { //sets the level
            this.level = level;
        }
        public double getDamage() {//gets the damage
            return damage;
        }
        public void setDamage(int damage) {//sets the damage
            this.damage = damage;
        }

        public abstract double calculateDamage();

        public void increaseLevel() {//increases the level by 1 since in games characters do not skip levels

            levelUp = input.nextBoolean();
            if(levelUp) {
                System.out.println("You have level up!");
                this.level++;
                System.out.println("You are now level " + this.level);
            }else{
                System.out.println("Need more exp");
            }

        }

        @Override
        public String toString() {
            return "Level: " + level + ", Damage: " + damage;
        }
}

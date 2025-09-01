import java.util.Scanner;

//child class #2 it takes in level and damage then calculates the damage it will deal by multiplying the damage by the level then by 0.75
public class Warrior extends Character{
    public Warrior(int level, int damage) {
        super(level, damage);
    }

    @Override
    public double calculateDamage() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter damage multiplier:");
        double damageMultiplier = input.nextDouble();
        return ((getLevel() * getDamage())*damageMultiplier);
    }

    @Override
    public String hit() {
        return "Warrior bashes his shield for "+calculateDamage();
    }

    @Override
    public String taunt() {
        return "YOU WILL NOT BE ABLE TO TAKE ME DOWN! ";
    }

    @Override
    public String toString() {
        return taunt()+hit();
    }
}

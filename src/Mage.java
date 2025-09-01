//child class #1 it takes in level and damage then calculates the damage it will deal by multiplying the damage by the level then by 1.5
import java.util.Scanner;
public class Mage extends Character{

    public Mage(int level, int damage) {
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
    public String hit() {//overrides the interface
        return "Mage hits for " + calculateDamage();
    }

    @Override
    public String taunt() {//overrides the interface
        return "You will not survive this FIREBALL! ";
    }

    @Override
    public String toString() {
        return taunt()+hit();
    }
}

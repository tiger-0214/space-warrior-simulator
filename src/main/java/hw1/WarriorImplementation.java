package hw1;

public class WarriorImplementation  implements Warrior {
    ShieldImplement warriorShield;

    // Methods
    public WarriorImplementation() {
        warriorShield = new ShieldImplement();
    }

    @Override
    public boolean alive() {
        return !warriorShield.isEmpty();
    }

    @Override
    public void addShield(int newShield) {
        warriorShield.AddShield(newShield);
    }

    @Override
    public boolean repel(AttackStrategy anAttackStrategy) {
        int attack = 0;
        while (!anAttackStrategy.isEmpty() && attack < remainingPower()){
            attack += anAttackStrategy.remove();
        }
        return repel(attack) && anAttackStrategy.isEmpty();
    }

    @Override
    public int shields() {
        return warriorShield.get_num_shields();
    }

    @Override
    public int remainingPower() {
        return warriorShield.get_sum_power();
    }

    @Override
    public boolean repel(int anAttack) {
        
        if(anAttack < 0){
            throw new IllegalStateException("Attack power needs to be non-negative!");
        }

        if(!warriorShield.isEmpty()){
            int TopShield = warriorShield.RemoveShield();
            while (!warriorShield.isEmpty() && TopShield <= anAttack){ 
                anAttack -= TopShield;
                TopShield = warriorShield.RemoveShield();
            }

            if (TopShield > anAttack) {
                TopShield -= anAttack;
                warriorShield.AddShield(TopShield);
                return true;
            }
        }
        return false; 
    }

}

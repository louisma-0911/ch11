public class Hero {
    private static int heroCount = 0;

    private String name;
    private int maxHp;
    private int hp;
    private int power;

    public Hero(String name, int maxHp, int power) {
        this.name = name;
        this.maxHp = maxHp;
        this.hp = maxHp;
        this.power = power;
        heroCount++;
    }

    public String getName() { return name; }
    public int getHp() { return hp; }
    public int getPower() { return power; }

    public static int getHeroCount() { return heroCount; }

    public boolean isDefeated() {
        return hp == 0;
    }

    public void takeDamage(int amount) {
        hp -= amount;
        if (hp < 0) hp = 0;
    }

    public void heal(int amount) {
        if (isDefeated()) return;
        hp += amount;
        if (hp > maxHp) hp = maxHp;
    }

    public boolean attack(Hero target) {
        if (target == this || this.isDefeated() || target.isDefeated()) {
            return false;
        }
        target.takeDamage(power);
        return true;
    }

    public String toString() {
        if (isDefeated()) return name + " [DEFEATED]";
        return name + " [HP " + hp + "/" + maxHp + "]";
    }
}
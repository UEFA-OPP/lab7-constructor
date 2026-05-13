
import java.util.Random;

/**
 * Character класс - Encapsulation (Lab 6) болон Constructors (Lab 7).
 */
public class Character {
    // 🔴 Lab 6 Bonus: name талбарыг final болгосон
    private final String name;
    private int hp;
    private int maxHp;
    private int mp;
    private int maxMp;
    private int gold;

    // ==================== 🟢 CORE: CONSTRUCTORS (Lab 7) ====================

    /**
     * Нэрээр үүсгэх constructor. Default утгуудыг chaining ашиглан онооно.
     */
    public Character(String name) {
        this(name, 100, 50);
    }

    /**
     * Нэр болон HP, MP-ээр үүсгэх үндсэн constructor.
     */
    public Character(String name, int hp, int mp) {
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.mp = mp;
        this.maxMp = mp;
        this.gold = 0;
    }

    /**
     * Copy constructor - Өөр баатрын мэдээллийг хуулбарлах.
     */
    public Character(Character other) {
        this.name = other.name;
        this.hp = other.hp;
        this.maxHp = other.maxHp;
        this.mp = other.mp;
        this.maxMp = other.maxMp;
        this.gold = other.gold;
    }

    // ==================== 🟢 CORE: GETTERS (Lab 6) ====================

    public String getName() { return name; }
    public int getHp() { return hp; }
    public int getMaxHp() { return maxHp; }
    public int getMp() { return mp; }
    public int getMaxMp() { return maxMp; }
    public int getGold() { return gold; }

    // ==================== 🟢 CORE: LOGIC (Lab 6) ====================

    /**
     * Баатар хохирол авах. Сөрөг утга орж ирвэл Exception шиднэ.
     */
    public void takeDamage(int amount) {
        if (amount < 0) throw new IllegalArgumentException("Damage cannot be negative");
        this.hp = Math.max(0, this.hp - amount);
    }

    /**
     * Баатар эдгэрэх. maxHp-аас хэтрэхгүй.
     */
    public void heal(int amount) {
        if (amount < 0) throw new IllegalArgumentException("Healing cannot be negative");
        this.hp = Math.min(maxHp, this.hp + amount);
    }

    /**
     * Алт нэмэх үйлдэл. (Lab 7-ийн Builder-т хэрэгтэй)
     */
    public void earnGold(int amount) {
        if (amount < 0) throw new IllegalArgumentException("Gold cannot be negative");
        this.gold += amount;
    }

    // ==================== 🟡 STRETCH METHODS (Lab 6 & 7) ====================

    public boolean spendGold(int amount) {
        if (amount < 0 || this.gold < amount) return false;
        this.gold -= amount;
        return true;
    }

    public boolean isAlive() {
        return this.hp > 0;
    }

    public static Character createWarrior(String name) {
        return new Character(name, 150, 20);
    }

    public static Character createMage(String name) {
        return new Character(name, 80, 120);
    }

    public static Character random(String name) {
        Random rand = new Random();
        int rHp = rand.nextInt(101) + 50; // 50..150
        int rMp = rand.nextInt(81) + 20;  // 20..100
        return new Character(name, rHp, rMp);
    }

    @Override
    public String toString() {
        return String.format("⚔️ %s [HP: %d/%d, MP: %d/%d, Gold: %d]",
                name, hp, maxHp, mp, maxMp, gold);
    }
}

// ==================== 🔴 BONUS: CHARACTER BUILDER (Lab 7) ====================

class CharacterBuilder {
    private String name = "Hero";
    private int hp = 100;
    private int mp = 50;
    private int gold = 0;

    public CharacterBuilder name(String name) {
        this.name = name;
        return this;
    }

    public CharacterBuilder hp(int hp) {
        this.hp = hp;
        return this;
    }

    public CharacterBuilder mp(int mp) {
        this.mp = mp;
        return this;
    }

    public CharacterBuilder gold(int gold) {
        this.gold = gold;
        return this;
    }

    public Character build() {
        Character c = new Character(name, hp, mp);
        if (this.gold > 0) {
            c.earnGold(this.gold); // Одоо Character класс дотор earnGold байгаа тул алдаа засагдсан
        }
        return c;
    }
}
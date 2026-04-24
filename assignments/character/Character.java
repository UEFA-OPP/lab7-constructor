import java.util.Random;

public class Character {

    // ─────── Fields ───────
    private String name;
    private int hp;
    private int maxHp;
    private int mp;
    private int maxMp;
    private int gold;

    // ─────── 🟢 Core ───────

    // Constructor 1
    public Character(String name) {
        this(name, 100, 50);
    }

    // Constructor 2
    public Character(String name, int hp, int mp) {
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.mp = mp;
        this.maxMp = mp;
        this.gold = 0;
    }

    // Copy Constructor
    public Character(Character other) {
        this.name = other.name;
        this.hp = other.hp;
        this.maxHp = other.maxHp;
        this.mp = other.mp;
        this.maxMp = other.maxMp;
        this.gold = other.gold;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getMp() {
        return mp;
    }

    public int getMaxMp() {
        return maxMp;
    }

    public int getGold() {
        return gold;
    }

    // ─────── 🟡 Stretch ───────

    public static Character createWarrior(String name) {
        return new Character(name, 150, 20);
    }

    public static Character createMage(String name) {
        return new Character(name, 80, 120);
    }

    public static Character random(String name) {
        Random rand = new Random();
        int hp = rand.nextInt(101) + 50;   // 50–150
        int mp = rand.nextInt(81) + 20;    // 20–100
        return new Character(name, hp, mp);
    }
}

// ─────── 🔴 Bonus ───────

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
        // gold-ийг setter байхгүй тул шууд field-д оноох боломжгүй
        // тиймээс workaround:
        try {
            java.lang.reflect.Field goldField = Character.class.getDeclaredField("gold");
            goldField.setAccessible(true);
            goldField.setInt(c, gold);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return c;
    }
}
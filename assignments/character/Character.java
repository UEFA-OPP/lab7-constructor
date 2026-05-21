lab7 package assignments.character;

import java.util.Random;

public class Character {

    // private талбарууд
    private final String name;
    private int hp;
    private int maxHp;
    private int mp;
    private int maxMp;
    private int gold;

    // ─────── 🟢 Core (60 оноо) ───────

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

    // Constructor 3: Copy Constructor
    // assignments.character.Character гэж бүтэн бичсэнээр java.lang.Character-тай андуурагдахгүй
    public Character(assignments.character.Character other) {
        this.name = other.name;
        this.hp = other.hp;
        this.maxHp = other.maxHp;
        this.mp = other.mp;
        this.maxMp = other.maxMp;
        this.gold = other.gold;
    }

    // Getters
    public String getName() { return name; }
    public int getHp() { return hp; }
    public int getMaxHp() { return maxHp; }
    public int getMp() { return mp; }
    public int getMaxMp() { return maxMp; }
    public int getGold() { return gold; }

    // ─────── 🟡 Stretch (30 оноо) ───────

    public static Character createWarrior(String name) {
        return new Character(name, 150, 20);
    }

    public static Character createMage(String name) {
        return new Character(name, 80, 120);
    }

    public static Character random(String name) {
        Random rand = new Random();
        // 50-аас 150-ийн хооронд: rand.nextInt(150 - 50 + 1) + 50
        int randomHp = rand.nextInt(101) + 50; 
        // 20-оос 100-ийн хооронд: rand.nextInt(100 - 20 + 1) + 20
        int randomMp = rand.nextInt(81) + 20;
        return new Character(name, randomHp, randomMp);
    }
}

// ─────── 🔴 Bonus (10 оноо) ───────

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
        Character c = new Character(this.name, this.hp, this.mp);
        try {
            java.lang.reflect.Field f = Character.class.getDeclaredField("gold");
            f.setAccessible(true);
            f.set(c, this.gold);
        } catch (Exception e) {
            // reflection ажиллахгүй бол алгасана
        }
        return c;
    }
}
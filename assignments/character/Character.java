
import java.util.Random;

/**
 * Character класс: Lab 7 - Constructors & Static Factory Methods
 */
public class Character {

    // ─────── 🟢 Талбарууд (Private Fields) ───────
    private final String name;
    private int hp;
    private int maxHp;
    private int mp;
    private int maxMp;
    private int gold;

    // ─────── 🏗️ Constructors (Core - 60 оноо) ───────

    /**
     * 1. Default constructor: this(name, 100, 50) chaining ашиглана.
     */
    public Character(String name) {
        this(name, 100, 50);
    }

    /**
     * 2. Custom constructor: Нэр, HP, MP онооно. Gold default-аар 0 байна.
     */
    public Character(String name, int hp, int mp) {
        this(name, hp, mp, 0); // Доорх 4 параметртэй конструкторыг дуудна
    }

    /**
     * Нэмэлт (Internal) конструктор: Builder болон дотоод хэрэгцээнд зориулагдсан.
     * Энэ нь бүх талбарыг, түүний дотор gold-ийг оноох боломжийг олгоно.
     */
    public Character(String name, int hp, int mp, int gold) {
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.mp = mp;
        this.maxMp = mp;
        this.gold = gold;
    }

    /**
     * 3. Copy constructor: Өөр Character-ийн бүх утгыг хуулна.
     */
    public Character(Character other) {
        this.name = other.name;
        this.hp = other.hp;
        this.maxHp = other.maxHp;
        this.mp = other.mp;
        this.maxMp = other.maxMp;
        this.gold = other.gold;
    }

    // ─────── 🟢 Getter Methods ───────
    public String getName() { return name; }
    public int getHp() { return hp; }
    public int getMaxHp() { return maxHp; }
    public int getMp() { return mp; }
    public int getMaxMp() { return maxMp; }
    public int getGold() { return gold; }

    // ─────── 🟡 Static Factory Methods (Stretch - 30 оноо) ───────

    public static Character createWarrior(String name) {
        return new Character(name, 150, 20);
    }

    public static Character createMage(String name) {
        return new Character(name, 80, 120);
    }

    public static Character random(String name) {
        Random rand = new Random();
        // hp: 50..150 (nextInt(101) + 50)
        int rHp = rand.nextInt(101) + 50;
        // mp: 20..100 (nextInt(81) + 20)
        int rMp = rand.nextInt(81) + 20;
        return new Character(name, rHp, rMp);
    }
}

// ─────── 🔴 Bonus: CharacterBuilder (10 оноо) ───────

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
        // Character-ийн 4 параметртэй конструкторыг ашиглан gold-ийг зөв онооно
        return new Character(name, hp, mp, gold);
    }
}
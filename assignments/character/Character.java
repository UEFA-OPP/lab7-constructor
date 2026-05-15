import java.util.Random;

public class Character {
    private String name;
    private int hp;
    private int maxHp;
    private int mp;
    private int maxMp;
    private int gold;

    // ==================== 🟢 CORE ====================

    public Character(String name) {
        this(name, 100, 50);
    }

    public Character(String name, int hp, int mp) {
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.mp = mp;
        this.maxMp = mp;
        this.gold = 0;
    }

    // Builder-т зориулсан нэмэлт private constructor (Gold-ийг тохируулж болдог)
    private Character(String name, int hp, int mp, int gold) {
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.mp = mp;
        this.maxMp = mp;
        this.gold = gold;
    }

    public Character(Character other) {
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

    // ==================== 🟡 STRETCH ====================

    public static Character createWarrior(String name) {
        return new Character(name, 150, 20);
    }

    public static Character createMage(String name) {
        return new Character(name, 80, 120);
    }

    public static Character random(String name) {
        Random rand = new Random();
        int randomHp = rand.nextInt(101) + 50;
        int randomMp = rand.nextInt(81) + 20;
        return new Character(name, randomHp, randomMp);
    }

    // Bonus хэсэгт CharacterBuilder-ийг Character-ийн доторх Static Inner Class
    // эсвэл тусдаа класс байдлаар тодорхойлж болно.
    // Энд private constructor-т хандахын тулд static factory нэмж өгье.
    public static Character createWithGold(String name, int hp, int mp, int gold) {
        return new Character(name, hp, mp, gold);
    }
}

// ==================== 🔴 BONUS ====================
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
        // Энд Character.createWithGold ашиглан gold-ийг дамжуулна
        return Character.createWithGold(name, hp, mp, gold);
    }
}
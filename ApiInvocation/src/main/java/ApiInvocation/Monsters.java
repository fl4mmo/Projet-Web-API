package ApiInvocation;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "monsters")
public class Monsters {
    @Id
    private String id;

    private String owner;          // username depuis Auth
    private ElementType element;

    private int level;             // 1..50
    private int xp;                // XP courante
    private int xpToLevelUp;       // seuil (50 puis *1.1)

    private int hp;
    private int atk;
    private int def;
    private int vit;

    private int skillPoints;
    private List<SkillTemplate> skills = new ArrayList<>(3);

    public Monsters() {}

    // getters/setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }

    public ElementType getElement() { return element; }
    public void setElement(ElementType element) { this.element = element; }

    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }

    public int getXp() { return xp; }
    public void setXp(int xp) { this.xp = xp; }

    public int getXpToLevelUp() { return xpToLevelUp; }
    public void setXpToLevelUp(int xpToLevelUp) { this.xpToLevelUp = xpToLevelUp; }

    public int getHp() { return hp; }
    public void setHp(int hp) { this.hp = hp; }

    public int getAtk() { return atk; }
    public void setAtk(int atk) { this.atk = atk; }

    public int getDef() { return def; }
    public void setDef(int def) { this.def = def; }

    public int getVit() { return vit; }
    public void setVit(int vit) { this.vit = vit; }

    public int getSkillPoints() { return skillPoints; }
    public void setSkillPoints(int skillPoints) { this.skillPoints = skillPoints; }

    public List<SkillTemplate> getSkills() { return skills; }
    public void setSkills(List<SkillTemplate> skills) { this.skills = skills; }

}

package ApiInvocation;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document("invocation_catalog")
public class InvocationCatalogEntry {
    @Id
    private Integer id; // _id dans ton JSON (1..4)

    private ElementType element;
    private int hp;
    private int atk;
    private int def;
    private int vit;

    private List<SkillTemplate> skills;
    private double lootRate;

    // getters/setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public ElementType getElement() { return element; }
    public void setElement(ElementType element) { this.element = element; }
    public int getHp() { return hp; }
    public void setHp(int hp) { this.hp = hp; }
    public int getAtk() { return atk; }
    public void setAtk(int atk) { this.atk = atk; }
    public int getDef() { return def; }
    public void setDef(int def) { this.def = def; }
    public int getVit() { return vit; }
    public void setVit(int vit) { this.vit = vit; }
    public List<SkillTemplate> getSkills() { return skills; }
    public void setSkills(List<SkillTemplate> skills) { this.skills = skills; }
    public double getLootRate() { return lootRate; }
    public void setLootRate(double lootRate) { this.lootRate = lootRate; }
}
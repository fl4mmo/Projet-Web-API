package ApiInvocation;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final CatalogRepository repo;

    public DataLoader(CatalogRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {
        if (repo.count() > 0) return;

        repo.save(buildFire());
        repo.save(buildWind());
        repo.save(buildWater());
    }

    private InvocationCatalogEntry buildFire() {
        InvocationCatalogEntry e = new InvocationCatalogEntry();
        e.setId(1);
        e.setElement(ElementType.FIRE);
        e.setHp(1200);
        e.setAtk(450);
        e.setDef(300);
        e.setVit(85);
        e.setLootRate(0.3);
        e.setSkills(List.of(
                skill(1, 125, ScalingStat.ATK, 25, 0, 5),
                skill(2, 250, ScalingStat.ATK, 27.5, 2, 7),
                skill(3, 425, ScalingStat.ATK, 40, 5, 5)
        ));
        return e;
    }

    private InvocationCatalogEntry buildWind() {
        InvocationCatalogEntry e = new InvocationCatalogEntry();
        e.setId(2);
        e.setElement(ElementType.WIND);
        e.setHp(1500);
        e.setAtk(200);
        e.setDef(450);
        e.setVit(80);
        e.setLootRate(0.3);
        e.setSkills(List.of(
                skill(1, 200, ScalingStat.DEF, 10, 0, 4),
                skill(2, 315, ScalingStat.DEF, 17.5, 2, 5),
                skill(3, 525, ScalingStat.DEF, 20, 6, 7)
        ));
        return e;
    }

    private InvocationCatalogEntry buildWater() {
        InvocationCatalogEntry e = new InvocationCatalogEntry();
        e.setId(3);
        e.setElement(ElementType.WATER);
        e.setHp(2500);
        e.setAtk(150);
        e.setDef(200);
        e.setVit(70);
        e.setLootRate(0.4);
        e.setSkills(List.of(
                skill(1, 150, ScalingStat.HP, 5, 0, 7),
                skill(2, 350, ScalingStat.HP, 7, 2, 4),
                skill(3, 250, ScalingStat.ATK, 12, 5, 5)
        ));
        return e;
    }

    private SkillTemplate skill(int num, int dmg, ScalingStat stat, double percent, int cooldown, int lvlMax) {
        SkillTemplate s = new SkillTemplate();
        s.setNum(num);
        s.setDmg(dmg);
        s.setCooldown(cooldown);
        s.setLvlMax(lvlMax);

        SkillTemplate.Ratio ratio = new SkillTemplate.Ratio();
        ratio.setStat(stat);
        ratio.setPercent(percent);
        s.setRatio(ratio);

        return s;
    }
}
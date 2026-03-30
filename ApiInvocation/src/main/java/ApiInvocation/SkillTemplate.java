package ApiInvocation;

public class SkillTemplate {
    private int num;
    private int dmg;
    private Ratio ratio;
    private int cooldown;
    private int lvlMax;

    public static class Ratio {
        private ScalingStat stat;
        private double percent;
        public ScalingStat getStat() { return stat; }
        public void setStat(ScalingStat stat) { this.stat = stat; }
        public double getPercent() { return percent; }
        public void setPercent(double percent) { this.percent = percent; }
    }

    // getters/setters
    public int getNum() { return num; }
    public void setNum(int num) { this.num = num; }
    public int getDmg() { return dmg; }
    public void setDmg(int dmg) { this.dmg = dmg; }
    public Ratio getRatio() { return ratio; }
    public void setRatio(Ratio ratio) { this.ratio = ratio; }
    public int getCooldown() { return cooldown; }
    public void setCooldown(int cooldown) { this.cooldown = cooldown; }
    public int getLvlMax() { return lvlMax; }
    public void setLvlMax(int lvlMax) { this.lvlMax = lvlMax; }
}

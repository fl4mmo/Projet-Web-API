package com.gatcha.monsterapi;

public class Skill {
    private int baseDamage;
    private ScalingStat scalingStat;
    private double scalingRatio;
    private int cooldown;

    private int upgradeLevel;
    private int upgradeMax;

    public Skill() {}

    // getters/setters
    public int getBaseDamage() { return baseDamage; }
    public void setBaseDamage(int baseDamage) { this.baseDamage = baseDamage; }

    public ScalingStat getScalingStat() { return scalingStat; }
    public void setScalingStat(ScalingStat scalingStat) { this.scalingStat = scalingStat; }

    public double getScalingRatio() { return scalingRatio; }
    public void setScalingRatio(double scalingRatio) { this.scalingRatio = scalingRatio; }

    public int getCooldown() { return cooldown; }
    public void setCooldown(int cooldown) { this.cooldown = cooldown; }

    public int getUpgradeLevel() { return upgradeLevel; }
    public void setUpgradeLevel(int upgradeLevel) { this.upgradeLevel = upgradeLevel; }

    public int getUpgradeMax() { return upgradeMax; }
    public void setUpgradeMax(int upgradeMax) { this.upgradeMax = upgradeMax; }
}

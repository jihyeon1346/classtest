public class Diana extends Champion
{
    public  Diana(String name, int level, int damage, int hp, int def,
                  int damageGrowth, int hpGrowth, int defGrowth)
    {
        super(name, level, damage, hp, def, damageGrowth, hpGrowth, defGrowth);
    }

    @Override
    public void useQ(Champion target)
    {
        addBattleCount();
        System.out.println(getName() + " Q스킬사용 ");
        target.takeDamage(getAttackDamage(68));
    }
    public void useW(Champion target)
    {
        addBattleCount();
        System.out.println(getName() + " W스킬사용 ");
        target.takeDamage(getAttackDamage(79));
    }
    public void useE(Champion target)
    {
        addBattleCount();
        System.out.println(getName() + " E스킬사용 ");
        target.takeDamage(getAttackDamage(64));
    }
    public void useR(Champion target)
    {
        addBattleCount();
        System.out.println(getName() + " R스킬사용 ");
        target.takeDamage(getAttackDamage(180));
    }


}

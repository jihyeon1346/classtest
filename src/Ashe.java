public class Ashe extends Champion implements RangedChampion
{
    public  Ashe(String name, int level, int damage, int hp, int def,
                 int damageGrowth, int hpGrowth, int defGrowth)
    {
        super(name, level, damage, hp, def, damageGrowth, hpGrowth, defGrowth);
    }

    @Override
    public void useQ(Champion target)
    {
        addBattleCount();
        System.out.println(getName() + " Q스킬사용 ");
        target.takeDamage(getAttackDamage(65));
    }
    public void useW(Champion target)
    {
        addBattleCount();
        System.out.println(getName() + " W스킬사용 ");
        target.takeDamage(getAttackDamage(70));
    }
    public void useE(Champion target)
    {
        addBattleCount();
        System.out.println(getName() + " E스킬사용 ");
        target.takeDamage(getAttackDamage(75));
    }
    public void useR(Champion target)
    {
        addBattleCount();
        System.out.println(getName() + " R스킬사용 ");
        target.takeDamage(getAttackDamage(200));
    }
    public void kite(Champion target)
    {
        System.out.println(getName() + " 카이팅 ");
    }




}

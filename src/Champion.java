public abstract class Champion
{
    private String name;
    private int level;
    private int damage;
    private int hp;
    private int def;
    private int damageGrowth;
    private int hpGrowth;
    private int defGrowth;
    private static int battleCount;
    private int baseHp;
    private int limitResurrect = 1;



    public static void addBattleCount()
    {
        battleCount++;
    }
    public static int getBattleCount()
    {
        return battleCount;
    }
    public static void resultBattleCount()
    {
        battleCount = 0;
    }


    public final void resurrect()
    {
        if(limitResurrect > 0)
        {
            if (this.hp <= 0)
            {

                this.hp = (int) (baseHp * 0.2);
                System.out.println(name + "이(가) 부활 했습니다. (체력 " + hp + ")");
                limitResurrect--;
                System.out.println("남은 부활횟수 : " + limitResurrect + "\n");
            }


        }

    }


    public Champion (String name, int level, int damage, int hp, int def,
                     int damageGrowth, int hpGrowth, int defGrowth)
    {
        this.name = name;
        this.level = level;
        this.damage = damage;
        this.hp = hp;
        this.def = def;
        this.damageGrowth = damageGrowth;
        this.hpGrowth = hpGrowth;
        this.defGrowth = defGrowth;
        this.baseHp = hp;
    }



    public void takeDamage(int damage)
    {
        //방어력

        int actualDamage = damage - this.def;
        if(actualDamage < 0) actualDamage = 0;

        hp -= actualDamage;
        if (hp <= 0)
            hp = 0;

        System.out.println(name + "이(가)" + actualDamage + "피해를 입었습니다.");
        System.out.println("(현재 체력" + hp + ")");
        if(hp <= 0)
        {
            System.out.println(getName() + "사망");
        }


    }
    public boolean isAlive()
    {
        return hp <= 0;
    }

    public int getLevel()
    {
        return this.level;
    }

    public String  getName()
    {
        return name;
    }
    public int getAttackDamage(int skillDamage)
    {
        return skillDamage + this.damage / 2;
    }
    public int getHp()
    {
        return hp;
    }

    public void levelUp() {
        this.level += 1;
        this.damage += damageGrowth;
        this.hp += hpGrowth;
        this.def += defGrowth;

        System.out.println(name + " 레벨업! Lv." + level);
    }

    public abstract void useQ(Champion target);

    public abstract void useW(Champion target);

    public abstract void useE(Champion target);

    public abstract void useR(Champion target);




    public void basicAttack(Champion target)
    {
        addBattleCount();
        System.out.println(getName() + " -> " + target.getName() + " 평타 공격");
        target.takeDamage(this.damage);
    }
}

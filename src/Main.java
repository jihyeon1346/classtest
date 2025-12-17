public class Main

{
    public static void main(String[] args)
    {
        System.out.println("==== 소환사의 협곡에 오신 것을 환영합니다 ====\n");

        // 챔피언 생성
        Champion ashe = new Ashe("애쉬",
                GameConstants.asheLevel, GameConstants.asheDmg, GameConstants.asheHp,
                GameConstants.asheDef, GameConstants.asheDmgGrowth,
                GameConstants.asheHpGrowth, GameConstants.asheDefGrowth);

        Champion garen = new Garen("가렌",
                GameConstants.garenLevel, GameConstants.garenDmg, GameConstants.garenHp,
                GameConstants.garenDef, GameConstants.garenDmgGrowth,
                GameConstants.garenHpGrowth, GameConstants.garenDefGrowth);

        Champion annie = new Annie("애니",
                GameConstants.annieLevel, GameConstants.annieDmg, GameConstants.annieHp,
                GameConstants.annieDef, GameConstants.annieDmgGrowth,
                GameConstants.annieHpGrowth, GameConstants.annieDefGrowth);

        Champion diana = new Diana("다이애나",
                GameConstants.dianaLevel, GameConstants.dianaDmg, GameConstants.dianaHp,
                GameConstants.dianaDef, GameConstants.dianaDmgGrowth,
                GameConstants.dianaHpGrowth, GameConstants.dianaDefGrowth);


        // 팀 생성

        Team<Champion> blue = new Team<>("블루");
        Team<Champion> red = new Team<>("레드");

        // 팀에 챔피언 추가
        blue.addMember(ashe);
        blue.addMember(annie);

        red.addMember(garen);
        red.addMember(diana);

        System.out.println();



        Battle.oneVsOne(blue, red);
    }
}

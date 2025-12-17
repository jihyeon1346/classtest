import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Battle
{
    private static Random random = new Random();

    public static void oneVsOne(Team<Champion> t1, Team<Champion> t2)
    {
        List<Champion> team1Alive = new ArrayList<>(t1.getMembers());
        List<Champion> team2Alive = new ArrayList<>(t2.getMembers());

        Champion c1 = randomPick(t1.getMembers());
        Champion c2 = randomPick(t2.getMembers());


        System.out.println("\n===== 1:1 전투 시작 =====");
        System.out.println(c1.getName() + " vs " + c2.getName());

        int round = 0;

        // 팀 전멸까지 반복
        while (!team1Alive.isEmpty() && !team2Alive.isEmpty())
        {
            round++;

            Champion attacker;
            Champion defender;

            // 랜덤으로 선공 결정
            if (random.nextInt(2) == 0)
            {
                attacker = c1;
                defender = c2;
            }
            else
            {

                attacker = c2;
                defender = c1;
            }




            int action = random.nextInt(6);

            switch (action)
            {
                case 0:
                    attacker.basicAttack(defender);
                    break;
                case 1:
                    attacker.useQ(defender);
                    break;
                case 2:
                    attacker.useW(defender);
                    break;
                case 3:
                    attacker.useE(defender);
                    break;
                case 4:
                    attacker.useR(defender);
                    break;
                case 5:
                    if (random.nextInt(2) == 0)
                    {
                        attacker.levelUp();
                    }
                    attacker.basicAttack(defender);
                    break;
            }

            System.out.println();

            // 부활 체크
            if (attacker.getHp() <= 0)
            {
                attacker.resurrect();
            }
            else if (defender.getHp() <= 0)
            {
                defender.resurrect();
            }

            //사망시 교체
            if (c1.getHp() <= 0)
            {
                team1Alive.remove(c1);// 죽은 챔피언 제거

                if (!team1Alive.isEmpty())
                {
                    c1 = randomPick(team1Alive);  // 새 챔피언 투입
                    System.out.println(t1.getName() + " 팀에서 " + c1.getName() + " 교체");
                    System.out.println();
                }
            }
            if (c2.getHp() <= 0)
            {
                team2Alive.remove(c2);
                if (!team2Alive.isEmpty())
                {
                    c2 = randomPick(team2Alive);
                    System.out.println(t2.getName() + " 팀에서 " + c2.getName() + " 교체");
                    System.out.println();
                }
            }


            // 라운드 제한
            if (round >= 50)
            {
                System.out.println("시간 초과!");
                break;
            }
        }

        System.out.println("=== 전투 종료 ===");
        System.out.println();
        System.out.println("=== 전투 결과 ===");
        System.out.println("총 전투 횟수: " + Champion.getBattleCount());

        // 승패 판정 (hp > 0 이면 살아있음)
        if (team1Alive.isEmpty() && team2Alive.isEmpty())
        {
            System.out.println("무승부");
        }
        else if (team2Alive.isEmpty())
        {
            System.out.println(t1.getName() + " 승리!");
        }
        else if (team1Alive.isEmpty())
        {
            System.out.println(t2.getName() + " 승리!");
        }
        else
        {
            System.out.println("무승부 (시간 초과)");
        }

        for (Champion c : team1Alive)
        {
            System.out.println("  " + t1.getName() + " - " + c.getName() + " (HP: " + c.getHp() + ")");
        }
        for (Champion c : team2Alive)
        {
            System.out.println("  " + t2.getName() + " - " + c.getName() + " (HP: " + c.getHp() + ")");
        }

    }

    private static Champion randomPick(List<Champion> list)
    {
        return list.get(random.nextInt(list.size()));
    }
}


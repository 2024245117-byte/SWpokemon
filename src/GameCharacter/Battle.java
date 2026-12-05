package GameCharacter;

import java.util.Random;
import java.util.Scanner;

/**
 * 야생 조우 한 건의 행동과 반격을 진행하고 결과를 Main에 돌려준다.
 *
 */
public class Battle
{
    public enum Result
    {
        WIN, CAPTURED, LOSE, INPUT_ENDED
    }

    private final Scanner input;
    private final Random random;

    public Battle(Scanner input)
    {
        this.input = input;
        // 시연할 때만 난수 순서를 고정해 같은 흐름을 보여 줄 수 있다.
        Long demoSeed = Long.getLong("swpokemon.demoSeed");
        if (demoSeed == null)
        {
            random = new Random();
        }
        else
        {
            random = new Random(demoSeed);
        }
    }

    // Main에서 받은 포켓몬 객체를 사용하므로 바뀐 HP가 다음 조우에도 이어진다.
    public Result run(Player player, Pokemon active, Pokemon wild)
    {
        // 조우를 새로 시작할 때마다 회복 기회가 생긴다.
        boolean healUsed = false;

        System.out.println("\n야생 포켓몬 등장! " + wild.getName());
        while (true)
        {
            printBattleMenu(active, wild);
            if (!input.hasNextLine())
            {
                return Result.INPUT_ENDED;
            }

            String choice = input.nextLine().trim();
            if (choice.equals("1"))
            {
                System.out.println(active.getName() + "의 공격!");
                int previousHP = wild.getHP();
                active.useSkill(wild);
                printDamage(wild, previousHP);
                if (wild.isFainted())
                {
                    return Result.WIN;
                }
            }
            else if (choice.equals("2"))
            {
                int captureChance = calculateCaptureChance(wild);
                if (captureChance == 0)
                {
                    System.out.println("포획에 실패했습니다. 상대 HP를 절반 이하로 낮추세요.");
                }
                else
                {
                    System.out.println("포획 확률 " + captureChance + "%");
                    // Battle에서 난수를 한 번 뽑고, 통과하면 Player가 HP 조건 확인과 등록을 맡는다.
                    if (random.nextInt(100) < captureChance && player.getcha(wild))
                    {
                        return Result.CAPTURED;
                    }
                    System.out.println("포획에 실패했습니다.");
                }
            }
            else if (choice.equals("3"))
            {
                if (healUsed)
                {
                    System.out.println("이번 조우에서는 이미 회복했습니다.");
                    continue;
                }

                int currentHP = active.getHP();
                int maxHP = active.getMaxHP();
                if (currentHP == maxHP)
                {
                    System.out.println("HP가 가득 차 있습니다.");
                    continue;
                }

                int healAmount = Math.max(1, maxHP / 4);
                active.heal(healAmount);
                healUsed = true;
                // 최대 HP에 걸리면 회복량이 줄어들므로 실제 HP 차이를 보여 준다.
                int restoredHP = active.getHP() - currentHP;
                System.out.println(active.getName() + "의 HP가 " + restoredHP + " 회복되었습니다.");
            }
            else
            {
                System.out.println("1, 2, 3 중 하나를 입력하세요.");
                continue;
            }

            // 조우가 끝나지 않고 턴이 진행됐을 때 상대가 한 번 반격한다.
            System.out.println(wild.getName() + "의 반격!");
            int previousHP = active.getHP();
            wild.useSkill(active);
            printDamage(active, previousHP);
            if (active.isFainted())
            {
                return Result.LOSE;
            }
        }
    }

    private int calculateCaptureChance(Pokemon wild)
    {
        int currentHP = wild.getHP();
        int maxHP = wild.getMaxHP();
        if (wild.isFainted() || currentHP > maxHP / 2)
        {
            return 0;
        }

        // 줄어든 HP를 백분율로 바꾸고 소수점 아래는 버린다.
        return (int) ((maxHP - currentHP) * 100L / maxHP);
    }

    private void printDamage(Pokemon target, int previousHP)
    {
        int currentHP = target.getHP();
        int damage = previousHP - currentHP;
        System.out.println(target.getName() + " HP " + previousHP + " → " + currentHP + " (" + damage + " 피해)");
    }

    private void printBattleMenu(Pokemon active, Pokemon wild)
    {
        System.out.println("\n[야생 조우]");
        System.out.println("출전 포켓몬  " + active.getName() + "  HP " + active.getHP() + "/" + active.getMaxHP());
        System.out.println("야생 포켓몬  " + wild.getName() + "  HP " + wild.getHP() + "/" + wild.getMaxHP());
        System.out.println("1. 전투");
        System.out.println("2. 포획");
        System.out.println("3. 회복");
        System.out.print("선택 번호 > ");
    }
}

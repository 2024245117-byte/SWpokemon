package game;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import character.*;
import game.Battle.Result;

/**
 * 게임을 시작하고, 메인 메뉴와 조우 결과를 관리한다.
 *
 */
public class Main
{
    private static final int WILD_TYPE_COUNT = 3;

    public static void main(String[] args)
    {
        Player player = new Player("플레이어");
        player.addPokemon(new WaterPokemon("수댕이(물)"));

        // Main에서 만든 입력을 Battle에 전달하고, 게임이 끝날 때 닫는다.
        try (Scanner input = new Scanner(System.in))
        {
            Battle battle = new Battle(input);
            int wildIndex = 0;

            while (true)
            {
                List<Pokemon> availablePokemon = findAvailablePokemon(player);
                if (availablePokemon.isEmpty())
                {
                    System.out.println("출전할 수 있는 포켓몬이 없어 게임을 종료합니다.");
                    return;
                }

                System.out.println("\n[메인 메뉴]");
                System.out.println("1. 야생 포켓몬 만나기");
                System.out.println("2. 포켓몬 센터");
                System.out.println("0. 게임 종료");
                System.out.print("번호 입력 > ");
                if (!input.hasNextLine())
                {
                    System.out.println("입력이 끝나 게임을 종료합니다.");
                    return;
                }

                String choice = input.nextLine().trim();
                if (choice.equals("0"))
                {
                    System.out.println("게임을 종료합니다.");
                    return;
                }
                if (choice.equals("2"))
                {
                    healAllPokemon(player);
                    continue;
                }
                if (!choice.equals("1"))
                {
                    System.out.println("0번, 1번, 2번 중 하나를 입력하세요.");
                    continue;
                }

                // 선택 화면에 보여 준 야생 포켓몬을 그대로 Battle에 넘긴다.
                Pokemon wild = createWildPokemon(wildIndex);
                Pokemon active = choosePokemon(input, availablePokemon, wild);
                if (active == null)
                {
                    System.out.println("입력이 끝나 게임을 종료합니다.");
                    return;
                }

                wildIndex = (wildIndex + 1) % WILD_TYPE_COUNT;
                
                Battle.Result result = battle.run(player, active, wild);

                printBattleResult(result, player, wild);
                if (result == Battle.Result.INPUT_ENDED)
                {
                    return;
                }
            }
        }
    }

    // 기절한 포켓몬도 센터에서 회복할 수 있으므로 보유 목록 전체를 순회한다.
    private static void healAllPokemon(Player player)
    {
        System.out.println("\n[포켓몬 센터]");
        for (Pokemon pokemon : player.getPokemonList())
        {
            int previousHP = pokemon.getHP();
            int maxHP = pokemon.getMaxHP();
            if (previousHP < maxHP)
            {
                player.fullyHeal(pokemon);
            }
            System.out.println(pokemon.getName() + " HP " + previousHP + " → " + pokemon.getHP() + "/" + maxHP);
        }
        System.out.println("보유 포켓몬의 HP가 모두 가득 찼습니다.");
    }

    private static List<Pokemon> findAvailablePokemon(Player player)
    {
        List<Pokemon> availablePokemon = new ArrayList<>();
        for (Pokemon pokemon : player.getPokemonList())
        {
            if (!pokemon.isFainted())
            {
                availablePokemon.add(pokemon);
            }
        }
        return availablePokemon;
    }

    // 선택 도중 입력이 끝나면 null을 돌려줘 Main에서 게임을 종료할 수 있게 한다.
    private static Pokemon choosePokemon(Scanner input, List<Pokemon> availablePokemon, Pokemon wild)
    {
        if (availablePokemon.size() == 1)
        {
            return availablePokemon.get(0);
        }

        while (true)
        {
            System.out.println("\n[출전 포켓몬 선택]");
            System.out.println("상대 포켓몬  " + wild.getName());
            System.out.println("상대 속성을 보고 출전할 포켓몬을 고르세요.");
            for (int i = 0; i < availablePokemon.size(); i++)
            {
                Pokemon pokemon = availablePokemon.get(i);
                System.out.println((i + 1) + ". " + pokemon.getName()
                        + " [HP " + pokemon.getHP() + "/" + pokemon.getMaxHP() + "]");
            }
            System.out.print("번호 입력 > ");
            if (!input.hasNextLine())
            {
                return null;
            }

            String choice = input.nextLine().trim();
            for (int i = 0; i < availablePokemon.size(); i++)
            {
                if (choice.equals(String.valueOf(i + 1)))
                {
                    return availablePokemon.get(i);
                }
            }
            System.out.println("목록에 있는 번호를 입력하세요.");
        }
    }

    // 불 → 풀 → 물 순서를 고정해 같은 조우를 발표에서 재현할 수 있게 한다.
    private static Pokemon createWildPokemon(int wildIndex)
    {
        switch (wildIndex)
        {
            case 0:
                return new FirePokemon("뚜꾸리(불)");
            case 1:
                return new GrassPokemon("주리비얀(풀)");
            default:
                return new WaterPokemon("잉어킹(물)");
        }
    }

    private static void printBattleResult(Battle.Result result, Player player, Pokemon wild)
    {
        switch (result)
        {
            case WIN:
                System.out.println("전투에서 이겼습니다!");
                List<Pokemon> winLevelUp = player.getPokemonList();
                for (Pokemon pokemon : winLevelUp) {						//WIN 또는 CAPTURED일 때 포켓몬 레벨 업
                	pokemon.setLevel(pokemon.getLevel() + 1);
                }
                break;
            case CAPTURED:
                System.out.println("포획에 성공했습니다! 새로 잡은 포켓몬은 " + wild.getName() + "입니다.");
                System.out.println("잡은 포켓몬의 HP는 " + wild.getHP() + "/" + wild.getMaxHP() + "입니다.");
                System.out.println("보유 포켓몬은 모두 " + player.getPokemonList().size() + "마리입니다.");
                List<Pokemon> capturedLevelUp = player.getPokemonList();
                for (Pokemon pokemon : capturedLevelUp) {
                	pokemon.setLevel(pokemon.getLevel() + 1);
                }
                break;
            case LOSE:
                System.out.println("출전한 포켓몬이 쓰러져 이번 조우에서 졌습니다.");
                break;
            case INPUT_ENDED:
                System.out.println("입력이 끝나 게임을 종료합니다.");
                break;
        }
    }
}

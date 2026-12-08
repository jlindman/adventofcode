package y2026;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Day2
{
    public static final String WAYPOINTS = "roygbvroygbv";

    static final String testInput = "roygbv";

    static String input = "ryyrvrbobvovorobrvvobbororboyvvrbobroboborovboryroyorrooorbborboboyooovrrorovrvbrrryooooorrbrorrrybyrrvyrbborooroooryboyvvybybrbrovyrrrobbrbyybrrvrrryovrovyyvyrrborobrvrobryyrborvovrrrroorrrvryryrryyovbvyboybvoorrbybbrvrbvooyoybborbybvboooorvoyrybrbbrrbbryobrrbrrbrrrooyrrrovvrbrrrbrobrobboyrrrbrororbvrrybvoyovyvbbbrooyvbrrooboobrbrbrborrrryrvborboororryvbrrbrrrbbyobbrryoovbbbyoobbryboobrrrborbbrorvyybvborvoorobrbyrrvbyorybbvbyobboryoorrbvorvbbbyvoryorybrbroobrorryyyroorbovbybrrbrrobbbbvorovryrovbrrrrybrorbryboorvboyrvoorrrbrbvovbbvrvrororobbbrrvroooyobvooyvrbrroyrrroryvrbboyrrvorooorybbyvorrorobbrorbborrbbbbvovryvbvbvvooybbboyyrbrvyvrroobobroyoorroyroovoobborrobyroobrboroooovoobbbvrorrrovrbrybbvbyobyrbbybrbyoroyobbbrvrvyrrobyoobrorvyoroborrorroryoyboyvooobbobyvvbyrbrrbbbrroroyrorbvororrooybobroobrrbbrrorbrboobrbobbrboyvvboooryrorvrvrbrbovrrrrbvrorrooroobyoobbyboryrvryrbbrorybyoooorbrrbobbyooryborybvbybrovobroyyovvvrvoyrovryvroybrvvyroyboooybooyorrorbrobobvoyoobyryyryvoobovbyybovybovoryrorrvrorrybyybrrboo";

    public static void main(String[] args)
    {
        Day2 event = new Day2();
        //event.solvePart1();
        event.solvePart2();
    }


    void move(int next)
    {
        int currentPos = WAYPOINTS.indexOf(current);
        int nextPos = WAYPOINTS.indexOf(next, currentPos + 1);

        //System.out.printf("current = %c, next = %c%n", current, next);
        //System.out.printf("currentPos = %d, nextPos = %d%n", currentPos, nextPos);

        int distance = nextPos - currentPos;

        totalDistance += distance;
        current = next;
    }

    int totalDistance = 0;
    int current = 'r'; // start position

    private void solvePart1()
    {
        input.chars().forEach(this::move);

        System.out.println("Answer: " + totalDistance);
    }

    List<Character> reordered = new ArrayList<>();

    private void solvePart2()
    {
        String order = "rvbgyo";

        String testInput2 = "rybryb"; //32

        ArrayList<Character> reordered = new ArrayList<>(input.chars()
                                               .mapToObj(c -> (char) c)
                                               .toList());
        reordered.sort(Comparator.comparing(order::indexOf));
        System.out.println("reordered = " + reordered);

        reordered.forEach(this::move);

        System.out.println("Answer: " + totalDistance);

    };
}

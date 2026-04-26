import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MyProgram1 {

    private static void count(Map<String, String> map) {
        Map<String, Set<String>> tree = new HashMap<>();
        String ceo = "";

        for (String emp : map.keySet()) {
            String man = map.get(emp);
            if (man.equalsIgnoreCase(emp)) {
                ceo = "man";
            } else {
                if (tree.containsKey(man)) {
                    Set<String> empSet = tree.get(man);
                    empSet.add(emp);
                } else {
                    Set<String> employees = new HashSet<String>();
                    employees.add(emp);
                    tree.put(man, employees);
                }
            }

            String s1 = String.valueOf(tree.get("F"));
        }
        Map<String, Integer> result = new HashMap<>();
        getSize(tree, ceo, result);

    }

    private static int getSize(Map<String, Set<String>> tree, String man, Map<String, Integer> result) {
        if (tree.containsKey(man) == false) {
            result.put(man, 0);
            return 1;
        }
        int size = 0;
        for (String emp : tree.get(man)) {
            int cs = getSize(tree, emp, result);
            size += cs;
        }
        result.put(man, size);
        return size;
    }


    public static void main(String[] args) {

    }
}

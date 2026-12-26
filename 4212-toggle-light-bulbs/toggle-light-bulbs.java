
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        Collections.sort(bulbs);

        List<Integer> list = new ArrayList<>();

        int i = 0;

        while (i < bulbs.size()) {

            int count = 1;
            int current = bulbs.get(i);

            while (i + 1 < bulbs.size() &&
                   bulbs.get(i).equals(bulbs.get(i + 1))) {
                count++;
                i++;
            }

            if (count % 2 != 0) {
                list.add(current);
            }

            i++;
        }

        return list;
    }
}

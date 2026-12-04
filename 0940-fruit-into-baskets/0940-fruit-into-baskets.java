class Solution {
    public int totalFruit(int[] fruits) {
        Map<Integer, Integer> basket = new HashMap<>();
        int left = 0;
        int max_fruits = 0;

        for(int right = 0; right < fruits.length; right++){
            int curr_count = basket.getOrDefault(fruits[right], 0);
            basket.put(fruits[right], curr_count + 1);

            while (basket.size() > 2) {
                int fruitCount = basket.get(fruits[left]);
                if (fruitCount == 1)
                    basket.remove(fruits[left]);
                else
                    basket.put(fruits[left], fruitCount - 1);
                left++;
            }
            max_fruits = Math.max(max_fruits, right - left + 1);
        }
        return max_fruits;
    }
}
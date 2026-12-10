class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        Map<String, Integer> map = new HashMap<>();

        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        PriorityQueue<String> pq = new PriorityQueue<>((a, b) -> {

            if (!map.get(a).equals(map.get(b))) {
                return map.get(a) - map.get(b);
            }

            return b.compareTo(a);
        });
        for (String word : map.keySet()) {

            pq.offer(word);

            if (pq.size() > k) {
                pq.poll();
            }
        }

        String[] result = new String[k];

        for (int i = k - 1; i >= 0; i--) {
            result[i] = pq.poll();
        }

        return Arrays.asList(result);
    }
}
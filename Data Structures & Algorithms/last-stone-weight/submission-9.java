class Solution {
    public int lastStoneWeight(int[] stones) {
        if(stones == null || stones.length == 0) return 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> Integer.compare(b, a));
        for(int s : stones) pq.offer(s);

        while(!pq.isEmpty() && pq.size() > 1){
            int x = pq.poll();
            int y = pq.poll();
            if(x != y) pq.offer(x - y);
        }

        return pq.isEmpty() ? 0 : pq.peek();
    }
}

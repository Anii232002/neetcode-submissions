class Solution {
    public int leastInterval(char[] tasks, int n) {
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i = 0; i< tasks.length; i++){
            map.put(tasks[i],map.getOrDefault(tasks[i],0)+1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());

        for(Map.Entry<Character,Integer> e: map.entrySet()){
            pq.add(e.getValue());
        }

        Queue<Pair> q = new ArrayDeque<>();

        int time = 0;
        while(pq.size()!=0 || q.size()!=0){
            time ++;
            if (!pq.isEmpty()) {
                int remaining = pq.poll() - 1;
                if (remaining > 0) {
                    q.offer(new Pair(remaining, time + n));
                }
            }

            if (!q.isEmpty() && q.peek().time == time) {
                pq.offer(q.poll().cnt);
            }

        }

        return time;
    }
}

class Pair {
    int cnt;
    int time;

    Pair(int cnt, int time){
        this.cnt = cnt;
        this.time = time;
    }
}



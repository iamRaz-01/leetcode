class Solution {
    public int[] getOrder(int[][] tasks) {
        int n = tasks.length;
        int[][] sortedTasks =  new int [n][3];
        for(int i = 0 ; i < n ; i++){
            sortedTasks[i][0] = tasks[i][0];
            sortedTasks[i][1] = tasks[i][1];
            sortedTasks[i][2] = i;
        }
        Arrays.sort(sortedTasks , (a,b)->Integer.compare(a[0],b[0]));
        PriorityQueue<int [] > queue =  new PriorityQueue<>((a,b)->{
            if(a[1] == b[1]) return Integer.compare(a[2],b[2]);
            return Integer.compare(a[1],b[1]);
        });
        int time  = 0 ;
        int idx = 0 ;
        int[] result = new int[n];
        for(int i = 0 ; i < n ;i++){
            if(queue.isEmpty() && time < sortedTasks[idx][0]){
                time = sortedTasks[i][0];
            }
            while(idx<n && time>=sortedTasks[idx][0]){
                queue.offer(sortedTasks[idx]);
                idx++;
            }
            int [] task = queue.poll();
            time+=task[1];
            result[i] = task[2];
        }
        return result;
    }
   
}
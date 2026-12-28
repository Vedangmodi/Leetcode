class Solution {
    public int minLights(int[] arr) {
        int n = arr.length;

        int[] diff = new int[n + 1];

        for(int i=0; i<n; i++){
            int v = arr[i];

            if(v > 0){
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        boolean[] cov = new boolean[n];
        int running = 0;

        for(int i=0; i<n; i++){
            running += diff[i];
            cov[i] = running > 0;
        }

        int count = 0;
        int ii = 0;
        while(ii < n){
            if(cov[ii]){
                ii++;
                continue;
            }

            count++;
            ii += 3;
        }

        return count;
        
    }
}
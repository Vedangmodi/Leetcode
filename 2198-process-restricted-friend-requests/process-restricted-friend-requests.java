class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        boolean[] res = new boolean[requests.length];
        
        Set<Integer>[] enemies = new Set[n];
        int[] friends = new int[n];
        
        for (int i = 0; i < n; i++) {
            friends[i] = i;
            enemies[i] = new HashSet<>();
        }
        
        for (int i = 0; i < restrictions.length; i++) {
            //add person A to person B's enmey circle.
            //add person B to person A's enemy circle.
            enemies[restrictions[i][0]].add(restrictions[i][1]);
            enemies[restrictions[i][1]].add(restrictions[i][0]);
        }
        
        for (int i = 0; i < requests.length; i++) {
            int personA = findRootFriend(friends, requests[i][0]);
            int personB = findRootFriend(friends, requests[i][1]);
            Set<Integer> personAEnemies = enemies[personA];
            Set<Integer> personBEnemies = enemies[personB]; 
            
            if (personA == personB) {
                res[i] = true;
            } else if (!personAEnemies.contains(personB) && !personBEnemies.contains(personA)) {
                //can merge. update personB's root to be person A
                friends[personB] = personA;
                
                // add all B's enemies to A's enemyies
                personAEnemies.addAll(personBEnemies);
                
                // inform all B's enemies that A is a new enemy
                for (int k : personBEnemies) {
                    enemies[k].add(personA);
                }
                
                res[i] = true;
            } else {
                res[i] = false;
            }
        } 
        
        return res;
    }
    
    private int findRootFriend(int[] friends, int i) {
        if (friends[i] == i) {
            return i;
        }
        
        return findRootFriend(friends, friends[i]);
    }
}
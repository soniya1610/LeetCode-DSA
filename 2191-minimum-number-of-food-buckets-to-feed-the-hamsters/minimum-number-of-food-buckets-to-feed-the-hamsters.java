class Solution {
    public int minimumBuckets(String hamsters) {
        int answer = 0;
        int lastBucket = -2;
        int n = hamsters.length();

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) != 'H') continue;
            if (lastBucket == i - 1) continue;

            if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                lastBucket = i + 1;
                answer++;
            } else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                lastBucket = i - 1;
                answer++;
            } else {
                return -1;
            }
        }
        return answer;
    }
}
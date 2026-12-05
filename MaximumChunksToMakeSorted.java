
/*Asked in - IBS Interview

You are given an array.

You need to:
1. Divide the array into the maximum possible number of contiguous chunks.
2. Sort each chunk individually.
3. Concatenate all the sorted chunks.
4. The final concatenated array must be completely sorted.
5. Return the maximum number of chunks.

Math.max() – finds the maximum between two values.
Math.min() – finds the minimum between two values.
suffixMin[] – stores the minimum element from the current position to the end of the array.

Time complexity: O(N)
Space complexity: O(N)
*/

public class MaximumChunksToMakeSorted {

    public static void main(String[] args) {
        int[] arr = {1, 0, 2, 3, 4};
        System.out.println(maxChunksToSorted(arr));
    }

     public static int maxChunksToSorted(int[] arr) {

        int n = arr.length;
        int[] suffixMin = new int[n];

        suffixMin[n - 1] = arr[n - 1];

        // Calculate minimum from right to left
        for (int i = n - 2; i >= 0; i--) {
            suffixMin[i] = Math.min(arr[i], suffixMin[i + 1]);
        }

        int maxSoFar = Integer.MIN_VALUE;
        int chunks = 0;

        // Traverse from left to right
        for (int i = 0; i < n; i++) {

            maxSoFar = Math.max(maxSoFar, arr[i]);

            // Safe boundary to split
            if (i == n - 1 || maxSoFar <= suffixMin[i + 1]) {
                chunks++;
            }
        }

        return chunks;
    }


    
}

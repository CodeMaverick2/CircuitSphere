class Solution {  
    public int reversePairs(int[] A) {  
        if (A == null || A.length < 2) {  
            return 0;  
        }  
        return mergeSort(A, 0, A.length - 1);  
    }  
    
    private int mergeSort(int[] A, int left, int right) {  
        if (left >= right) {  
            return 0;  
        }  
        
        int mid = left + (right - left) / 2;  
        int count = mergeSort(A, left, mid) + mergeSort(A, mid + 1, right);  
        
        // Count reverse pairs  
        int j = mid + 1;  
        for (int i = left; i <= mid; i++) {  
            while (j <= right && A[i] > 2L * A[j]) {  
                j++;  
            }  
            count += (j - (mid + 1)); // Count how many elements in the right half are valid  
        }  
        
        // Merge the two halves  
        int[] temp = new int[right - left + 1];  
        int k = 0, leftIndex = left, rightIndex = mid + 1;  
        
        while (leftIndex <= mid && rightIndex <= right) {  
            if (A[leftIndex] <= A[rightIndex]) {  
                temp[k++] = A[leftIndex++];  
            } else {  
                temp[k++] = A[rightIndex++];  
            }  
        }  
        
        while (leftIndex <= mid) {  
            temp[k++] = A[leftIndex++];  
        }  
        
        while (rightIndex <= right) {  
            temp[k++] = A[rightIndex++];  
        }  
        
        // Copy the sorted elements back into the original array  
        for (int i = 0; i < temp.length; i++) {  
            A[left + i] = temp[i];  
        }  
        
        return count;  
    }  
}
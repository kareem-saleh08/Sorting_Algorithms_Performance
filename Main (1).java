import java.util.Random;

public class Main
{
    static double[][] Sorts_Time = new double[7][8]; // multi-dim array to hold all sorts' times
    static double[][] Sorts_Mem = new double[7][8]; // multi-dim array to hold all sorts' memory

    public static void main(String[] args)
    {
        Random rand = new Random();
        
        int[] n0 = new int[50]; // declaring and initializing array that will hold 50 random elements
        for (int i = 0; i < n0.length; i++)
        {
            n0[i] = Math.abs(rand.nextInt());
        }
        
        int[] n1 = new int[500]; //  declaring and initializing array that will hold 500 random elements
        for (int i = 0; i < n1.length; i++)
        {
            n1[i] = Math.abs(rand.nextInt());
        }
        
        int[] n2 = new int[1000]; //  declaring and initializing array that will hold 1000 random elements
        for (int i = 0; i < n2.length; i++)
        {
            n2[i] = Math.abs(rand.nextInt());
        }
        
        int[] n3 = new int[2000]; //  declaring and initializing array that will hold 2000 random elements
        for (int i = 0; i < n3.length; i++)
        {
            n3[i] = Math.abs(rand.nextInt());
        }
        
        int[] n4 = new int[3000]; //  declaring and initializing array that will hold 3000 random elements
        for (int i = 0; i < n4.length; i++)
        {
            n4[i] = Math.abs(rand.nextInt());
        }
        
        int[] n5 = new int[5000]; //  declaring and initializing array that will hold 5000 random elements
        for (int i = 0; i < n5.length; i++)
        {
            n5[i] = Math.abs(rand.nextInt());
        }
        
        int[] n6 = new int[7000]; //  declaring and initializing array that will hold 7000 random elements
        for (int i = 0; i < n6.length; i++)
        {
            n6[i] = Math.abs(rand.nextInt());
        }
        
        int[] n7 = new int[10000]; //  declaring and initializing array that will hold 10000 random elements
        for (int i = 0; i < n7.length; i++)
        {
            n7[i] = Math.abs(rand.nextInt());
        }
        
        int[][] nx = {n0, n1, n2, n3, n4, n5, n6, n7}; // array of element arrays
        
        for (int y = 0; y < nx.length; y++)
        {
            long startTime = System.currentTimeMillis(); // Start stopwatch
            InsertionSort(nx[y]);
            long endTime = System.currentTimeMillis();  // End stopwatch
            Sorts_Time[0][y] = (endTime - startTime); // Time taken to Insertion Sort n elements
            
            Runtime runtime = Runtime.getRuntime();
        
            System.gc(); // calling garbage collector to remove any unused memory 

            long memoryBefore = runtime.totalMemory() - runtime.freeMemory(); // Memory before
            InsertionSort(nx[y]);
            long memoryAfter = runtime.totalMemory() - runtime.freeMemory(); // Memory after 
            Sorts_Mem[0][y] = (memoryAfter-memoryBefore) / 1000.0; // Memory in KB
        
            
            startTime = System.currentTimeMillis(); // Start stopwatch
            HeapSort(nx[y]);
            endTime = System.currentTimeMillis();  // End stopwatch
            Sorts_Time[1][y] = (endTime - startTime); // Time taken to Heap Sort n elements
            
            System.gc(); // calling garbage collector to remove any unused memory 

            memoryBefore = runtime.totalMemory() - runtime.freeMemory(); // Memory before
            HeapSort(nx[y]);
            memoryAfter = runtime.totalMemory() - runtime.freeMemory(); // Memory after 
            Sorts_Mem[1][y] = (memoryAfter-memoryBefore) / 1000.0; // Memory in KB
        
            startTime = System.currentTimeMillis(); // Start stopwatch
            MergeSort(nx[y], 0, nx[y].length - 1);
            endTime = System.currentTimeMillis();  // End stopwatch
            Sorts_Time[2][y] = (endTime - startTime); // Time taken to Merge Sort n elements
            
            System.gc(); // calling garbage collector to remove any unused memory 

            memoryBefore = runtime.totalMemory() - runtime.freeMemory(); // Memory before
            MergeSort(nx[y], 0, nx[y].length - 1);
            memoryAfter = runtime.totalMemory() - runtime.freeMemory(); // Memory after 
            Sorts_Mem[2][y] = (memoryAfter-memoryBefore) / 1000.0; // Memory in KB
        
            startTime = System.currentTimeMillis(); // Start stopwatch
            QuickSort_None(nx[y]);
            endTime = System.currentTimeMillis();  // End stopwatch
            Sorts_Time[3][y] = (endTime - startTime); // Time taken to Quick Sort n elements with no cutoff
            
            System.gc(); // calling garbage collector to remove any unused memory 

            memoryBefore = runtime.totalMemory() - runtime.freeMemory(); // Memory before
            QuickSort_None(nx[y]);
            memoryAfter = runtime.totalMemory() - runtime.freeMemory(); // Memory after 
            Sorts_Mem[3][y] = (memoryAfter-memoryBefore) / 1000.0; // Memory in KB
            
            startTime = System.currentTimeMillis(); // Start stopwatch
            QuickSort10(nx[y]);
            endTime = System.currentTimeMillis();  // End stopwatch
            Sorts_Time[4][y] = (endTime - startTime); // Time taken to Quick Sort n elements with cutoff of 10 elements
            
            System.gc(); // calling garbage collector to remove any unused memory 

            memoryBefore = runtime.totalMemory() - runtime.freeMemory(); // Memory before
            QuickSort10(nx[y]);
            memoryAfter = runtime.totalMemory() - runtime.freeMemory(); // Memory after 
            Sorts_Mem[4][y] = (memoryAfter-memoryBefore) / 1000.0; // Memory in KB
            
            startTime = System.currentTimeMillis(); // Start stopwatch
            QuickSort50(nx[y]);
            endTime = System.currentTimeMillis();  // End stopwatch
            Sorts_Time[5][y] = (endTime - startTime); // Time taken to Quick Sort n elements with cutoff of 50 elements
            
            System.gc(); // calling garbage collector to remove any unused memory 

            memoryBefore = runtime.totalMemory() - runtime.freeMemory(); // Memory before
            QuickSort50(nx[y]);
            memoryAfter = runtime.totalMemory() - runtime.freeMemory(); // Memory after 
            Sorts_Mem[5][y] = (memoryAfter-memoryBefore) / 1000.0; // Memory in KB
            
            startTime = System.currentTimeMillis(); // Start stopwatch
            QuickSort200(nx[y]);
            endTime = System.currentTimeMillis();  // End stopwatch
            Sorts_Time[6][y] = (endTime - startTime); // Time taken to Quick Sort n elements with cutoff of 200 elements
            
            System.gc(); // calling garbage collector to remove any unused memory 

            memoryBefore = runtime.totalMemory() - runtime.freeMemory(); // Memory before
            QuickSort200(nx[y]);
            memoryAfter = runtime.totalMemory() - runtime.freeMemory(); // Memory after 
            Sorts_Mem[6][y] = (memoryAfter-memoryBefore) / 1000.0; // Memory in KB
        }
        
        // Printing the table of results
        
        System.out.print("Sorting Algorithm vs Time (ms) \t \n");
        printTable(Sorts_Time, new int[] {50, 500, 1000, 2000, 3000, 5000, 7000, 10000}); // printing table
        System.out.print("\n\n");
        
        
        System.out.print("Sorting Algorithm vs Memory Usage (KB) \t \n");
        printTable(Sorts_Mem, new int[] {50, 500, 1000, 2000, 3000, 5000, 7000, 10000}); // printing table
        System.out.print("\n\n");
    }
    
    public static void printTable(double[][] table, int[] n)
    {
        // row labels for Sorting Algorithms
        String[] sortingAlgo = {"Insertion \t", "Heap       \t", "Merge       \t", "Quick       \t", "Quick10       \t", "Quick50       \t", "Quick200    \t"};
        
        System.out.print("Sorting Algorithms\t");
        System.out.print("50\t\t");
        System.out.print("500\t\t");
        System.out.print("1K\t\t");
        System.out.print("2K\t\t");
        System.out.print("3K\t\t");
        System.out.print("5K\t\t");
        System.out.print("7K\t\t");
        System.out.println("10K");
        
        // print data for each sorting Algo
        for (int row = 0; row < table.length; row++)
        {
            // printing sorting algorithm name
            System.out.print(sortingAlgo[row] + "\t");

            for (int col = 0; col < n.length; col++)
            {
                System.out.print(Math.round(table[row][col] *10) / 10.0 + "\t\t");
            }

            System.out.println();  // Move to the next line for the next sorting algo
        }
    }
    
    public static void InsertionSort(int[] n)
    {
        int[] m = new int[n.length]; // declaring and initializing the array that we will work with
        System.arraycopy(n, 0, m, 0, n.length); // copying the elements in n to m in order not to mess with original array (since if we sort the original array then other algos will work on already sorted array)

        int j;
        for (int i = 1; i < m.length; i++) //for loop starting from 1 to the end (since first element is already a sorted list)
        {
            int temp = m[i]; //storing the newly inserted element in a temp variable
            for (j = i; j > 0 && (m[j - 1] > temp); j--) // traversing from the index of newly inserted element and heading to the first element in the list but stopping as soon as we find an element smaller than the temp element
            {
                m[j] = m[j - 1]; // shifting elements to the right
            }
            m[j] = temp; // dropping the element in its correct position
            
            //after k iterations we will have a sorted list of k sorted elements and we keep going until the whole list is sorted
        }
    }
    
   
    public static void HeapSort(int[] n)
    {
        int[] m = new int[n.length + 1];  // declaring and initializing the array that we will work with with an extra index to start heap at index 1 (to maintain accurate parent child relationships of indices)
        for (int a = 0; a < n.length; a++) //looping all the elements in the original array
        {
            int b = a + 1;  // To make the heap array start at index 1
            m[b] = n[a];    // Copying elements from original array to the array we'll work with

            int child = b; // setting index of child to b
            int parent = child / 2; // setting parent index to b/2 by def of indices in heap array
            
            //while loop to build max heap

            while (parent >= 1 && m[child] > m[parent]) // checking that we do not go above the root node (since nothing is above the root) and that child's element is greater than parent's element
            {
                swap(m, parent, child);  // swapping parent and child (percolating child up)
                child = parent; //setting child index to be the parent index 
                parent = child / 2; //changing parent index to a higher parent in the ThreadDeath
            }
        }

        for (int i = m.length - 1; i > 1; i--) //for loop from last element in max heap array to just before the root node at index 1
        {
            swap(m, 1, i);  // swapping the root (maximum element) with the last element
            percDown(m, 1, i - 1);  // using down percolations to restore max heap data property
        }
    }

    public static void percDown(int[] m, int i, int n) // percolate down method
    {
        int child; // declaring child var
        int tmp; 

        for (tmp = m[i]; 2 * i < n; i = child) //storing temp var = value at index i in array m to compare it with childeren (we make sure that node has at least a left child (left child index = 2*i) so we dont check a leaf node), i becomes the child index
        {
            child = 2 * i; //setting child to be the left child
            if (child != n-1 && m[child] < m[child + 1]) // if there is a right child greater than the left child
            {
                child++; // then we will set child to be the right child (to elevate it to parent state it as our node replaces it as right child)
            }

            if (tmp < m[child]) // if the element we have is less than the greater element of its 2 children 
            {
                m[i] = m[child]; //percolating down 
            }
            else
            {
                break;
            }
        }
        m[i] = tmp; // after finding the correct position, we drop our element
        
    }

    public static void MergeSort(int[] n, int start, int end) // merge sort method taking in an array and two indices indicating a range of indices that it will work on
    {
        int[] m = new int[n.length]; // declaring and initializing the array that we will work with
        System.arraycopy(n, 0, m, 0, n.length); // copying the elements in n to m in order not to mess with original array (since if we sort the original array then other algos will work on already sorted array)
        MergeSortHelper(m, 0, m.length-1); // helper function to not copy the array every single time
        
    }
    
    public static void MergeSortHelper(int[] m, int start, int end) // merge sort method taking in an array and two indices indicating a range of indices that it will work on
    {
        if (start < end) // making sure the pointers haven't crossed each other
        {
            int mid = (start + end) / 2; // declaring and initializing a middle element
            MergeSortHelper(m, start, mid); //recursive call on left side
            MergeSortHelper(m, mid + 1, end); // recursive call on right side
            merge(m, start, mid, end); // merging two sorted halves in one array (using pointers)
        }
    }

    private static void merge(int arr[], int start, int mid, int end) // merge routine that takes two sorted halves and puts them in an array using pointers (sorted)
    {
        int[] temp = new int[end - start + 1];
        int i = start; // setting i to be the start index for left half
        int j = mid + 1;// setting j to be the start index of right half
        int k = 0;//setting k to be the start of the merge array
        
        while (i <= mid && j <= end) // while both halves still have elements left
        {
            if (arr[i] <= arr[j]) // if we are pointing to a left half's element that is <= the right half's element that we are currently pointing at
            {
                temp[k] = arr[i]; // we put the left half's element in the merge array
                k += 1; // incrementing merge array by 1
                i += 1; // incrementing left half array by 1 (since we put its element in the merge array)
                
            }
            else // if we are pointing to a left half's element that is > the right half's element that we are currently pointing at
            {
                temp[k] = arr[j];// we put the right half's element in the merge array
                k += 1; // incrementing merge array by 1
                j += 1; // incrementing right half array by 1 (since we put its element in the merge array)
            }
        }
        
        //now we have copied one of the halves into the merge array completely and the other half still has elements not copied in the merge array

        while (i <= mid) // if we havent reached the end of the left half (if left half still has elements not copied in the merge array)
        {
            temp[k] = arr[i]; // we put the left half's element in the merge array
            k += 1; // incrementing merge array by 1
            i += 1; // incrementing left half array by 1 (since we put its element in the merge array)
        }
        while (j <= end) // if we havent reached the end of the right half (if right half still has elements not copied in the merge array)
        {
            temp[k] = arr[j]; // we put the right half's element in the merge array
            k += 1; // incrementing merge array by 1
            j += 1; // incrementing right half array by 1 (since we put its element in the merge array)
        }
        for (i = start; i <= end; i++) 
        {
            arr[i] = temp[i - start]; // copying back all elements of the merge array back to the original array
        }
    }
    
    public static void QuickSort_None(int[] n) //quick sort routine without cutoff
    {
        int[] m = new int[n.length]; // declaring and initializing the array that we will work with
        System.arraycopy(n, 0, m, 0, n.length); // copying the elements in n to m in order not to mess with original array (since if we sort the original array then other algos will work on already sorted array)
        QuickSort_None(m, 0, m.length - 1); // calling helper QuickSort_None method
    }

    private static void QuickSort_None(int[] arr, int l, int r) // QuickSort_None helper method that takes an array with 2 indices indicating which part of the array it's going to work on
    {
        if (l < r) //if the left and right indices dont cross
        {
            int pivot = medianOf3(arr, l, r); // getting pivot using the median of 3 method in search of better pivot choice
            int partition = partitionArray(arr, l, r, pivot); // partitioning array
            QuickSort_None(arr, l, partition - 1); // recursively sorting left subarray
            QuickSort_None(arr, partition + 1, r); // recursively sorting right subarray
        }
    }
    
    public static int [] InsertionSort(int[] n, int l, int r) //parameterized insertion sort method over a certain range of indices
    {
        int[] m = new int[n.length]; // copying all elements from priginal array to the array we'll work with

        System.arraycopy(n, 0, m, 0, n.length); // copying the elements in n to m in order not to mess with original array (since if we sort the original array then other algos will work on already sorted array)

        int j;

        for (int i = l + 1; i <= r; i++) //for loop starting from l+1 to the end (since first element is already a sorted list)
        {
            int temp = m[i]; //storing the newly inserted element in a temp variable
            for (j = i; j > l && (m[j - 1] > temp); j--) // traversing from the index of newly inserted element and heading to the first element in the list but stopping as soon as we find an element smaller than the temp element
            {
                m[j] = m[j - 1]; // shifting elements to the right
            }
            m[j] = temp; // dropping the element in its correct position
        }
        
        return m;
        
    }
    

    public static void QuickSort10(int[] n) 
    {
        int[] m = new int[n.length];// declaring and initializing the array that we will work with
        System.arraycopy(n, 0, m, 0, n.length); // copying the elements in n to m in order not to mess with original array (since if we sort the original array then other algos will work on already sorted array)
        QuickSort10(m, 0, m.length - 1);// calling helper QuickSort10 method
    }

    private static void QuickSort10(int[] arr, int l, int r) // QuickSort10 helper method that takes an array with 2 indices indicating which part of the array it's going to work on
    {
        if (r - l + 1 <= 10) // if size of array is <= 10
        {
            InsertionSort(arr, l, r); // we use parameterized insertion sort for this small array size
        } 
        else 
        {
            int median = medianOf3(arr, l, r); // getting pivot using the median of 3 method in search of better pivot choice
            int partition = partitionArray(arr, l, r, median); // partitioning array
            QuickSort10(arr, l, partition - 1); // recursively sorting left subarray
            QuickSort10(arr, partition + 1, r); // recursively sorting right subarray
        }
    }

    public static void QuickSort50(int[] n) 
    {
        int[] m = new int[n.length]; // declaring and initializing the array that we will work with
        System.arraycopy(n, 0, m, 0, n.length); // copying the elements in n to m in order not to mess with original array (since if we sort the original array then other algos will work on already sorted array)
        QuickSort50(m, 0, m.length - 1);// calling helper QuickSort50 method
    }

    private static void QuickSort50(int[] arr, int l, int r) // QuickSort50 helper method that takes an array with 2 indices indicating which part of the array it's going to work on
    {
        if (r - l + 1 <= 50) // if size of array is <= 50
        {
            InsertionSort(arr, l, r); // we use psrameterized insertion sort for this small array size
        }
        else 
        {
            int median = medianOf3(arr, l, r);// getting pivot using the median of 3 method in search of better pivot choice
            int partition = partitionArray(arr, l, r, median);//partitioning array
            QuickSort50(arr, l, partition - 1);// recursively sorting left subarray
            QuickSort50(arr, partition + 1, r);// recursively sorting right subarray
        }
    }

    public static void QuickSort200(int[] n) 
    {
        int[] m = new int[n.length]; // declaring and initializing the array that we will work with
        System.arraycopy(n, 0, m, 0, n.length); // copying the elements in n to m in order not to mess with original array (since if we sort the original array then other algos will work on already sorted array)
        QuickSort200(m, 0, m.length - 1); // calling helper QuickSort200 method
    }

    private static void QuickSort200(int[] arr, int l, int r) // QuickSort200 helper method that takes an array with 2 indices indicating which part of the array it's going to work on
    {
        if (r - l + 1 <= 200) // if size of array is <= 50
        {
            InsertionSort(arr, l, r); // we use psrameterized insertion sort for this small array size
        
        } 
        
        else 
        {
            int median = medianOf3(arr, l, r);// getting pivot using the median of 3 method in search of better pivot choice
            int partition = partitionArray(arr, l, r, median); //partitioning array
            QuickSort200(arr, l, partition - 1); // recursively sorting left subarray
            QuickSort200(arr, partition + 1, r);// recursively sorting right subarray
        }
    }


    public static int medianOf3(int[] arr, int l, int r) // median of 3 method to pick pivot
    {
        int c = (l + r) / 2; // calculating middle index
        
        if (arr[l] > arr[c]) // if element in left index > element in center index
        {
            swap(arr, l, c);
        }
        if (arr[l] > arr[r]) // if element in left index > element in right index
        {
            swap(arr, l, r);
        }
        if (arr[c] > arr[r]) // if element in center index > element in right index
        {
            swap(arr, c, r);
        }
        
        swap(arr,c,r-1); // we swap before last element since we already know that the last element is bigger than the center element (saving 1 comparison)
        
        return arr[r-1]; 
    }

    public static int partitionArray(int[] dataArray, int left, int right, int pivot) 
    {
        int leftPtr = left; 
        int rightPtr = right - 1;
    
        while (true) 
        {
            while (leftPtr < right && dataArray[++leftPtr] <= pivot) ;  // Increment left pointer until the element pointed to is greater than pivot
            while (rightPtr > left &&dataArray[--rightPtr] >= pivot) ; // Decrement right pointer until the element pointed to is less than pivot
        
            if (leftPtr >= rightPtr) 
            {  // If left pointer crosses or overlaps right pointer
                break;
            } 
            else 
            {
                swap(dataArray, leftPtr, rightPtr);  // Swap elements at leftPtr and rightPtr
            }
        }
    
        swap(dataArray, leftPtr, right - 1);  // Swap the pivot to the correct position
        return leftPtr;  // Return the partition index
    }


    public static void swap(int[] arr, int i, int j) //swap method
    {
        int temp = arr[i]; // temp var storing element in index i 
        arr[i] = arr[j]; // assigning the element in j to the arr[i]
        arr[j] = temp; // assigning the element in temp to arr[j]
    }
    
    
}

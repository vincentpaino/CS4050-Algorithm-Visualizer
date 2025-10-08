package vjpz6b_cs4050_assignment1; /**
 *
 * @author Ouda
 */

//importing the libraries that will be needed in this program

import javax.swing.*;
import java.awt.*;
import java.util.Calendar;
import java.util.Random;
import java.util.ArrayList;

//The class that has all the sorts in it
public class SortShow extends JPanel {

    // An array to hold the lines_lengths to be sorted
    public int[] lines_lengths;
    //The amount of lines needed
    public final int total_number_of_lines = 256;
    // An array to holds the scrambled lines_lengths
    public int[] scramble_lines;
    //A temp Array that is used later for sorts
    public int[] tempArray;

    //the default constructor for the vjpz6b_cs4050_assignment1.SortShow class
    // in SortGUI.java, this object is known as 'sortArea' and is how we run the sorting algorithms
    public SortShow() {
        //assigning the size for the lines_lengths below
        lines_lengths = new int[total_number_of_lines];
        for (int i = 0; i < total_number_of_lines; i++)
            lines_lengths[i] = i + 5;

    }


    //A method that scrambles the lines
    public void scramble_the_lines() {
        //A random generator
        Random num = new Random();
        //Randomly switching the lines
        for (int i = 0; i < total_number_of_lines; i++) {
            //getting a random number using the nextInt method (a number between 0 to i + 1)
            int j = num.nextInt(i + 1);
            //swapping The element at i and j
            swap(i, j);
        }
        //assigning the size for the scramble_lines below
        scramble_lines = new int[total_number_of_lines];
        //copying the now scrambled lines_lengths array into the scramble_lines array
        //to store for reuse for other sort methods
        //so that all sort methods will use the same scrambled lines for fair comparison
        for (int i = 0; i < total_number_of_lines; i++) {
            scramble_lines[i] = lines_lengths[i];
        }
        //Drawing the now scrambled lines_lengths
        paintComponent(this.getGraphics());
    }

    // method to display the lines being swappedo on the GUI as the algorithms sort
    public void updateLinesOnScreen() {
        //redrawing the lines_lengths
        paintComponent(this.getGraphics());
        //Causing a delay for 10ms
        delay(10);
    }

    //Swapping method that swaps two elements in the lines_lengths array taking two INDICES
    public void swap(int i, int j) {
        //storing the i element in lines_lengths in temp
        int temp = lines_lengths[i];
        //giving i element in lines_lengths the value of j element in lines_lengths
        lines_lengths[i] = lines_lengths[j];
        //giving j element in lines_lengths the value of temp
        lines_lengths[j] = temp;
    }

    //this method gets the smallest element in the array of lines_lengths given the first & last indexes
    public int getIndexOfSmallest(int first, int last) {
        int smallest = first;
        for (int j = first + 1; j <= last; j++) {
            if (lines_lengths[smallest] > lines_lengths[j]) {
                smallest = j;
            }
        }
        //You need to complete this part
        return smallest; //smallest = the index location of the smallest value
    }

    //this method gets the largest element in the array of lines_lengths given the first & last indexes
    public int getIndexOfLargest(int first, int last) {
        int largest = first;
        for (int j = first + 1; j <= last; j++) {
            if (lines_lengths[largest] < lines_lengths[j]) {
                largest = j;
            }
        }
        return largest; //largest = the index location of the smallest value
    }

    public void BubbleSort() {
        //getting the date and time when the bubble sort starts
        Calendar start = Calendar.getInstance();
        int length = total_number_of_lines;
        int left;
        int right;
        for (int i = 0; i < length; i++) {
            for (int j = 0; j < length - i - 1; j++) {
                left = j;
                right = j + 1;
                if (lines_lengths[left] > lines_lengths[right]) {
                    swap(left, right);
                    updateLinesOnScreen();
                }
            }
        }
        //getting the date and time when the bubble sort ends
        Calendar end = Calendar.getInstance();
        //getting the time it took for the bubble sort to execute & subtracting the end time with the start time
        SortGUI.bubbleTime = end.getTime().getTime() - start.getTime().getTime();
    }

    //The selectionSort method
    public void SelectionSort() {
        //getting the date and time when the selection sort starts
        Calendar start = Calendar.getInstance();
        //Using the selection sort to lines_lengths sort the array
        int last = lines_lengths.length - 1; //last index
        int smallest;
        for (int first = 0; first < last; first++) {
            smallest = getIndexOfSmallest(first, last);
            swap(first, smallest);
            updateLinesOnScreen();
        }

        //getting the date and time when the selection sort ends
        Calendar end = Calendar.getInstance();
        //getting the time it took for the selection sort to execute
        //subtracting the end time with the start time
        SortGUI.selectionTime = end.getTime().getTime() - start.getTime().getTime();
    }

    public void InsertionSort() {
        Calendar start = Calendar.getInstance();
        int length = total_number_of_lines;
        int j;
        int storeKey;
        for (int key = 1; key < length; key++) {
            storeKey = lines_lengths[key];
            j = key - 1;
            while (j >= 0 && lines_lengths[j] > storeKey) {
                lines_lengths[j + 1] = lines_lengths[j];
                updateLinesOnScreen();
                j--;
            }
            lines_lengths[j + 1] = storeKey;
            updateLinesOnScreen();
        }
        Calendar end = Calendar.getInstance();
        SortGUI.insertionTime = end.getTime().getTime() - start.getTime().getTime();
    }

    public void ShellSort() {
        Calendar start = Calendar.getInstance();
        int length = total_number_of_lines;
        int gapLeftEdge;
        int gapCopy;
        int storedVal;
        for (int gap = length / 2; gap > 0; gap = gap / 2) {
            for (int gapIterate = gap; gapIterate < length; gapIterate++) {
                gapLeftEdge = gapIterate - gap;
                gapCopy = gapIterate;
                storedVal = lines_lengths[gapCopy];
                if (gapLeftEdge >= 0 && lines_lengths[gapLeftEdge] > storedVal) {
                    while (gapLeftEdge >= 0 && lines_lengths[gapLeftEdge] > storedVal) {
                        lines_lengths[gapCopy] = lines_lengths[gapLeftEdge];
                        updateLinesOnScreen();
                        gapLeftEdge -= gap;
                        gapCopy -= gap;
                    }
                    lines_lengths[gapCopy] = storedVal;
                    updateLinesOnScreen();
                }


            }
        }
        Calendar end = Calendar.getInstance();
        SortGUI.shellTime = end.getTime().getTime() - start.getTime().getTime();
    }

    public int getNumDigits(int largest) {
        int digits = 1;
        largest = largest / 10;
        while (largest > 0) { // not dealing with negatives so it's okay to do > 0
            largest = largest / 10;
            digits++;
        }
        return digits;
    }

    public void InsertionSortForBucket(ArrayList<Integer> bucket){
        int length = bucket.size();
        int j;
        int storeKey;
        for (int key = 1; key < length; key++) {
            storeKey = lines_lengths[key];
            j = key - 1;
            while (j >= 0 && lines_lengths[j] > storeKey) {
                lines_lengths[j + 1] = lines_lengths[j];
                //updateLinesOnScreen();
                j--;
            }
            lines_lengths[j + 1] = storeKey;
            //updateLinesOnScreen();
        }
    }

    // Method that operates on the digit of the element based on the iteration from RadixSort() and assigns it to the right bucket.
    public int bucketIndex(int iteration, int element){
        int index;
        double divisor = Math.pow(10, iteration);
        index = (element / (int) divisor) % 10;
        return index;
    }

    public void BucketSort(int iteration){ // in our case, the element and the key are the same. Used for RadixSort()
        int length = total_number_of_lines;
        double lengthDouble = total_number_of_lines;
        int max = getIndexOfLargest(0, length - 1);
        int min = getIndexOfSmallest(0, length - 1);
        int numBuckets = 10;
        // 1. Create numBuckets empty buckets
        ArrayList<Integer>[] buckets = new ArrayList[numBuckets];
        for (int i = 0; i < numBuckets; i++) {
            buckets[i] = new ArrayList<Integer>();
        }
        // 2. Put array elements in different buckets
        // Radix sort with it sorting based on digit values with respect to each iteration in RadixSort()
        // Do I need a copy of the array to keep track of the individial digits?
        int divisor = 1;
        for (int i = 0; i < length; i++) {
            // int bi is the index of the bucket that it should go in.
            int bi = bucketIndex(iteration, lines_lengths[i]); // numBuckets acts as an incremental multiplier for each element
            buckets[bi].add(lines_lengths[i]);
        }
        // 3. Sort individual buckets using insertion sort
        for (int i = 0; i < numBuckets; i++) {
            InsertionSortForBucket(buckets[i]);
        }
        // 4. Concatenate all buckets into lines_lengths array
        int index = 0;
        for (int i = 0; i < numBuckets; i++) {
            for (int j = 0; j < buckets[i].size(); j++) {
                lines_lengths[index++] = buckets[i].get(j);
                updateLinesOnScreen();
            }
        }
    }

    // RadixSort buckets are always 0-9 to sort through digits
    public void RadixSort(){
        Calendar start = Calendar.getInstance();
        int length = total_number_of_lines;
        int largest = getIndexOfLargest(0, length - 1);
        int digits = getNumDigits(lines_lengths[largest]);

        for(int iteration = 0; iteration < digits; iteration++){
            BucketSort(iteration); // sorts each line into a bucket so we can do a stable sort on each
        }
        Calendar end = Calendar.getInstance();
        SortGUI.radixTime = end.getTime().getTime() - start.getTime().getTime();
    }

	///////////////////////////////////////////////////////////////////////////////////

		//recursive merge sort method
		public void R_MergeSort(){
			//getting the date and time when the recursive merge sort starts
			Calendar start = Calendar.getInstance();
			int first = 0;                        //index
            int last =  lines_lengths.length - 1; //index

            R_MergeSort(first, last); // calling R_MergeSort

			Calendar end = Calendar.getInstance();
			//getting the time it took for the iterative merge sort to execute
			//subtracting the end time with the start time
	        SortGUI.rmergeTime = end.getTime().getTime() - start.getTime().getTime();
			
		}
		
		//recursive merge sort method (with parameters)
		public void R_MergeSort(int first, int last){
            //tempArray = new int[total_number_of_lines]; // temp array to copy into real lines_lengths array
            int mid = (last + first )/2; // divide array in half, this is an index not a length...
			if(first < last) {      // divides and goes until there's 1 element in the subarrays
                R_MergeSort(first, mid); // 'mid' is the last on the left hand side
                R_MergeSort(mid+1, last); // 'last' is the last on the right hand side
                R_Merge(first, mid, last);
            }
				//Causing a delay for 10ms
				//delay(10);
		}
		
		//recursive merge sort method
        public void R_Merge(int first, int mid, int last) {
            int n1 = mid - first + 1; //lengths to iterate through for each half
            int n2 = last - mid;

            // Two subarrays left and right.
            int[] L = new int[n1];
            int[] R = new int[n2];

            // copying values into the subarrays to sort
            for (int i = 0; i < n1; i++) {
                L[i] = lines_lengths[first + i];
            }
            for (int j = 0; j < n2; j++) {
                R[j] = lines_lengths[mid + 1 + j];
            }

            int counter1 = 0, counter2 = 0;
            int tempArrayCounter = first;

            // sorting by comparing values between the subarrays
            while (counter1 < n1 && counter2 < n2) {
                if (L[counter1] <= R[counter2]) {
                    lines_lengths[tempArrayCounter++] = L[counter1++];
                } else {
                    lines_lengths[tempArrayCounter++] = R[counter2++];
                }
                updateLinesOnScreen();
            }
            // these two while loops deal with leftovers of one of the arrays above.
            while (counter1 < n1) {
                lines_lengths[tempArrayCounter++] = L[counter1++];
                updateLinesOnScreen();
            }

            while (counter2 < n2) {
                lines_lengths[tempArrayCounter++] = R[counter2++];
                updateLinesOnScreen();
            }
        }


        // iterates through both subarrays and sorts values less or greater than the pivot to the left or right
        public int partition(int first, int last) {
                int pivotValue = lines_lengths[(first + last)/2];
                while (first <= last) {
                    while (lines_lengths[first] < pivotValue) {
                        first++;
                    }
                    while (lines_lengths[last] > pivotValue) {
                        last--;
                    }
                    if (first <= last) {
                        swap(first, last);
                        updateLinesOnScreen();
                        first++;
                        last--;
                    }
                }
            return first; // this is now the new partition boundary
        }

		// Recursive Quick Sort method
        public void R_QuickSort(){
            Calendar start = Calendar.getInstance();
            int length = total_number_of_lines;
            int first = 0; //use to increment?
            int last = length - 1;

            R_QuickSort(first, last);

            Calendar end = Calendar.getInstance();
            SortGUI.rquickTime = end.getTime().getTime() - start.getTime().getTime();
        }

        public void R_QuickSort(int first, int last){
                if(first < last) { //base case
                    int pivot = partition(first, last); // pivot will be the first and last of the next calls.
                    R_QuickSort(first, pivot-1);// call quicksort recursive on the left side
                    R_QuickSort(pivot, last);// call quicksort recursive on the right side
                }
            }


	//////////////////////////////////////////////////////////////////////////////////////////
		
		//iterative merge sort method ** ALREADY COMPLETED **
		public void I_MergeSort()
		{
		//getting the date and time when the iterative merge sort starts
		Calendar start = Calendar.getInstance();
		//assigning the size for the tempArray below
		tempArray = new int[total_number_of_lines]; 
		//saving the value of total_number_of_lines
		int beginLeftovers = total_number_of_lines;

		
		for (int segmentLength = 1; segmentLength <= total_number_of_lines/2; segmentLength = 2*segmentLength)
		{
			beginLeftovers = I_MergeSegmentPairs(total_number_of_lines, segmentLength);
			int endSegment = beginLeftovers + segmentLength - 1;
			if (endSegment < total_number_of_lines - 1) 
			{
			I_Merge(beginLeftovers, endSegment, total_number_of_lines - 1);
			}
		} 

		// merge the sorted leftovers with the rest of the sorted array
		if (beginLeftovers < total_number_of_lines) {
			I_Merge(0, beginLeftovers-1, total_number_of_lines - 1);
		}
		//getting the date and time when the iterative merge sort ends
		Calendar end = Calendar.getInstance();
		//getting the time it took for the iterative merge sort to execute 
		//subtracting the end time with the start time
	    SortGUI.imergeTime = end.getTime().getTime() - start.getTime().getTime();
	} 

	// Merges segments pairs (certain length) within an array 
	public int I_MergeSegmentPairs(int l, int segmentLength)
	{
		//The length of the two merged segments 

		//You suppose to complete this part (Given).
		int mergedPairLength = 2 * segmentLength;
		int numberOfPairs = l / mergedPairLength;

		int beginSegment1 = 0;
		for (int count = 1; count <= numberOfPairs; count++)
		{
			int endSegment1 = beginSegment1 + segmentLength - 1;

			int beginSegment2 = endSegment1 + 1;
			int endSegment2 = beginSegment2 + segmentLength - 1;
			I_Merge(beginSegment1, endSegment1, endSegment2);

			beginSegment1 = endSegment2 + 1;
			//redrawing the lines_lengths
			paintComponent(this.getGraphics());
			//Causing a delay for 10ms
			delay(10);
		}
		// Returns index of last merged pair
		return beginSegment1;
		//return 1;//modify this line
	}

	public void I_Merge(int first, int mid, int last)
	{
		//You suppose  to complete this part (Given).
		// Two adjacent sub-arrays
		int beginHalf1 = first;
		int endHalf1 = mid;
		int beginHalf2 = mid + 1;
		int endHalf2 = last;

		// While both sub-arrays are not empty, copy the
		// smaller item into the temporary array
		int index = beginHalf1; // Next available location in tempArray
		for (; (beginHalf1 <= endHalf1) && (beginHalf2 <= endHalf2); index++)
		{
			// Invariant: tempArray[beginHalf1..index-1] is in order
			if (lines_lengths[beginHalf1] < lines_lengths[beginHalf2])
			{
				tempArray[index] = lines_lengths[beginHalf1];
				beginHalf1++;
			}
			else
			{
				tempArray[index] = lines_lengths[beginHalf2];
				beginHalf2++;
			}
		}
		//redrawing the lines_lengths
		//paintComponent(this.getGraphics());

		// Finish off the nonempty sub-array

		// Finish off the first sub-array, if necessary
		for (; beginHalf1 <= endHalf1; beginHalf1++, index++)
			// Invariant: tempArray[beginHalf1..index-1] is in order
			tempArray[index] = lines_lengths[beginHalf1];

		// Finish off the second sub-array, if necessary
		for (; beginHalf2 <= endHalf2; beginHalf2++, index++)
			// Invariant: tempa[beginHalf1..index-1] is in order
			tempArray[index] = lines_lengths[beginHalf2];

		// Copy the result back into the original array
		for (index = first; index <= last; index++)
			lines_lengths[index] = tempArray[index];
	}

	//////////////////////////////////////////////////////////////////////	
		
		//This method resets the window to the scrambled lines display
		public void reset(){
			if(scramble_lines != null)
			{
				//copying the old scrambled lines into lines_lengths
				for (int i = 0; i < total_number_of_lines; i++)
				{
					lines_lengths[i] = scramble_lines[i] ;
				}
			//Drawing the now scrambled lines_lengths
			paintComponent(this.getGraphics());
		    }
        }
		
	
		//This method colours the lines and prints the lines
		public void paintComponent(Graphics g){
 			super.paintComponent(g);
			//A loop to assign a colour to each line
			for(int i = 0; i < total_number_of_lines; i++){
				//using eight colours for the lines
				if(i % 8 == 0){
					g.setColor(Color.green);
				} else if(i % 8 == 1){
					g.setColor(Color.blue);
				} else if(i % 8 == 2){
					g.setColor(Color.yellow);
				} else if(i%8 == 3){
					g.setColor(Color.red);
				} else if(i%8 == 4){
					g.setColor(Color.black);
				} else if(i%8 == 5){
					g.setColor(Color.orange);
				} else if(i%8 == 6){
					g.setColor(Color.magenta);
				} else
					g.setColor(Color.gray);
				
				//Drawing the lines using the x and y-components 
				g.drawLine(4*i + 25, 300, 4*i + 25, 300 - lines_lengths[i]);
			}
			
		}
		
		//A delay method that pauses the execution for the milliseconds time given as a parameter
		public void delay(int time){
			try{
	        	Thread.sleep(time);
	        }catch(InterruptedException ie){
	        	Thread.currentThread().interrupt();
	        }
		}
		
	}


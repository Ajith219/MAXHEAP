import java.util.*;
class MaxHeap{
    int[] heap;
    int size;

    public MaxHeap(int capacity) {
        heap=new int[capacity];
        size=0;
    }
    int parent(int i){
        return(i-1)/2;
    }
    int left(int i){
        return 2*i+1;

    }
    int right(int i){
        return 2*i+2;
    }
    void insert(int val){
        if (size == heap.length) {
            throw new IllegalStateException("Heap is full");
        }
        heap[size] = val;
        int current = size;
        size++;
        while (current > 0 && heap[current] > heap[parent(current)]) {
            swap(current, parent(current));
            current = parent(current);
        }
    }

    private void swap(int i, int j) {
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }
    

}
public class Heap {
    public static void main(String[] args) {
        MaxHeap maxHeap = new MaxHeap(10);
        maxHeap.insert(10);
        maxHeap.insert(20);
        maxHeap.insert(15);
        maxHeap.insert(30);
        maxHeap.insert(5);

        System.out.println("Heap array: " + Arrays.toString(Arrays.copyOf(maxHeap.heap, maxHeap.size)));
    }

}

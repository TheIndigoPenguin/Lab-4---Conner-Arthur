import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
      System.out.println("Unsorted Array ---------------------------------------------------");
      ArrayList<Integer> integerList = Lab4.getList();
      Lab4.outputList(integerList);

      System.out.println("\n\nBubble sort results ----------------------------------------------");
      ArrayList<Integer> bubbleSortedList = Lab4.bubbleSort(integerList);
      Lab4.outputList(bubbleSortedList);

      System.out.println("\n\nInsertion sort results -------------------------------------------");
      ArrayList<Integer> insertionSortedList = Lab4.insertionSort(integerList);  
      Lab4.outputList(insertionSortedList);
    }
}

class Lab4 {
  public static ArrayList<Integer> insertionSort(ArrayList<Integer> integerList) {
    // Step 1 - Implement insertion sort algorithm here

    long startiTime = System.nanoTime();

    for (int i = 1; i < integerList.size(); i++){
      int current = integerList.get(i);
      int j = i - 1;
      while(j >= 0 && integerList.get(j) > current){
        integerList.set(j, j + 1);
        j--;
      }
      integerList.set(j + 1, current);
    }

    long endiTime = System.nanoTime();
    long iduration = (endiTime - startiTime);
    System.out.println("Insertion took this long: " + iduration);
    return integerList;
  }

  public static ArrayList<Integer> bubbleSort(ArrayList<Integer> integerList) {
    // Step 2 - Implement the bubble sort algorithm here

    long startbTime = System.nanoTime();

      for (int i = 0; i < integerList.size() - 1; i++){
        for(int j = 0; j < integerList.size() - i - 1; j++){
          if(integerList.get(j) > integerList.get(j + 1)){
            int temp = integerList.get(j + 1);
            integerList.set(j + 1, j);
            integerList.set(j, temp);
          }
        }
      }
    
    long endbTime = System.nanoTime();
    long bduration = (endbTime - startbTime);
    System.out.println("Bubble took this long: " + bduration);
    return integerList;
  }

  public static ArrayList<Integer> getList() {
    ArrayList<Integer> integerList = new ArrayList<>();
    String line;
    try (BufferedReader br = new BufferedReader(new FileReader("integers.txt"))) {
        while ((line = br.readLine()) != null) {
            integerList.add(Integer.parseInt(line));
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
    return integerList;
  }

  public static void outputList(ArrayList<Integer> integerList) {
    for (int i = 0; i < integerList.size(); i++) {
        System.out.print(integerList.get(i) + " ");
    }
  }
}
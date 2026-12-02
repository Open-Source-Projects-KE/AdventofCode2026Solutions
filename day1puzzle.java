package adventofcode;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class day1puzzle {
/*
* advent of code puzzle one solution:
* >> THE PROBLEM <<
* 1. I have input file of large amounts of numbers
* 2. I need to check the most 3 common numbers in the puzzle.
* 3. Multiply them by each other
*
* >> MY SOLUTION <<
* 1. initialize a for loop to read through the txt file.
* 2. sort the numbers in the file by their frequencies not by how large they are
* 3. record the number of times each number occurs
* 4. Update the array that contains the number of numbers
* 5. have a function that checks the top 3 most common numbers to occur
* 6. multiply the top 3 numbers by each other.
* 7. Output the code.
 */
    public static void main(String[] args){
        try {
            BufferedReader reader = new BufferedReader(new FileReader("/home/clencyc/Dev/Safaricom/learning-java/src/adventofcode/input.txt"));
            String line;
            Map<Integer, Integer> freqMap = new HashMap<>();
            List<Integer> numbers = new ArrayList<>();

            while((line = reader.readLine()) != null) {
                numbers.add(Integer.parseInt(line.trim()));
               // freqMap.put(numbers, freqMap.getOrDefault(numbers, 0) + 1);
            }
            reader.close();
            Collections.sort(numbers);

            List<Integer> uniqueIds = new ArrayList<>();
            List<Integer> frequencies = new ArrayList<>();

            int currentId = numbers.get(0);
            int currentCount = 1;

            for (int i = 1; i < numbers.size(); i++) {
                if (numbers.get(i).equals(currentId)) {
                    currentCount++;
                } else {
                    uniqueIds.add(currentId);
                    frequencies.add(currentCount);
                    currentId = numbers.get(i);
                    currentCount = 1;
                }
            }

            uniqueIds.add(currentId);
            frequencies.add(currentCount);

            long result = 1;
            for (int top = 0; top < 3; top++) {
                int maxIndex = 0;
                for (int i = 1; i < frequencies.size(); i++) {
                    if (frequencies.get(i) > frequencies.get(maxIndex)) {
                        maxIndex = i;
                    }
                }

                int mostCommonId = uniqueIds.get(maxIndex);
                int count = frequencies.get(maxIndex);

                result *= mostCommonId;

                frequencies.set(maxIndex, -1);
            }

            System.out.println("Final Answer: " + result);

        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
    }
}

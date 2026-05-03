import java.util.Scanner;

public class ADSAssignment3 {

    public static void main(String[] args) {
        Scanner inputReader = new Scanner(System.in);

        System.out.println("Choose task (1-4): ");
        int selectedTask = inputReader.nextInt();

        if (selectedTask == 1) {
            checkIfStringsAreAnagrams(inputReader);
        } else if (selectedTask == 2) {
            findKthSmallestElement(inputReader);
        } else if (selectedTask == 3) {
            computeMedianValue(inputReader);
        } else if (selectedTask == 4) {
            determineMinimumShippingCapacity(inputReader);
        } else {
            System.out.println("Invalid task number");
        }

        inputReader.close();
    }

    // Task 1
    public static void checkIfStringsAreAnagrams(Scanner inputReader) {
        String firstWord = inputReader.next();
        String secondWord = inputReader.next();

        char[] firstArray = firstWord.toCharArray();
        char[] secondArray = secondWord.toCharArray();

        performMergeSortOnCharacters(firstArray, 0, firstArray.length - 1);
        performMergeSortOnCharacters(secondArray, 0, secondArray.length - 1);

        boolean areEqual = true;

        if (firstArray.length != secondArray.length) {
            areEqual = false;
        } else {
            for (int i = 0; i < firstArray.length; i++) {
                if (firstArray[i] != secondArray[i]) {
                    areEqual = false;
                    break;
                }
            }
        }

        if (areEqual) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

    // Task 2
    public static void findKthSmallestElement(Scanner inputReader) {
        int arraySize = inputReader.nextInt();
        int[] numberArray = new int[arraySize];

        for (int i = 0; i < arraySize; i++) {
            numberArray[i] = inputReader.nextInt();
        }

        int kPosition = inputReader.nextInt();

        performMergeSortOnIntegers(numberArray, 0, arraySize - 1);

        System.out.println(numberArray[kPosition - 1]);
    }

    // Task 3
    public static void computeMedianValue(Scanner inputReader) {
        int arraySize = inputReader.nextInt();
        int[] numberArray = new int[arraySize];

        for (int i = 0; i < arraySize; i++) {
            numberArray[i] = inputReader.nextInt();
        }

        performMergeSortOnIntegers(numberArray, 0, arraySize - 1);

        if (arraySize % 2 == 1) {
            System.out.println(numberArray[arraySize / 2]);
        } else {
            int middleLeft = numberArray[(arraySize / 2) - 1];
            int middleRight = numberArray[arraySize / 2];
            System.out.println((middleLeft + middleRight) / 2);
        }
    }

    // Task 4
    public static void determineMinimumShippingCapacity(Scanner inputReader) {
        int numberOfPackages = inputReader.nextInt();
        int[] weightsArray = new int[numberOfPackages];

        for (int i = 0; i < numberOfPackages; i++) {
            weightsArray[i] = inputReader.nextInt();
        }

        int allowedDays = inputReader.nextInt();

        int minimumCapacity = findMinimumCapacityUsingBinarySearch(weightsArray, allowedDays);
        System.out.println(minimumCapacity);
    }

    public static int findMinimumCapacityUsingBinarySearch(int[] weightsArray, int allowedDays) {
        int leftBoundary = findMaximumWeight(weightsArray);
        int rightBoundary = findTotalWeight(weightsArray);

        int resultCapacity = rightBoundary;

        while (leftBoundary <= rightBoundary) {
            int middleCapacity = (leftBoundary + rightBoundary) / 2;

            if (canShipWithinDays(weightsArray, allowedDays, middleCapacity)) {
                resultCapacity = middleCapacity;
                rightBoundary = middleCapacity - 1;
            } else {
                leftBoundary = middleCapacity + 1;
            }
        }

        return resultCapacity;
    }

    public static boolean canShipWithinDays(int[] weightsArray, int allowedDays, int capacityLimit) {
        int requiredDays = 1;
        int currentLoad = 0;

        for (int weight : weightsArray) {
            if (currentLoad + weight > capacityLimit) {
                requiredDays++;
                currentLoad = 0;
            }
            currentLoad += weight;
        }

        return requiredDays <= allowedDays;
    }

    public static int findMaximumWeight(int[] weightsArray) {
        int maxWeight = weightsArray[0];
        for (int weight : weightsArray) {
            if (weight > maxWeight) {
                maxWeight = weight;
            }
        }
        return maxWeight;
    }

    public static int findTotalWeight(int[] weightsArray) {
        int totalWeight = 0;
        for (int weight : weightsArray) {
            totalWeight += weight;
        }
        return totalWeight;
    }

    // Merge Sort for integers
    public static void performMergeSortOnIntegers(int[] array, int leftIndex, int rightIndex) {
        if (leftIndex < rightIndex) {
            int middleIndex = (leftIndex + rightIndex) / 2;

            performMergeSortOnIntegers(array, leftIndex, middleIndex);
            performMergeSortOnIntegers(array, middleIndex + 1, rightIndex);

            mergeIntegerArrays(array, leftIndex, middleIndex, rightIndex);
        }
    }

    public static void mergeIntegerArrays(int[] array, int leftIndex, int middleIndex, int rightIndex) {
        int leftSize = middleIndex - leftIndex + 1;
        int rightSize = rightIndex - middleIndex;

        int[] leftArray = new int[leftSize];
        int[] rightArray = new int[rightSize];

        for (int i = 0; i < leftSize; i++) {
            leftArray[i] = array[leftIndex + i];
        }

        for (int j = 0; j < rightSize; j++) {
            rightArray[j] = array[middleIndex + 1 + j];
        }

        int i = 0, j = 0, k = leftIndex;

        while (i < leftSize && j < rightSize) {
            if (leftArray[i] <= rightArray[j]) {
                array[k] = leftArray[i];
                i++;
            } else {
                array[k] = rightArray[j];
                j++;
            }
            k++;
        }

        while (i < leftSize) {
            array[k] = leftArray[i];
            i++;
            k++;
        }

        while (j < rightSize) {
            array[k] = rightArray[j];
            j++;
            k++;
        }
    }

    // Merge Sort for characters
    public static void performMergeSortOnCharacters(char[] array, int leftIndex, int rightIndex) {
        if (leftIndex < rightIndex) {
            int middleIndex = (leftIndex + rightIndex) / 2;

            performMergeSortOnCharacters(array, leftIndex, middleIndex);
            performMergeSortOnCharacters(array, middleIndex + 1, rightIndex);

            mergeCharacterArrays(array, leftIndex, middleIndex, rightIndex);
        }
    }

    public static void mergeCharacterArrays(char[] array, int leftIndex, int middleIndex, int rightIndex) {
        int leftSize = middleIndex - leftIndex + 1;
        int rightSize = rightIndex - middleIndex;

        char[] leftArray = new char[leftSize];
        char[] rightArray = new char[rightSize];

        for (int i = 0; i < leftSize; i++) {
            leftArray[i] = array[leftIndex + i];
        }

        for (int j = 0; j < rightSize; j++) {
            rightArray[j] = array[middleIndex + 1 + j];
        }

        int i = 0, j = 0, k = leftIndex;

        while (i < leftSize && j < rightSize) {
            if (leftArray[i] <= rightArray[j]) {
                array[k] = leftArray[i];
                i++;
            } else {
                array[k] = rightArray[j];
                j++;
            }
            k++;
        }

        while (i < leftSize) {
            array[k] = leftArray[i];
            i++;
            k++;
        }

        while (j < rightSize) {
            array[k] = rightArray[j];
            j++;
            k++;
        }
    }
}

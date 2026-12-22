import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        long studentSeed = 250053412L;

        System.out.println("BPR215 Ödev 2 | Furkan Say | 250053412");

        Runner[] runners = RunnerGenerator.generate(1000, studentSeed);
        System.out.println("\n--- İlk 5 Koşucu ---");
        for (int i = 0; i < 5; i++) {
            System.out.println(runners[i]);
        }

        long total = SearchTools.totalSeconds(runners, 0);
        long average = total / runners.length;
        Runner fastestRunner = SearchTools.fastest(runners, 0);
        int alanyaCount = SearchTools.countByCity(runners, 0, "Alanya");

        System.out.println("\n--- Özyinelemeli İstatistikler ---");
        System.out.println("Toplam Süre (sn): " + total);
        System.out.println("Ortalama Süre (sn): " + average);
        System.out.println("En Hızlı Koşucu: " + fastestRunner);
        System.out.println("Alanya Katılımcı Sayısı: " + alanyaCount);

        System.out.println("\n--- Arama Deneyi ---");
        int existingBib = runners[250].getBibNumber();
        SearchTools.inspectedCount = 0;
        int idx1 = SearchTools.binarySearchByBib(runners, existingBib, 0, runners.length - 1);
        System.out.println("Binary Search (Var olan Bib " + existingBib + "): İndeks = " + idx1 + ", İncelenen = " + SearchTools.inspectedCount);

        SearchTools.inspectedCount = 0;
        int idx2 = SearchTools.binarySearchByBib(runners, 9999, 0, runners.length - 1);
        System.out.println("Binary Search (Var olmayan Bib 9999): İndeks = " + idx2 + ", İncelenen = " + SearchTools.inspectedCount);

        String lastName = runners[999].getName();
        SearchTools.inspectedCount = 0;
        int idx3 = SearchTools.linearSearchByName(runners, lastName);
        System.out.println("Linear Search (Son koşucu " + lastName + "): İndeks = " + idx3 + ", İncelenen = " + SearchTools.inspectedCount);

        SearchTools.inspectedCount = 0;
        int idx4 = SearchTools.linearSearchByName(runners, "Ali Veli");
        System.out.println("Linear Search (Var olmayan 'Ali Veli'): İndeks = " + idx4 + ", İncelenen = " + SearchTools.inspectedCount);

        System.out.println("\n--- Sıralama Deneyi ---");
        System.out.println("Boyut\tAlgoritma\tKarşılaştırma\tSüre (ms)\tDoğrulama");
        int[] sizes = {100, 1000, 10000};
        for (int size : sizes) {
            Runner[] baseData = RunnerGenerator.generate(size, studentSeed);
            Runner[] expected = baseData.clone();
            Arrays.sort(expected);

            Runner[] selCopy = baseData.clone();
            Sorter.comparisonCount = 0;
            long start = System.nanoTime();
            Sorter.selectionSort(selCopy);
            double selMs = (System.nanoTime() - start) / 1_000_000.0;
            System.out.printf("%d\tSelection\t%d\t\t%.3f\t\t%s\n", size, Sorter.comparisonCount, selMs, verifyOrder(selCopy, expected));

            Runner[] insCopy = baseData.clone();
            Sorter.comparisonCount = 0;
            start = System.nanoTime();
            Sorter.insertionSort(insCopy);
            double insMs = (System.nanoTime() - start) / 1_000_000.0;
            System.out.printf("%d\tInsertion\t%d\t\t%.3f\t\t%s\n", size, Sorter.comparisonCount, insMs, verifyOrder(insCopy, expected));

            Runner[] mergeCopy = baseData.clone();
            Sorter.comparisonCount = 0;
            start = System.nanoTime();
            Runner[] mergeResult = Sorter.mergeSort(mergeCopy);
            double mergeMs = (System.nanoTime() - start) / 1_000_000.0;
            System.out.printf("%d\tMerge\t\t%d\t\t%.3f\t\t%s\n", size, Sorter.comparisonCount, mergeMs, verifyOrder(mergeResult, expected));
        }

        System.out.println("\n--- Kararlılık Deneyi ---");
        Runner[] stabilityList = {
                new Runner(1001, "Ali", "Alanya", 12000),
                new Runner(1002, "Banu", "Konya", 11000),
                new Runner(1003, "Cem", "Alanya", 12000),
                new Runner(1004, "Duru", "İzmir", 10500),
                new Runner(1005, "Eda", "Antalya", 11000),
                new Runner(1006, "Fatih", "Ankara", 12000),
                new Runner(1007, "Gül", "Manavgat", 10500),
                new Runner(1008, "Hakan", "Alanya", 11000)
        };

        Runner[] selStability = stabilityList.clone();
        Sorter.selectionSort(selStability);
        System.out.println("Selection Sort Sonucu (Kararsız - Unstable):");
        for (Runner r : selStability) {
            System.out.println(r);
        }

        Runner[] insStability = stabilityList.clone();
        Sorter.insertionSort(insStability);
        System.out.println("\nInsertion Sort Sonucu (Kararlı - Stable):");
        for (Runner r : insStability) {
            System.out.println(r);
        }

        // Runner[] hugeList = RunnerGenerator.generate(100000, studentSeed);
        // System.out.println(SearchTools.totalSeconds(hugeList, 0));
    }

    private static String verifyOrder(Runner[] actual, Runner[] expected) {
        if (actual.length != expected.length) {
            return "hatalı";
        }
        for (int i = 0; i < actual.length; i++) {
            if (actual[i].getFinishSeconds() != expected[i].getFinishSeconds()) {
                return "hatalı";
            }
        }
        return "doğru";
    }
}

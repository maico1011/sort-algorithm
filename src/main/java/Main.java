import java.io.File;
import java.util.Arrays;

import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

public class Main {
    public static void main(String[] args) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            // jsonファイルから配列を読み込み
            int[] ary = mapper.readValue(new File("array.json"), int[].class);

            int[] mergeAry = Arrays.copyOf(ary, ary.length);
            int[] quickAry = Arrays.copyOf(ary, ary.length);

            int left = 0;
            int right = mergeAry.length;

            System.out.println("ソート前の配列");
            System.out.println(Arrays.toString(mergeAry));

            double mergeSortStart = System.nanoTime();
            MergeSort.sort(mergeAry, left, right);
            double mergeSortEnd = System.nanoTime();

            System.out.println("マージソート実行結果");
            System.out.println(Arrays.toString(mergeAry));
            System.out.println("処理時間：" + (mergeSortEnd - mergeSortStart) + " ns");

            double quickSortStart = System.nanoTime();
            QuickSort.sort(quickAry, left, right - 1);
            double quickSortEnd = System.nanoTime();

            System.out.println("クイックソート実行結果");
            System.out.println(Arrays.toString(quickAry));
            System.out.println("処理時間：" + (quickSortEnd - quickSortStart) + " ns");

        } catch (JacksonException e) {
            System.out.println("エラー: ファイルの読み込みに失敗しました");
        }
    }
}
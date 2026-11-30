public class MergeSort {
    public static void sort(int[] ary, int left, int right) {
        if (right - left <= 1) {
            return;
        }
        // 中央を計算
        int mid = left + (right - left) / 2;
        // 前半部分を再帰的にソート
        sort(ary, left, mid);
        // 後半部分を再帰的にソート
        sort(ary, mid, right);
        merge(ary, left, mid, right);
    }

    private static void merge(int[] ary, int left, int mid, int right) {
        // 左と右の部分配列のサイズ
        int leftLength = mid - left;
        int rightLength = right - mid;

        // 一時配列を作成
        int[] aryLeft = new int[leftLength];
        int[] aryRight = new int[rightLength];

        // データを一時配列にコピー
        System.arraycopy(ary, left, aryLeft, 0, leftLength);
        System.arraycopy(ary, mid, aryRight, 0, rightLength);

        // マージ用のインデックス
        int i = 0;
        int j = 0;
        int k = left;

        // マージ
        while(i < leftLength && j < rightLength) {
            if(aryLeft[i] <= aryRight[j]) {
                ary[k++] = aryLeft[i++];
            } else {
                ary[k++] = aryRight[j++];
            }
        }

        // 残りの要素をコピー
        while(i < leftLength) {
            ary[k++] = aryLeft[i++];
        }
        while(j < rightLength) {
            ary[k++] = aryRight[j++];
        }
    }
}

public class QuickSort {
    public static void sort(int[] ary, int left, int right) {

        if (right <= left) {
            return;
        }

        int leftPoint = left;
        int rightPoint = right;
        // 基準点の割り出し（中央の値を利用）
        int pivot = ary[leftPoint + (rightPoint - leftPoint) / 2];

        do {
            while (ary[leftPoint] < pivot ){
                leftPoint++;
            }
            while (pivot < ary[rightPoint]) {
                rightPoint--;
            }
            if (leftPoint <= rightPoint) {
                int temp = ary[leftPoint];
                ary[leftPoint] = ary[rightPoint];
                ary[rightPoint] = temp;
                leftPoint++;
                rightPoint--;
            }
        }while (leftPoint <= rightPoint);
        // 左右のポインターが先頭、末尾に到達するまで繰り返す
        if(left < rightPoint){
            sort(ary, left, rightPoint);
        }
        if(leftPoint < right){
            sort(ary, leftPoint, right);
        }

    }
}

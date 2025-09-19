import java.util.concurrent.RecursiveTask;

public class RecursiveTaskt extends RecursiveTask<Integer> {
    private double[] arr;
    private  int from;
    private  int to;
    private static int limit = 1000;

    public RecursiveTaskt(double[] arr, int from, int to) {
        this.arr = arr;
        this.from = from;
        this.to = to;
    }

    @Override
    protected Integer compute() {
        if(to - from < limit){
            int count = 0;
            for (int i = from; i < to; i++) {
                if(arr[i] > 0.2) count++;
            }

            return count;
        }else {
            int mid = from + (to - from) / 2;
            RecursiveTaskt taskt = new RecursiveTaskt(arr, from, mid);
            RecursiveTaskt taskt2 = new RecursiveTaskt(arr, mid, to);
            invokeAll(taskt,taskt2);

            return taskt.join() + taskt2.join();
        }
    }
}

package statistics;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

public class StatsReducer extends Reducer<DoubleWritable, IntWritable, Text, DoubleWritable> {
    private double min = Double.MAX_VALUE;
    private double max = Double.MIN_VALUE;
    private List<Double> values = new ArrayList<>();

    /**
     * The reduce method collects all unique keys, stores them for statistical processing, 
     * and updates min/max.
     *
     * @param key The numeric value emitted by the Mapper.
     * @param values An iterable list of counts.
     * @param context The context object for writing results.
     * @throws IOException If an I/O error occurs.
     * @throws InterruptedException If the reduce task is interrupted.
     */
    @Override
    public void reduce(DoubleWritable key, Iterable<IntWritable> values, Context context) throws IOException, InterruptedException {
        double num = key.get();
        this.values.add(num);

        if (num < min) min = num;
        if (num > max) max = num;
    }

     /**
     * The cleanup method is called once after all reduce calls.
     * It calculates statistical summaries: min, max, median, 10th and 90th percentiles.
     *
     * @param context The context object used to emit final statistics.
     * @throws IOException If an I/O error occurs.
     * @throws InterruptedException If the task is interrupted.
     */
    @Override
    protected void cleanup(Context context) throws IOException, InterruptedException {

        // Sort the collected values for percentile and median calculations
        Collections.sort(values);
        int n = values.size();

        // Calculate median based on number of elements
        double median = (n % 2 == 0) ? (values.get(n / 2 - 1) + values.get(n / 2)) / 2 : values.get(n / 2);

        // Emit statistical metrics for output
        context.write(new Text("Min"), new DoubleWritable(min));
        context.write(new Text("Max"), new DoubleWritable(max));
        context.write(new Text("Median"), new DoubleWritable(median));
        context.write(new Text("10th Percentile"), new DoubleWritable(values.get(n / 10)));
        context.write(new Text("90th Percentile"), new DoubleWritable(values.get(n * 9 / 10)));
    }
}

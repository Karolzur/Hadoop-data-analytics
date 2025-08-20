package statistics;

import java.io.IOException;

import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class StatsMapper extends Mapper<LongWritable, Text, DoubleWritable, IntWritable> {
    private final static IntWritable one = new IntWritable(1);

    /**
     * The map method parses each line of input as a double. If the line contains
     * a valid number, it emits the number as the key and the value 1 as the count.
     * 
     * @param key The byte offset.
     * @param value The actual content of the line (numeric string).
     * @param context The context to write output key-value pairs to.
     * @throws IOException If an input or output error occurs.
     * @throws InterruptedException If the job is interrupted.
     */
    @Override
    public void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {
        try {
            double number = Double.parseDouble(value.toString().trim());
            context.write(new DoubleWritable(number), one);
        } catch (NumberFormatException e) {
        }
    }
}

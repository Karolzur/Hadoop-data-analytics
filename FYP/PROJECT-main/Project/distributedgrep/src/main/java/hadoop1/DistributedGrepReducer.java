package hadoop1;

import java.io.IOException;
import java.util.Iterator;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapred.MapReduceBase;
import org.apache.hadoop.mapred.OutputCollector;
import org.apache.hadoop.mapred.Reducer;
import org.apache.hadoop.mapred.Reporter;

public class DistributedGrepReducer extends MapReduceBase implements Reducer<Text, IntWritable, Text, IntWritable> {

     /**
     * The reduce method aggregates the counts of each matched line (key) by summing up all
     * the values associated with that line.
     *
     * @param key The matched line being reduced.
     * @param values An iterator over all counts associated with the matched line.
     * @param output The output collector to emit the line and its total count.
     * @param reporter Allows reporting progress or other information.
     * @throws IOException If an input or output error occurs.
     */
    @Override
    public void reduce(Text key, Iterator<IntWritable> values, OutputCollector<Text, IntWritable> output, Reporter reporter) throws IOException {
        int sum = 0;
        // Iterate through all counts associated with the current line
        while(values.hasNext()) {
            sum += values.next().get();
        }
        output.collect(key, new IntWritable(sum));
    }
}

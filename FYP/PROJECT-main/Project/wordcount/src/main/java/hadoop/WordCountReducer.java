package hadoop;

import java.io.IOException;
import java.util.Iterator;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapred.MapReduceBase;
import org.apache.hadoop.mapred.OutputCollector;
import org.apache.hadoop.mapred.Reducer;
import org.apache.hadoop.mapred.Reporter;

public class WordCountReducer extends MapReduceBase implements Reducer<Text, IntWritable, Text, IntWritable> {

    /**
     * The reduce method aggregates the counts of each word (key) by summing up all
     * the values provided for that word.
     *
     * @param key The word being reduced.
     * @param values An iterator over all values associated with the key (word counts).
     * @param output The output collector to emit the word and its total count.
     * @param reporter Allows reporting progress or other information.
     * @throws IOException If an input or output error occurs.
     */
    @Override
    public void reduce(Text key, Iterator<IntWritable> values, OutputCollector<Text,IntWritable> output, Reporter reporter) throws IOException {
        int sum=0;
        while (values.hasNext()) {
            sum+=values.next().get();
        }
        output.collect(key,new IntWritable(sum));
    }
}



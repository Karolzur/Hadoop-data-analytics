package hadoop;

import java.io.IOException;
import java.util.StringTokenizer;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapred.MapReduceBase;
import org.apache.hadoop.mapred.Mapper;
import org.apache.hadoop.mapred.OutputCollector;
import org.apache.hadoop.mapred.Reporter;

public class WordCountMapper extends MapReduceBase implements Mapper<LongWritable, Text, Text, IntWritable> {

    private final static IntWritable one = new IntWritable(1);
    private Text word = new Text();

     /**
     * The map method processes one line of input at a time, tokenizing the line into words
     * and outputting each word with a count of 1.
     *
     * @param key The offset of the line in the input file.
     * @param value The content of the line to be processed.
     * @param output The output collector to emit word-count pairs.
     * @param reporter Allows reporting progress or other information.
     * @throws IOException If an input or output error occurs.
     */
    @Override
    public void map(LongWritable key, Text value, OutputCollector<Text,IntWritable> output, Reporter reporter) throws IOException {
        String line = value.toString().toLowerCase();
        StringTokenizer tokenizer = new StringTokenizer(line);

        while (tokenizer.hasMoreTokens()) {
            String cleanedWord = tokenizer.nextToken().replaceAll("[^a-zA-Z0-9]", ""); // Remove punctuation

            if (!cleanedWord.isEmpty()) {
                word.set(cleanedWord);
                output.collect(word, one);
            }   
        }
    }
}


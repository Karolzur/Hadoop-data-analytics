package hadoop1;

import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapred.JobConf;
import org.apache.hadoop.mapred.MapReduceBase;
import org.apache.hadoop.mapred.Mapper;
import org.apache.hadoop.mapred.OutputCollector;
import org.apache.hadoop.mapred.Reporter;


public class DistributedGrepMapper extends MapReduceBase implements Mapper<LongWritable, Text, Text, IntWritable>{
    private Pattern pattern;
    private final static IntWritable one = new IntWritable(1);
    private Text matchedLine = new Text();

     /**
     * Configures the Mapper by retrieving the regular expression pattern
     * from the job configuration.
     *
     * @param job The JobConf object containing the job's configuration.
     */
    @Override
    public void configure(JobConf job) {
        String regex = job.get("grep.pattern");
        pattern = Pattern.compile(regex);
    }

    /**
     * The map method processes each line of input, checks if it matches the configured
     * regular expression, and emits the line along with a count of 1 if it matches.
     *
     * @param key The offset of the line in the input file.
     * @param value The content of the line to be processed.
     * @param output The output collector to emit matched lines and their counts.
     * @param reporter Allows reporting progress or other information.
     * @throws IOException If an input or output error occurs.
     */
    @Override
    public void map(LongWritable key, Text value, OutputCollector<Text, IntWritable> output, Reporter reporter) throws IOException {
        String line = value.toString();
        Matcher matcher = pattern.matcher(line);

        // If the line matches the pattern
        if(matcher.find()) {
            matchedLine.set(line);
            output.collect(matchedLine, one);
        }
    }
}

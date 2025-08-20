package hadoop;

import java.io.IOException;

import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapred.FileInputFormat;
import org.apache.hadoop.mapred.FileOutputFormat;
import org.apache.hadoop.mapred.JobClient;
import org.apache.hadoop.mapred.JobConf;
import org.apache.hadoop.mapred.TextInputFormat;
import org.apache.hadoop.mapred.TextOutputFormat;

public class WordCountDriver {
    /**
     * The main method sets up and executes the WordCount MapReduce job.
     *
     * @param args Command-line arguments where args[0] is the input path and args[1] is the output path.
     * @throws IOException If an input or output error occurs.
     */
    public static void main(String[] args) throws IOException{
        JobConf conf = new JobConf(WordCountDriver.class);
        conf.setJobName("WordCount");

        // Specify the types of the job's output key and value
        conf.setOutputKeyClass(Text.class);
        conf.setOutputValueClass(IntWritable.class);

        // Specify the Mapper, Combiner, and Reducer classes to use
        conf.setMapperClass(WordCountMapper.class);
        conf.setCombinerClass(WordCountReducer.class);
        conf.setReducerClass(WordCountReducer.class);

        // Specify the input and output formats for the job
        conf.setInputFormat(TextInputFormat.class);
        conf.setOutputFormat(TextOutputFormat.class);
        
        // Set the input and output paths for the job from command-line arguments
        FileInputFormat.setInputPaths(conf,new Path(args[0]));
        FileOutputFormat.setOutputPath(conf,new Path(args[1]));

        JobClient.runJob(conf);

    }
}

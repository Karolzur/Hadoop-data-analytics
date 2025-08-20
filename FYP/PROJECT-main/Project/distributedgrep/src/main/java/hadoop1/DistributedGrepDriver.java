package hadoop1;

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

public class DistributedGrepDriver {

    /**
     * The main method sets up and runs the Distributed Grep MapReduce job.
     *
     * @param args Command-line arguments: <input path>, <output path>, and <pattern>.
     * @throws IOException If an input or output error occurs.
     */
    public static void main(String[] args) throws IOException {
        // Ensure the correct number of arguments are provided
        if(args.length < 3) {
            System.err.println("Usage: DistributedGrepDriver <input path> <output path> <pattern>");
            System.exit(-1);
        }

        JobConf conf = new JobConf(DistributedGrepDriver.class);
        conf.setJobName("DistributedGrep");
        // Store the regular expression pattern in the job configuration
        conf.set("grep.pattern", args[2]);

        // Specify the types of the job's output key and value
        conf.setOutputKeyClass(Text.class);
        conf.setOutputValueClass(IntWritable.class);

        // Specify the Mapper and Reducer classes to use
        conf.setMapperClass(DistributedGrepMapper.class);
        conf.setReducerClass(DistributedGrepReducer.class);

        // Specify the input and output formats for the job
        conf.setInputFormat(TextInputFormat.class);
        conf.setOutputFormat(TextOutputFormat.class);

        // Set the input and output paths for the job
        FileInputFormat.setInputPaths(conf, new Path(args[0]));
        FileOutputFormat.setOutputPath(conf, new Path(args[1]));

        JobClient.runJob(conf);
    }
}

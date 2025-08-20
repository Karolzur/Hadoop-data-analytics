package kmeanscluster;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class KMeansMapper extends Mapper<LongWritable, Text, IntWritable, Text> {
    private List<Point> centroids = new ArrayList<>();

    /**
     * The setup method runs once per Mapper task before the map() method.
     * It loads the centroids from a HDFS file into memory.
     *
     * @param context the context of the Hadoop job
     */
    @Override
    protected void setup(Context context) throws IOException {
        Configuration conf = context.getConfiguration();
        Path path = new Path("hdfs://localhost:9000/centroids.txt");

        // Open the centroids file from HDFS
        FileSystem fs = FileSystem.get(conf);
        BufferedReader br = new BufferedReader(new InputStreamReader(fs.open(path)));

        // Read each line and parse it into a Point object
        String line;
        while ((line = br.readLine()) != null) {
            centroids.add(new Point(line));
        }
        br.close();
    }

    /**
     * The map function takes each data point from the input and calculates
     * the Euclidean distance to all centroids. It finds the nearest centroid
     * and emits a key-value pair where the key is the ID of the closest
     * centroid.
     *
     * @param key     the byte offset 
     * @param value   the line content, representing a point
     * @param context the output context used to emit results
     */
    @Override
    protected void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {
        Point point = new Point(value.toString());
        double minDist = Double.MAX_VALUE;
        int closest = -1;

        // Loop through all centroids to find the nearest one
        for (int i = 0; i < centroids.size(); i++) {
            double dist = point.distance(centroids.get(i));
            if (dist < minDist) {
                minDist = dist;
                closest = i;
            }
        }

        context.write(new IntWritable(closest), new Text(point.toString()));
    }
}
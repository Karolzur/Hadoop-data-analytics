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
import org.apache.hadoop.io.NullWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class KMeansDriver {

     /**
     * Compares old and new centroid files to determine whether the clustering process has converged.
     * If centroids do not change between iterations, the algorithm is considered converged.
     *
     * @param oldCentroids Path to the old centroids file in HDFS
     * @param newCentroids Path to the newly computed centroids file in HDFS
     * @param conf Hadoop configuration
     * @return true if centroids are the same
     * @throws IOException If an input or output exception occurs
     */
    public static boolean hasConverged(Path oldCentroids, Path newCentroids, Configuration conf) throws IOException {
        FileSystem fs = FileSystem.get(conf);
        List<String> oldC = new ArrayList<>();
        List<String> newC = new ArrayList<>();

        try (BufferedReader oldReader = new BufferedReader(new InputStreamReader(fs.open(oldCentroids)))) {
            String line;
            while ((line = oldReader.readLine()) != null) {
                oldC.add(line.trim());
            }
        }

        try (BufferedReader newReader = new BufferedReader(new InputStreamReader(fs.open(newCentroids)))) {
            String line;
            while ((line = newReader.readLine()) != null) {
                newC.add(line.trim());
            }
        }

        return oldC.equals(newC); // Return true if the centroids have not changed
    }

    /**
     * Main method for running the K-Means clustering algorithm using MapReduce.
     * It loops through multiple iterations of the MapReduce job until convergence or max iterations is reached.
     *
     * @param args Command-line arguments
     * @throws Exception In case of an exception
     */
    public static void main(String[] args) throws Exception {
        int maxIterations = 10;
        int iteration = 0;
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);

        Path inputPath = new Path("/input/clustered_points.txt");
        Path centroidPath = new Path("centroids.txt");

        while (iteration < maxIterations) {
            Job job = Job.getInstance(conf, "KMeans Iteration " + iteration);
            job.setJarByClass(KMeansDriver.class);

            // Specify the Mapper and Reducer classes to use
            job.setMapperClass(KMeansMapper.class);
            job.setReducerClass(KMeansReducer.class);

            job.setMapOutputKeyClass(IntWritable.class);
            job.setMapOutputValueClass(Text.class);

            // Specify the types of the job's output key and value
            job.setOutputKeyClass(NullWritable.class);
            job.setOutputValueClass(Text.class);

            // Set input and output paths for this iteration
            FileInputFormat.setInputPaths(job, inputPath);
            Path outputPath = new Path("output/kmeans/" + iteration);
            FileOutputFormat.setOutputPath(job, outputPath);

            job.waitForCompletion(true);

            Path newCentroids = new Path(outputPath, "part-r-00000");

            // Check for convergence
            if (fs.exists(centroidPath)) {
                if (hasConverged(centroidPath, newCentroids, conf)) {
                    System.out.println("Converged at iteration " + iteration);
                    break;
                }
                fs.delete(centroidPath, false);
            }
            // Copy new centroids to the expected file for next iteration
            fs.copyToLocalFile(false, newCentroids, new Path("centroids.txt"), true);
            fs.copyFromLocalFile(false, true, new Path("centroids.txt"), centroidPath);

            iteration++;
        }
    }
}
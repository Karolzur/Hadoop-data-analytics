package kmeanscluster;

import java.io.IOException;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.NullWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

public class KMeansReducer extends Reducer<IntWritable, Text, NullWritable, Text> {

    /**
     * The reduce method computes the average of all points belonging to the same centroid.
     * This average becomes the new centroid that will be used in the next iteration.
     *
     * @param key     The ID of the centroid.
     * @param values  An iterable collection of Text values, each representing a point assigned to a centroid.
     * @param context The output context used to emit the new centroid.
     * @throws IOException If an input or output exception occurs
     * @throws InterruptedException If the job is interrupted
     */
    @Override
    protected void reduce(IntWritable key, Iterable<Text> values, Context context) throws IOException, InterruptedException {
        double sumX = 0, sumY = 0;
        int count = 0;

        // Loop over all points assigned to this centroid and accumulate coordinates
        for (Text val : values) {
            Point p = new Point(val.toString());
            sumX += p.x;
            sumY += p.y;
            count++;
        }

        // Ensure that there was at least one point to avoid division by zero
        if (count > 0) {
            double newX = sumX / count;
            double newY = sumY / count;
            context.write(NullWritable.get(), new Text(Point.toString(newX, newY)));
        }
    }
}

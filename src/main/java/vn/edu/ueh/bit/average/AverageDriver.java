package vn.edu.ueh.bit.average;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class AverageDriver {

    public static void main(String[] args) throws Exception {

        // tạo config
        Configuration conf = new Configuration();

        // tạo job
        Job job = Job.getInstance(conf, "Average Job");

        job.setJarByClass(AverageDriver.class);

        // set class
        job.setMapperClass(AverageMapper.class);
        job.setReducerClass(AverageReducer.class);

        // kiểu dữ liệu mapper output
        job.setMapOutputKeyClass(Text.class);
        job.setMapOutputValueClass(LongWritable.class);

        // kiểu dữ liệu output cuối
        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(LongWritable.class);

        // input & output path
        FileInputFormat.addInputPath(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));

        // chạy job
        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}
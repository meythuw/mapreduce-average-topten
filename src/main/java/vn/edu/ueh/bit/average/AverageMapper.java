package vn.edu.ueh.bit.average;

import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

import java.io.IOException;

public class AverageMapper extends Mapper<Object, Text, Text, LongWritable> {

    private LongWritable outValue = new LongWritable();

    @Override
    protected void map(Object key, Text value, Context context)
            throws IOException, InterruptedException {

        String line = value.toString();
        String[] parts = line.split(" ");

        String name = parts[0];
        long number = Long.parseLong(parts[1]);

        outValue.set(number);

        context.write(new Text(name), outValue);
    }
}
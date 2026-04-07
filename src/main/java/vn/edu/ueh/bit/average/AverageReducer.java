package vn.edu.ueh.bit.average;

import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

import java.io.IOException;

public class AverageReducer extends Reducer<Text, LongWritable, Text, LongWritable> {

    private LongWritable result = new LongWritable();

    @Override
    protected void reduce(Text key, Iterable<LongWritable> values, Context context)
            throws IOException, InterruptedException {

        long sum = 0;
        long count = 0;

        // duyệt tất cả value của cùng 1 key
        for (LongWritable val : values) {
            sum += val.get();
            count++;
        }

        long avg = sum / count;
        result.set(avg);

        // ghi ra kết quả
        context.write(key, result);
    }
}
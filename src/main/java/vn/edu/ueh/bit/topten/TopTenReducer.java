package vn.edu.ueh.bit.topten;

import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;

public class TopTenReducer extends Reducer<Text, LongWritable, Text, LongWritable> {

    private TreeMap<Long, String> record = new TreeMap<>();

    @Override
    protected void reduce(Text key, Iterable<LongWritable> values, Context context)
            throws IOException, InterruptedException {

        long count = 0;

        for (LongWritable val : values) {
            count = val.get();
        }

        record.put(count, key.toString());

        if (record.size() > 10) {
            record.remove(record.firstKey());
        }
    }

    @Override
    protected void cleanup(Context context)
            throws IOException, InterruptedException {

        for (Map.Entry<Long, String> entry : record.entrySet()) {
            context.write(new Text(entry.getValue()), new LongWritable(entry.getKey()));
        }
    }
}
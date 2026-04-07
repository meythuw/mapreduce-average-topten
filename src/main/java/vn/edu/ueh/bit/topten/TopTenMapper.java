package vn.edu.ueh.bit.topten;

import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;

public class TopTenMapper extends Mapper<Object, Text, Text, LongWritable> {

    private TreeMap<Long, String> record = new TreeMap<>();

    @Override
    protected void map(Object key, Text value, Context context)
            throws IOException, InterruptedException {

        String[] parts = value.toString().split(" ");

        String name = parts[0];
        long count = Long.parseLong(parts[1]);

        record.put(count, name);

        // giữ top 10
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
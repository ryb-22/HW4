package il.ac.tau.cs.software1.riddles.fourth;
import java.util.Iterator;

public class B4 implements Iterator<String>{
	private String[] strings;
	private int k;
	private int position = 0;
    public B4(String[] strings, int k){
        this.strings = strings;
        this.k = k;
    }
    @Override
    public boolean hasNext() {
        return position < strings.length * k;
    }
    @Override
    public String next() {
        String resault = strings[position % strings.length];
        position++;
        return resault;
    }
	
}

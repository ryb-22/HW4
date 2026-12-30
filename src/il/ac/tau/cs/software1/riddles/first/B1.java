package il.ac.tau.cs.software1.riddles.first;

public class B1 extends A1 {
	@Override
    public String foo() {
        String text = new C1().foo();
        return text.substring(0, text.length() - 1);


    }
}

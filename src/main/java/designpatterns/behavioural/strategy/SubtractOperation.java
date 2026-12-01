package designpatterns.behavioural.strategy;

public class SubtractOperation implements Strategy {

	public int performOperation(int... a) {
		if(a.length == 0)
			throw new IllegalArgumentException("Subtraction needs at least one operand");
		int sub = a[0];
		for(int i=1; i<a.length; i++) {
			sub = sub - a[i];
		}
		return sub;
	}

}

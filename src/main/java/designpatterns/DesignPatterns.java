package designpatterns;

import java.util.List;
import java.util.Map;

import designpatterns.behavioural.chainofresponsibility.DocumentHandler;
import designpatterns.behavioural.chainofresponsibility.SlideshowDocumentHandler;
import designpatterns.behavioural.chainofresponsibility.SpreadsheetDocumentHandler;
import designpatterns.behavioural.chainofresponsibility.TextDocumentHandler;
import designpatterns.behavioural.command.AppendTextCommand;
import designpatterns.behavioural.command.ClearCommand;
import designpatterns.behavioural.command.CommandHistory;
import designpatterns.behavioural.command.Document;
import designpatterns.behavioural.command.ToolbarButton;
import designpatterns.behavioural.interpreter.AddExpression;
import designpatterns.behavioural.interpreter.Expression;
import designpatterns.behavioural.interpreter.ExpressionParser;
import designpatterns.behavioural.interpreter.MultiplyExpression;
import designpatterns.behavioural.interpreter.NumberExpression;
import designpatterns.behavioural.interpreter.VariableExpression;
import designpatterns.behavioural.iterator.Iterator;
import designpatterns.behavioural.iterator.LinkedList;
import designpatterns.behavioural.mediator.Button;
import designpatterns.behavioural.mediator.Fan;
import designpatterns.behavioural.mediator.Mediator;
import designpatterns.behavioural.mediator.PowerSupplier;
import designpatterns.behavioural.memento.Editor;
import designpatterns.behavioural.observer.CompanyWebsite;
import designpatterns.behavioural.observer.DevTeam;
import designpatterns.behavioural.observer.Observer;
import designpatterns.behavioural.observer.Passenger;
import designpatterns.behavioural.observer.QaTeam;
import designpatterns.behavioural.observer.Train;
import designpatterns.behavioural.observer.WebsiteStatus;
import designpatterns.behavioural.state.Parcel;
import designpatterns.behavioural.strategy.AddOperation;
import designpatterns.behavioural.strategy.Context;
import designpatterns.behavioural.strategy.MultiplyOperation;
import designpatterns.behavioural.strategy.SubtractOperation;
import designpatterns.behavioural.templatemethod.Bicycle;
import designpatterns.behavioural.templatemethod.Car;
import designpatterns.behavioural.templatemethod.Vehicle;
import designpatterns.behavioural.visitor.Computer;
import designpatterns.behavioural.visitor.ComputerPart;
import designpatterns.behavioural.visitor.ComputerPartDisplayVisitor;
import designpatterns.creational.singleton.SalaryAccount;

public class DesignPatterns {
	public static void visitorPattern() {
		ComputerPart computer = new Computer();
	    computer.accept(new ComputerPartDisplayVisitor());
	}
	
	private static void createSalaryAccount() {
		SalaryAccount salAcc = SalaryAccount.getInstance();
		salAcc.setAccountNumber(2351123);
		salAcc.setBankName("Canara Bank");
		salAcc.setAccountBalance(230000);
	}
	
	public static void singletonPattern() {
		createSalaryAccount();
		System.out.println(SalaryAccount.getInstance());
	}
	
	public static void templatePattern() {
		Vehicle car = new Car();
		car.startVehicle();
		Vehicle cycle = new Bicycle();
		cycle.startVehicle();
	}
	
	public static void strategyPattern() {
		Context context = new Context(new AddOperation());
		System.out.println(context.performOperation(4,5));
		
		context = new Context(new SubtractOperation());
		System.out.println(context.performOperation(10,4,2));
		
		context = new Context(new MultiplyOperation());
		System.out.println(context.performOperation(6,5,4,3,2));
	}
	
	public static void statePattern() {
		Parcel laptop = new Parcel();
		System.out.println("Thanks for ordering a new laptop");
		laptop.printStatus();
		laptop.nextState();
		laptop.printStatus();
		laptop.nextState();
		laptop.printStatus();
		laptop.nextState();
	}
	
	public static void observerPattern() {
		Passenger barryAllen = new Passenger("Barry Allen", "Korattur", "Chennai Central");
		Passenger robertMartin = new Passenger("Robert Martin", "Avadi", "Basin bridge");
		
		Train pattabiramSuburban = new Train(List.of("Pattabiram", "Avadi", "Ambattur", "Korattur", "Perambur", "Basin bridge", "Chennai Central"));
		
		pattabiramSuburban.registerObserver(barryAllen);
		pattabiramSuburban.registerObserver(robertMartin);
		
		pattabiramSuburban.depart();
		pattabiramSuburban.nextStation();
		pattabiramSuburban.nextStation();
		pattabiramSuburban.nextStation();
		pattabiramSuburban.nextStation();
		pattabiramSuburban.nextStation();
		pattabiramSuburban.nextStation();
		pattabiramSuburban.nextStation();
	}
	
	public static void mementoPattern() {
		Editor editor = new Editor();
		editor.write("Hello");
		editor.write("Hello, World");
		editor.write("Hello, World!!!");
		System.out.println("Current: " + editor.getContent());
		
		editor.undo();
		System.out.println("Current: " + editor.getContent());
		
		editor.undo();
		System.out.println("Current: " + editor.getContent());
	}
	
	public static void websiteObserverPattern() {
		CompanyWebsite gartnerWebsite = new CompanyWebsite();
		
		Observer devTeam = new DevTeam();
		Observer qaTeam = new QaTeam();
		
		gartnerWebsite.subscribe(devTeam);
		gartnerWebsite.subscribe(qaTeam);
		
		System.out.println("WEBSITE STATE: Created new Website for Gartner and deploying the changes");
		gartnerWebsite.setStatus(WebsiteStatus.DEPLOYMENT_IN_PROGRESS);
		
		System.out.println("\nWEBSITE STATE: Gartner website is now live");
		gartnerWebsite.setStatus(WebsiteStatus.UP);
		
		System.err.println("\nWEBSITE STATE: Huge surge in number of user requests, unable to cope up. Server going down");
		gartnerWebsite.setStatus(WebsiteStatus.DOWN);
		
		System.out.println("\nWEBSITE STATE: Fixing the issue and re-deploying changes");
		gartnerWebsite.setStatus(WebsiteStatus.DEPLOYMENT_IN_PROGRESS);		
		
		System.out.println("WEBSITE STATE: The build was succussful");
		gartnerWebsite.setStatus(WebsiteStatus.UP);
	}
	
	public static void mediatorPattern() {
		Button button = new Button();
        Fan fan = new Fan();
        PowerSupplier powerSupplier = new PowerSupplier();
        
        Mediator mediator = new Mediator(button, fan, powerSupplier);
        
        button.setMediator(mediator);
        fan.setMediator(mediator);
        
        button.press();
        button.press();
  }
	
	public static void iteratorPattern() {
		LinkedList<String> list = new LinkedList<>();
		
		list.add("India");
		list.add("Brazil");
		list.add("South Korea");
		
		Iterator<String> it1 = list.getIterator();
		
		while(it1.hasNext()) {
			System.out.println(it1.next());
		}
		
		list.pop();
		
		Iterator<String> it2 = list.getIterator();
		
		while(it2.hasNext()) {
			System.out.println(it2.next());
		}
	}
	
	public static void interpreterPattern() {
		Expression expression = new MultiplyExpression(
				new AddExpression(new VariableExpression("x"), new NumberExpression(2)),
				new VariableExpression("y"));
		System.out.println(expression + " with x=3, y=4 = " + expression.interpret(Map.of("x", 3, "y", 4)));
		
		Expression parsed = ExpressionParser.parse("price qty * discount -");
		System.out.println(parsed + " with price=25, qty=4, discount=10 = "
				+ parsed.interpret(Map.of("price", 25, "qty", 4, "discount", 10)));
	}
	
	public static void commandPattern() {
		Document letter = new Document();
		CommandHistory history = new CommandHistory();
		
		ToolbarButton greet = new ToolbarButton("Insert greeting", new AppendTextCommand(letter, "Dear team, "), history);
		ToolbarButton sign = new ToolbarButton("Insert signature", new AppendTextCommand(letter, "Regards"), history);
		ToolbarButton clear = new ToolbarButton("Clear", new ClearCommand(letter), history);
		
		greet.click();
		sign.click();
		System.out.println("Document: " + letter.getContent());
		
		clear.click();
		System.out.println("Document: " + letter.getContent());
		
		history.undo();
		System.out.println("After undo: " + letter.getContent());
		history.undo();
		System.out.println("After undo: " + letter.getContent());
	}
	
	public static void chainOfResponsibilityPattern() {
		DocumentHandler documentHandler = new SlideshowDocumentHandler(new SpreadsheetDocumentHandler(new TextDocumentHandler(null)));
		
		documentHandler.openDocument("budget.v2.xlsx");
		documentHandler.openDocument("notes.txt");
		documentHandler.openDocument("README");
	}
}

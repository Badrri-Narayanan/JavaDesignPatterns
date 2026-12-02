package designpatterns;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;

import designpatterns.behavioural.chainofresponsibility.ChainOfResponsibilityDemo;
import designpatterns.behavioural.command.CommandDemo;
import designpatterns.behavioural.interpreter.InterpreterDemo;
import designpatterns.behavioural.iterator.IteratorDemo;
import designpatterns.behavioural.mediator.MediatorDemo;
import designpatterns.behavioural.memento.MementoDemo;
import designpatterns.behavioural.observer.train.TrainObserverDemo;
import designpatterns.behavioural.observer.website.WebsiteObserverDemo;
import designpatterns.behavioural.state.StateDemo;
import designpatterns.behavioural.strategy.StrategyDemo;
import designpatterns.behavioural.templatemethod.TemplateMethodDemo;
import designpatterns.behavioural.visitor.VisitorDemo;
import designpatterns.creational.abstractfactory.AbstractFactoryDemo;
import designpatterns.creational.builder.BuilderDemo;
import designpatterns.creational.factorymethod.FactoryMethodDemo;
import designpatterns.creational.prototype.PrototypeDemo;
import designpatterns.creational.singleton.SingletonDemo;
import designpatterns.structural.adapter.AdapterDemo;
import designpatterns.structural.bridge.BridgeDemo;
import designpatterns.structural.composite.CompositeDemo;
import designpatterns.structural.decorator.DecoratorDemo;
import designpatterns.structural.facade.FacadeDemo;
import designpatterns.structural.flyweight.FlyweightDemo;
import designpatterns.structural.proxy.ProxyDemo;

public final class App {
	private static final Map<String, Consumer<String[]>> DEMOS = new LinkedHashMap<>();

	static {
		DEMOS.put("abstract-factory", AbstractFactoryDemo::main);
		DEMOS.put("builder", BuilderDemo::main);
		DEMOS.put("factory-method", FactoryMethodDemo::main);
		DEMOS.put("prototype", PrototypeDemo::main);
		DEMOS.put("singleton", SingletonDemo::main);
		DEMOS.put("adapter", AdapterDemo::main);
		DEMOS.put("bridge", BridgeDemo::main);
		DEMOS.put("composite", CompositeDemo::main);
		DEMOS.put("decorator", DecoratorDemo::main);
		DEMOS.put("facade", FacadeDemo::main);
		DEMOS.put("flyweight", FlyweightDemo::main);
		DEMOS.put("proxy", ProxyDemo::main);
		DEMOS.put("chain-of-responsibility", ChainOfResponsibilityDemo::main);
		DEMOS.put("command", CommandDemo::main);
		DEMOS.put("interpreter", InterpreterDemo::main);
		DEMOS.put("iterator", IteratorDemo::main);
		DEMOS.put("mediator", MediatorDemo::main);
		DEMOS.put("memento", MementoDemo::main);
		DEMOS.put("observer-train", TrainObserverDemo::main);
		DEMOS.put("observer-website", WebsiteObserverDemo::main);
		DEMOS.put("state", StateDemo::main);
		DEMOS.put("strategy", StrategyDemo::main);
		DEMOS.put("template-method", TemplateMethodDemo::main);
		DEMOS.put("visitor", VisitorDemo::main);
	}

	private App() {
	}

	public static void main(String[] args) {
		if(args.length == 0) {
			DEMOS.forEach(App::run);
			return;
		}
		for(String name : args) {
			if(DEMOS.containsKey(name)) {
				run(name, DEMOS.get(name));
			} else {
				System.out.println("Unknown pattern '" + name + "'. Available: " + String.join(", ", DEMOS.keySet()));
			}
		}
	}

	private static void run(String name, Consumer<String[]> demo) {
		System.out.println("\n===== " + name + " =====");
		demo.accept(new String[0]);
	}
}

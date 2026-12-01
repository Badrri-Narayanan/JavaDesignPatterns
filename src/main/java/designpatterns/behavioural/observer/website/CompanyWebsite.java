package designpatterns.behavioural.observer.website;

import java.util.ArrayList;
import java.util.List;

public class CompanyWebsite {
	private List<WebsiteObserver> observers;
	
	private WebsiteStatus status;
	
	public CompanyWebsite() {
		this.observers = new ArrayList<WebsiteObserver>();
		this.status = WebsiteStatus.DOWN;
	}
	
	public void subscribe(WebsiteObserver observer) {
		this.observers.add(observer);
	}
	
	public void unsubscribe(WebsiteObserver observer) {
		this.observers.remove(observer);
	}
	
	public void setStatus(WebsiteStatus status) {
		this.status = status;
		notifyChangeToAll();
	}

	private void notifyChangeToAll() {
		for(WebsiteObserver observer : this.observers) {
			observer.notifyChange(this.status);
		}
	}
}

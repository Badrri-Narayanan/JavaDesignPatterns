package designpatterns.behavioural.observer.website;

public final class WebsiteObserverDemo {

	private WebsiteObserverDemo() {
	}

	public static void main(String[] args) {
		CompanyWebsite website = new CompanyWebsite();
		website.subscribe(new DevTeam());
		website.subscribe(new QaTeam());

		System.out.println("WEBSITE STATE: Created the company website and deploying the changes");
		website.setStatus(WebsiteStatus.DEPLOYMENT_IN_PROGRESS);

		System.out.println("\nWEBSITE STATE: The website is now live");
		website.setStatus(WebsiteStatus.UP);

		System.out.println("\nWEBSITE STATE: Huge surge in user requests, unable to cope. Server going down");
		website.setStatus(WebsiteStatus.DOWN);

		System.out.println("\nWEBSITE STATE: Fixing the issue and re-deploying changes");
		website.setStatus(WebsiteStatus.DEPLOYMENT_IN_PROGRESS);

		System.out.println("\nWEBSITE STATE: The build was successful");
		website.setStatus(WebsiteStatus.UP);
	}
}

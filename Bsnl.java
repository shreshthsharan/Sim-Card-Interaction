package SimCardInteraction;
import java.util.Random;

public class Bsnl implements SimCard {
	@Override
	public long gettingPhoneNumber() {
		 Random r = new Random();
	       long phoneNum = r.nextLong(6000000000L, 9999999999L);
	       return phoneNum;
	}
	@Override
	public void  networkProvider() {
		System.out.println("Network Provider IS : Bsnl");
	}
	@Override
	public void activation() {
		System.out.println("Sim is  Activated");
	}
	@Override
	public void deActivation() {
		System.out.println("Jio is Deactivated");
	}
}

package SimCardInteraction;

public class Phone implements MobilePhone {
	private SimCard sim;
	@Override
	public void insertSim(SimCard sim) {
		if(this.sim==null) {
			this.sim=sim;
			
			System.out.println("\nSim is inserted....");
			sim.activation();
			System.out.println("Your Phone no :-"+sim.gettingPhoneNumber());
			
		}
		else {
			System.out.println("Sim is not avilable");
		}
		
	}

	@Override
	public void removeSim() {
		if(this.sim!=sim) {
			sim.deActivation();
			this.sim=null;
			System.out.println("Sim is removed...");
		}
		else {
			System.out.println("Sim slot is Empty\n");
		}
		
	}

	@Override
	public void makecall(long phoneNum) {
		if(this.sim!=null) {
			sim.networkProvider();
			System.out.println("You are calling to :" +phoneNum);
		}
		else {
			System.out.println("Sim Card not found....");
		}
		
	}

	@Override
	public void sendMsg(long phoneNum, String text) {
		if(this.sim!=null) {
			//sim.networkProvider();
			System.out.println("massege Send "+text+" is to "+phoneNum);
		}
		
	
	else {
		System.out.println("Sim Card not found....");
	}
	}

}

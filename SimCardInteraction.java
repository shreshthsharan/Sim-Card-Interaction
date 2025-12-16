package SimCardInteraction;

public class SimCardInteraction {

	public static void main(String[] args) {
		Jio jio = new Jio();
		Airtel airtel=new Airtel();
		Bsnl bsnl = new Bsnl();
		Phone phone1=new Phone();
		Phone phone2=new Phone();
		Phone phone3=new Phone();
		phone1.insertSim(jio);
		phone1.makecall(620044752l);
		phone1.sendMsg(6200552356l, "Good morning");
		phone1.removeSim();
		
		
		phone2.insertSim(airtel);
		phone2.makecall(620044752l);
		phone2.sendMsg(6200552356l, "Good morning");
		phone2.removeSim();

		
		
		phone3.insertSim(bsnl);
		phone3.makecall(620044752l);
		phone3.sendMsg(6200552356l, "Good morning");
		phone3.removeSim();


	}

}

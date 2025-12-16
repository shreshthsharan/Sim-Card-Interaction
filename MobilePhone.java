package SimCardInteraction;


public interface MobilePhone {
	
	public void insertSim(SimCard sim);
	public void removeSim();
	public void makecall(long phoneNum);
	public void sendMsg(long phoneNum,String text);

}

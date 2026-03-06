public class Money {

	public double money;
	public boolean first_run;
	
	public Money(double money){
		this.money = money;
	}
	
	public double getMoney(){
		if (first_run==false){
			money = 100;
			first_run=true;
		}
		return money;
	}
	public void setMoney(double money){
		this.money = money;
	}
}
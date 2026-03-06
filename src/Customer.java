
public class Customer {

	public int custId[];
	public int custWait[];
	public int custOrder[];
	public int custTotal;
	
	//parameterized constructor
	public Customer(int[] custId, int[] custWait, int[] custOrder){
		this.custId = custId;
		this.custWait = custWait;
		this.custOrder = custOrder;
	}

	//getters and setters
	public int getCustTotal(){
		return custTotal;
	}
	public void setCustTotal(int newCustomer){
		this.custTotal += newCustomer;
	}
	public void setCustTotalComplete(int custTotal){
		this.custTotal = custTotal;
	}
	
	public int getCustId(int CustNum){
		return custId[CustNum];
	}
	
	public int getWait(int CustNum){
		return custWait[CustNum];
	}
	
	public int getOrder(int CustNum){
		return custOrder[CustNum];
	}

	public void setNewCust(int newCustId, int newCustWait, int newCustOrder, int comboIndex){
		boolean match=false;
		for (int i=0; i<custId.length; i++){
			if (custId[i]==(newCustId)){
				match=true;
			}
		}
		if (match==false){
			custId[comboIndex]=newCustId;
			custWait[comboIndex]=newCustWait;
			custOrder[comboIndex]=newCustOrder;
		}
	}
	
	public void setDeleteCust(int comboIndex){
		custId[comboIndex]=0;
		custWait[comboIndex]=0;
		custOrder[comboIndex]=0;
	}
	
}

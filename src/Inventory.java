
public class Inventory {

	public int invId[];
	public int invPrice[];
	public String invName[];
	public int invSellPrice[];
	public int invAmt[];
	public int invBuyPrice[];
	
	public Inventory(int[] invId, int[] invPrice, String[] invName, int[] invSellPrice, int[] invAmt, int[] invBuyPrice){
		this.invId = invId;
		this.invPrice = invPrice;
		this.invName = invName;
		this.invSellPrice = invSellPrice;
		this.invAmt = invAmt;
		this.invBuyPrice = invBuyPrice;
	}
	
	public int getInvId(int InvNumber){
		return invId[InvNumber];
	}
	
	public int getInvPrice(int InvNumber){
		return invPrice[InvNumber];
	}
	
	public String getInvName(int InvNumber){
		return invName[InvNumber];
	}
	
	public int getInvSellPrice(int InvNumber){
		return invSellPrice[InvNumber];
	}
	
	public int getInvAmt(int InvNumber){
		return invAmt[InvNumber];
	}
	
	public int getInvBuyPrice(int InvNumber){
		return invBuyPrice[InvNumber];
	}
	
	public void setNewInv(int newInvId, int newInvPrice, String newInvName, int newInvSellPrice, int newInvAmt, int newInvBuyPrice, int comboIndex){
		boolean match=false;
		for (int i=0; i<invId.length; i++){
			if (invId[i]==(newInvId)){
				match=true;
			}
		}
		if (match==false){
			invId[comboIndex]=newInvId;
			invPrice[comboIndex]=newInvPrice;
			invName[comboIndex]=newInvName;
			invSellPrice[comboIndex]=newInvSellPrice;
			invAmt[comboIndex]=newInvAmt;
			invBuyPrice[comboIndex]=newInvBuyPrice;
		}
	}
	public void setSellInv(int comboIndex){
		invId[comboIndex]=0;
		invPrice[comboIndex]=0;
		invName[comboIndex]=null;
		invSellPrice[comboIndex]=0;
		invAmt[comboIndex]=0;
		invBuyPrice[comboIndex]=0;
	}
	public void setSellInvItem(int comboIndex){
		invAmt[comboIndex]-=1;
	}
	
}

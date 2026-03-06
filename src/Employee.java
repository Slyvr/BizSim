public class Employee {

	public int empId[];
	public int empWage[];
	public String empName[];
	public int empSpeed[];
	public int empAmt[];
	public int empTotal;
		
	//parameterized constructor
	public Employee(int[] empId, int[] empWage, String[] empName, int[] empSpeed, int[] empAmt){
		this.empId = empId;
		this.empWage = empWage;
		this.empName = empName;
		this.empSpeed = empSpeed;
		this.empAmt = empAmt;
	}
	
	//getters and setters
	public int getEmpId(int empNumber){
		return empId[empNumber];
	}
	
	public int getEmpSpeed(int empNumber){
		return empSpeed[empNumber];
	}
	
	public int getEmpWage(int empNumber){
		return empWage[empNumber];
	}
	
	public int getEmpAmt(int empNumber){
		return empAmt[empNumber];
	}
	
	public String getEmpName(int empNumber){
		return empName[empNumber];
	}
	
	public void setEmpTotal(int empTotal){
		this.empTotal = empTotal;
	}
	
	public int getEmpTotal(){
		return empTotal;
	}

	
	public void setNewEmp(int newEmpId, int newEmpWage, String newEmpName, int newEmpSpeed, int newEmpAmt, int comboIndex){
		boolean match=false;
		for (int i=0; i<empId.length; i++){
			if (empId[i]==(newEmpId)){
				match=true;
			}
		}
		if (match==false){
			empId[comboIndex]=newEmpId;
			empWage[comboIndex]=newEmpWage;
			empName[comboIndex]=newEmpName;
			empSpeed[comboIndex]=newEmpSpeed;
			empAmt[comboIndex]=newEmpAmt;
		}
	}
	
	public void setFireEmp(int comboIndex){
		empId[comboIndex]=0;
		empWage[comboIndex]=0;
		empName[comboIndex]=null;
		empSpeed[comboIndex]=0;
		empAmt[comboIndex]=0;
	}
	public void setFireEmpOne(int comboIndex){
		empAmt[comboIndex]-=1;
	}
}

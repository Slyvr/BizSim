/* Created by Slyvr
 * Aka Matt Schrum
 * 2/26/2011
 * Business Simulator (BizSim)
 */

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

import javax.swing.*;
import javax.swing.border.TitledBorder;

public class Main extends JFrame {

	private static final long serialVersionUID = 1L;
	
//right panel
	TitledBorder rightBorder = new TitledBorder("RIGHTPAN");
	TitledBorder leftBorder = new TitledBorder("LEFTPAN");
	
	TitledBorder border1 = new TitledBorder("Main Menu");
	TitledBorder border2 = new TitledBorder("Daily Processes");
	JButton btnMain = new JButton("Main Menu");
	JButton btnInv = new JButton("Inventory Menu");
	JButton btnEmp = new JButton("Employee Menu");
	JButton btn1 = new JButton("Save");
	JButton btn2 = new JButton("Load");
	JLabel lblBlank = new JLabel(" ");
	JComboBox combo = new JComboBox();
	JTextArea txtSide = new JTextArea();
	JPanel rightPanel = new JPanel(new BorderLayout());
	JPanel righttopPanel = new JPanel(new GridBagLayout());
	JPanel rightlowPanel = new JPanel(new GridBagLayout());
	
//left panel
	JTextArea txtMain = new JTextArea();
	JTextField txtMoney = new JFormattedTextField(500);
	JButton btnStart = new JButton("Start Day");
	JPanel leftPanel = new JPanel(new BorderLayout());
	JPanel topPanel = new JPanel(new GridBagLayout());
	JPanel lowPanel = new JPanel(new GridBagLayout());
	JLabel lblMoney = new JLabel("$");
	
	int random=1, MaxCustNum=6, MaxCustWait=10, dayNum=0, totalPaitience=0, totalSpeed=0;
	int empSpeed1=50, empSpeed2=30, empSpeed3=10;
	int random2=1, random3=1, random4=1, random5=1;
	Random rand = new Random();
	
	
//BOTH PANELS
	JPanel mainPanel = new JPanel(new BorderLayout());
	
	String[] combolist;
	String text = txtSide.getText();
	private double wallet=500, walletgoal1=300, walletgoal2=300;
	private double sellPercent=.9, buyPercent=.5;
	private String EmpText="", InvText="", MainText="";
	private String emp1="Intern", emp2="Employee", emp3="Expert";
	private String inv1="Office Supply", inv2="Kid's Toy", inv3="Computer Monitor";
	
	final int[] EmpId=new int[50], EmpWage=new int[50], EmpSpeed=new int[50], EmpAmt=new int[50],
				InvId=new int[50], InvPrice=new int[50], InvSellPrice=new int[50], InvAmt=new int[50], InvBuyPrice=new int[50],
				CustId=new int[50], CustWait=new int[50], CustOrder=new int[50];
	final String[] EmpName=new String[50], InvName=new String[50];
	
	Time time = new Time(0);
	Money money = new Money(500);
	Employee employee = new Employee(EmpId, EmpWage, EmpName, EmpSpeed, EmpAmt);
	Inventory inventory = new Inventory(InvId, InvPrice, InvName, InvSellPrice, InvAmt, InvBuyPrice);
	Customer customer = new Customer(CustId,CustWait,CustOrder);
	
	String directory="\\BizSim\\";
	boolean success = new File(directory).mkdir();
	
	public Main(){
		
	//right panel
		btnMain.setPreferredSize(new Dimension(124, 20));
		btnEmp.setPreferredSize(new Dimension(124, 20));
		btnInv.setPreferredSize(new Dimension(124, 20));
		btn1.setPreferredSize(new Dimension(100, 20));
		btn2.setPreferredSize(new Dimension(100, 20));
		lblBlank.setPreferredSize(new Dimension(30, 30));
		txtSide.setPreferredSize(new Dimension(280, 320));
		txtSide.setBorder(border1);
		txtSide.setWrapStyleWord(true);
		txtSide.setLineWrap(true);
		txtSide.setEditable(true);
		MainText();
		txtSide.setText(MainText);
		
		combo.addItem("Save File 1");
		combo.addItem("Save File 2");
		combo.addItem("Save File 3");

		addMain();
		addInv();
		addEmp();
		addCombo();
		addBlank();
		addBtn1();
		addBtn2();
		addTextArea();
		
		JScrollPane jScrollPane2 = new JScrollPane(txtSide);
	    jScrollPane2.setPreferredSize(new Dimension(280, 320));
	    rightlowPanel.add(jScrollPane2);
	      
	    rightPanel.add(righttopPanel, BorderLayout.NORTH);
		rightPanel.add(rightlowPanel, BorderLayout.CENTER);
		
		btnMain.addActionListener (
		         new ActionListener() {
		            public void actionPerformed(ActionEvent e) {
		        		border1 = new TitledBorder("Main Menu");
		        		txtSide.setBorder(border1);
		        		btn1.setText("Save");
		        		btn2.setText("Load");
		        		combo.removeAllItems();
		        		combo.addItem("Save File 1");
		        		combo.addItem("Save File 2");
		        		combo.addItem("Save File 3");
		        		MainText();
		        		txtSide.setText(MainText);
		            }
		         }
		);
     
	    btnEmp.addActionListener (
		         new ActionListener() {
		            public void actionPerformed(ActionEvent e) {
		        		border1 = new TitledBorder("Employee Menu");
		        		txtSide.setBorder(border1);
		        		btn1.setText("Hire");
		        		btn2.setText("Fire");
		        		combo.removeAllItems();
		        		combo.addItem(emp1+" $10 per day");
		        		combo.addItem(emp2+" $30 per day");
		        		combo.addItem(emp3+" $50 per day");
		        		txtSide.setText(EmpText);
		            }
		         }
		);
		
	    btnInv.addActionListener (
		         new ActionListener() {
		            public void actionPerformed(ActionEvent e) {
		        		border1 = new TitledBorder("Inventory Menu");
		        		txtSide.setBorder(border1);
		        		btn1.setText("Buy");
		        		btn2.setText("Sell");
		        		combo.removeAllItems();
		        		combo.addItem(inv1+" $50");
		        		combo.addItem(inv2+" $30");
		        		combo.addItem(inv3+" $100");
		        		txtSide.setText(InvText);
		            }
		         }
		);
	    
	    btn1.addActionListener (
		         new ActionListener() {
		            public void actionPerformed(ActionEvent e) {
		        		
		            	int comboIndex = (int)combo.getSelectedIndex();
	        			boolean invalid=false;
	        			String output="";
	        			wallet = Double.parseDouble(txtMoney.getText());
		            	
		            	if (btn1.getText().equals("Hire")){
		            		HireEmp(comboIndex);
		        			if (wallet < EmpWage[comboIndex]){
		        				output="Not enough money";
		        				invalid=true;
		        				EmpId[comboIndex]=0;
	        					EmpName[comboIndex]="";
	        					EmpWage[comboIndex]=0;
	        					EmpSpeed[comboIndex]=0;
	        					EmpAmt[comboIndex]=0;
		        			}
		        			else {
		        				wallet -= EmpWage[comboIndex];
		        				txtMoney.setText(""+wallet);
		        			}
		        			if (invalid==false){
		        				output=(EmpName[comboIndex] +
		        								" was hired for: $"+ 
		        								EmpWage[comboIndex]+
		        								" per day.");
		        				//add new employee to Employee class
		        				employee.setNewEmp(EmpId[comboIndex],
		        									EmpWage[comboIndex],
		        									EmpName[comboIndex],
		        									EmpSpeed[comboIndex],
		        									EmpAmt[comboIndex],
		        									comboIndex);
		        				
		        			}
		        			JOptionPane.showMessageDialog(null, output);
		        			UpdateEmpDisplay();
		        		}//end if Hire
		        		
		            	
		        		else if (btn1.getText().equals("Buy")){
		        			try{
		        				BuyInvItem(comboIndex);
		        			}
		        			catch(ArrayIndexOutOfBoundsException f1){
		        				output="Max item amount has been purchased.";
		        			}
		        			if (wallet < InvPrice[comboIndex]){
		        				invalid=true;
		        				InvId[comboIndex]=0;
		        				InvPrice[comboIndex]=0;
		        				InvName[comboIndex]="";
		        				InvSellPrice[comboIndex]=0;
		        				InvAmt[comboIndex]=0;
			        			InvBuyPrice[comboIndex]=0;
		        				output="Not enough money";
		        			}
		        			else{
		        				wallet -= InvPrice[comboIndex];
		        			}
		        			if (invalid==false){
		        				output=(InvName[comboIndex] +
		        								" was bought for: $"+ 
		        								InvPrice[comboIndex]+
		        								".");
		        				//add new inventory item
		        				inventory.setNewInv(InvId[comboIndex],
		        									InvPrice[comboIndex],
		        									InvName[comboIndex],
		        									InvSellPrice[comboIndex],
		        									InvAmt[comboIndex],
		        									InvBuyPrice[comboIndex],
		        									comboIndex);
		        			}
		        			JOptionPane.showMessageDialog(null, output);
		        			if (invalid==false){
		        				//Display inventory items
		        				UpdateInvDisplay();
		        				txtMoney.setText(""+wallet);
		        			}
		        			
		        		}//end if Buy
		            	
		            	
		            	//Save button
		            	if (btn1.getText().equals("Save")){
		            		String filename=directory+"savefile1.txt";
		            		
		            		if (comboIndex==0){
		            			filename=directory+"savefile1.txt";
		            		}
		            		if (comboIndex==1){
		            			filename=directory+"savefile2.txt";
		            		}
		            		if (comboIndex==2){
		            			filename=directory+"savefile3.txt";
		            		}
		            		
		            		if (success=true){
		            		FileWriter outFile;
							try {
								outFile = new FileWriter(filename);
								PrintWriter out = new PrintWriter(outFile);
							
	            			
			            		String emptext="", invtext="", moneytext="", daytext="", custtext="";
			            		daytext = "Days: "+dayNum;
			            		moneytext="Money: $"+wallet;
			            		custtext="Customer Total: "+customer.getCustTotal();
			            		out.println(daytext);
			            		out.println(moneytext);
			            		out.println(custtext);
			            		for (int i=0; i<3; i++){
			            			if (InvId[i]!=0){
			            				int amtcountdown=InvAmt[i];
			            				invtext="Inventory Id: "+InvId[i];
			            				while (amtcountdown>0){
			            					out.println(invtext);
			            					amtcountdown--;
			            				}
			            			}
			            		}//end inv for loop
			            		for (int i=0; i<3; i++){
			            			if (EmpId[i]!=0){
			            				int amtcountdown2=EmpAmt[i];
			            				emptext="Employee Id: "+EmpId[i];
			            				while (amtcountdown2>0){
			            					out.println(emptext);
			            					amtcountdown2--;
			            				}
			            			}
			            		}
			            			out.close();
				            		JOptionPane.showMessageDialog(null, "Saved file");
		            		}//end try
							catch (IOException d){
		            		d.printStackTrace();
		            		JOptionPane.showMessageDialog(null, "Save failed");
		            		}
		            		}
		            		else {
		            			JOptionPane.showMessageDialog(null, "Failed to create directory");
		            		}
		            	}
		        		money.setMoney(wallet);
		        		comboIndex=0;
		            }
		         }
		);
	    
	    btn2.addActionListener (
		         new ActionListener() {
		            public void actionPerformed(ActionEvent e) {
		            	wallet = Double.parseDouble(txtMoney.getText());
		            	int comboIndex = (int)combo.getSelectedIndex();
		            	if (btn2.getText().equals("Fire")){
		        			boolean invalid=false;
		        			String output="";
		        			
		        			if (EmpAmt[comboIndex]==0){
	        					invalid=true;
	        				}
		        			else{
		        				employee.setFireEmpOne(comboIndex);
		        			}
		        			if (invalid==false) output="Fired Employee";
		        			else output="Could not fire an "+EmpName[comboIndex];
		        			
		        			if (EmpAmt[comboIndex]==0){
        						employee.setFireEmp(comboIndex);
        					}
		        			
		        			JOptionPane.showMessageDialog(null, output);
		        			
		        			//Display for Employee Array
			        		UpdateEmpDisplay();
		        				
		        				
		        		}//end if Fire
		            	else if (btn2.getText().equals("Sell")){
		        			boolean invalid=false;
		        			String output;

		        				if (InvAmt[comboIndex]==0){
		        					invalid=true;
		        				}
		        				else {
		        					wallet += InvSellPrice[comboIndex];
		        					inventory.setSellInvItem(comboIndex);
		        				}
		        				if (invalid==false){
		        					output="Item Sold for $"+InvSellPrice[comboIndex];
		        				}
		        				else output="Item not in stock";
		        				
		        				if (InvAmt[comboIndex]==0){
	        						inventory.setSellInv(comboIndex);
	        					}

		        				JOptionPane.showMessageDialog(null, output);

		        				//Display inventory items
		        				UpdateInvDisplay();
		        		}//end if Sell
		            	
		            	//Load button
		            	if (btn2.getText().equals("Load")){
		            		int id=0;
		            		String filename=directory+"savefile1.txt";
		            		if (comboIndex==0){
		            			filename=directory+"savefile1.txt";
		            		}
		            		if (comboIndex==1){
		            			filename=directory+"savefile2.txt";
		            		}
		            		if (comboIndex==2){
		            			filename=directory+"savefile3.txt";
		            		}
		            		File file = new File(filename);
		            		BufferedReader reader = null;
		            		
		            		try {
		            			reader = new BufferedReader(new FileReader(file));
		            			String text = null;
		            		
		            			while ((text = reader.readLine()) != null) {
		            				if (text.contains("Days: ")){
		            					text=text.replace("Days: ", "");
		            					dayNum=Integer.parseInt(text);
		            				}
		            				if (text.contains("Money: $")){
		            					text=text.replace("Money: $", "");
		            					wallet=Double.parseDouble(text);
		            				}
		            				if (text.contains("Customer Total: ")){
		            					text=text.replace("Customer Total: ", "");
		            					customer.setCustTotalComplete(Integer.parseInt(text));
		            				}
		            				if (text.contains("Inventory Id: ")){
		            					text=text.replace("Inventory Id: ", "");
		            					id=Integer.parseInt(text)-1;
		            					BuyInvItem(id);
		            					inventory.setNewInv(InvId[id],
	        									InvPrice[id],
	        									InvName[id],
	        									InvSellPrice[id],
	        									InvAmt[id],
	        									InvBuyPrice[id], id);
		            				}
		            				if (text.contains("Employee Id: ")){
		            					text=text.replace("Employee Id: ", "");
		            					id=Integer.parseInt(text)-1;
		            					HireEmp(id);
		            					employee.setNewEmp(EmpId[id],
	        									EmpWage[id],
	        									EmpName[id],
	        									EmpSpeed[id],
	        									EmpAmt[id], id);
		            				}
		            			}//end while
		            			MainText();
		            			UpdateEmpDisplay();
		            			UpdateInvDisplay();
		            			txtSide.setText(MainText);
		            			JOptionPane.showMessageDialog(null, "File loaded successfully");
		            		}//end try
		            		catch (FileNotFoundException f) {
		            			f.printStackTrace();
		            			JOptionPane.showMessageDialog(null, "Save file not found");
		            		}
		            		catch (IOException f) {
		            			f.printStackTrace();
		            			JOptionPane.showMessageDialog(null, "There was an error loading the file");
		            		}
		            		catch (NullPointerException f){
		            			
		            		}
		            		finally {
		            			try {
		            				if (reader != null) {
		            					reader.close();
		            				}
		            			} catch (IOException f) {
		            				f.printStackTrace();
		            			}
		            		}
		            	}
		            	money.setMoney(wallet);
		            	txtMoney.setText(""+wallet);
		            }
		         }
		);
		
		
		
		
		
	//left panel
		txtMoney.setPreferredSize(new Dimension(120,20));
		txtMoney.setFocusable(true);
		btnStart.setPreferredSize(new Dimension(120,20));
		lblBlank.setPreferredSize(new Dimension(0,10));
		lblMoney.setPreferredSize(new Dimension(8,20));
		txtMoney.setEditable(false);
		txtMain.setEditable(true);
		txtMain.setBorder(border2);
		txtMain.setWrapStyleWord(true);
		txtMain.setLineWrap(true);
		Font font = new Font("San Serif", Font.PLAIN, 10);
		txtMain.setFont(font);
		
		GridBagConstraints c = new GridBagConstraints();
	    
	      c.gridx=0;
	      c.gridy=1;
	      c.gridwidth=1;
	      c.weightx=0;
	      c.weighty=1;
	      c.fill = GridBagConstraints.NONE;
	      topPanel.add(btnStart,c);
	      
	      c.gridx=1;
	      c.gridy=1;
	      c.gridwidth=1;
	      c.weightx=0;
	      c.weighty=1;
	      c.fill = GridBagConstraints.NONE;
	      topPanel.add(lblMoney,c);
		
	      c.gridx=1;
	      c.gridy=1;
	      c.gridwidth=2;
	      c.weightx=1;
	      c.weighty=1;
	      c.fill = GridBagConstraints.NONE;
	      topPanel.add(txtMoney,c);
	      
	      c.gridx=0;
	      c.gridy=2;
	      c.gridwidth=2;
	      c.weightx=1;
	      c.weighty=2;
	      c.fill = GridBagConstraints.NONE;
	      topPanel.add(lblBlank,c);
	      
	      c.gridx=0;
	      c.gridy=3;
	      c.gridwidth=3;
	      c.weightx=1;
	      c.weighty=1;
	      c.fill = GridBagConstraints.BOTH;
	      lowPanel.add(txtMain,c);

	      JScrollPane jScrollPane = new JScrollPane(txtMain);
	      jScrollPane.setPreferredSize(new Dimension(280,430));
	      lowPanel.add(jScrollPane);
	      
	      leftPanel.add(topPanel, BorderLayout.NORTH);
		  leftPanel.add(lowPanel, BorderLayout.CENTER);
		  
		  btnStart.addActionListener (
			         new ActionListener() {
			            public void actionPerformed(ActionEvent e) {
			            	
			            	//Main menu display
			            	border1 = new TitledBorder("Main Menu");
			        		txtSide.setBorder(border1);
			        		btn1.setText("Save");
			        		btn2.setText("Load");
			        		combo.removeAllItems();
			        		combo.addItem("Save File 1");
			        		combo.addItem("Save File 2");
			        		combo.addItem("Save File 3");
			        		txtSide.setText(MainText);
			        		
			        		boolean solditem=false;
			            	txtMoney.setText(Double.toString(wallet));
			        		String output="", finalOutput="";
			        		String custOrder="", custWait="", custStatus="";
			        		//p=customer ID
			        		int orderId=0;
			        		int p=0;
			        		double dailyProfit=0, sellPrice=0, totalwage=0, totalspeed=0, empSpeed=0;
			        		double buyBackPrice=0;
			        		
			        		//increase customers as money increases
			        		if (wallet>walletgoal1){
			        			walletgoal2=walletgoal1;
			        			walletgoal1=walletgoal1*2;
			        			MaxCustNum++;
			        			MaxCustWait+=3;
			        			empSpeed1+=3;
			        			empSpeed2+=3;
			        			empSpeed3+=3;
			        		}
			        		if (wallet<walletgoal2){
			        			walletgoal1=walletgoal2;
			        			walletgoal1=walletgoal1/2;
			        			MaxCustNum--;
			        			MaxCustWait-=3;
			        			empSpeed1-=3;
			        			empSpeed2-=3;
			        			empSpeed3-=3;
			        		}
			        		
			        		if (MaxCustNum<5){
			        			MaxCustNum=5;
			        		}
			        		if (MaxCustWait<0){
		        				MaxCustWait=0;
		        			}
			        		
			        		random = rand.nextInt(MaxCustNum);
			        		time.setTime(0);
			        		while (time.getTime()<random){
			        			//calculate the next second, and time++
			        			time.calcTime();
			        			
			        			//Gather new customer information
			        			CustWait[p]=rand.nextInt(MaxCustWait)+1;
			        			CustOrder[p]=rand.nextInt(3)+1;
			        			orderId=CustOrder[p];
			        			CustId[p]=p;
			        			
			        			customer.setNewCust(CustId[p],
										CustWait[p],
										CustOrder[p],
										CustId[p]);
			        			customer.setCustTotal(1);
			        			CustId[p]++; //removes ID=0, starts at=1
			        			
			        			//Determine Customer Order
			        			if (orderId==1){
			        				custOrder="Office Supply";
			        				JOptionPane.showMessageDialog(null, "Office Supply Ordered");
			        				if (inventory.getInvAmt(0)>0){
			        					solditem=true;
			        				}
			        				else {
			        					custStatus="Item Not In Stock";
			        					solditem=false;
			        				}
			        			}
			        			if (orderId==2){
			        				custOrder="Kids Toy";
			        				JOptionPane.showMessageDialog(null, "Kids Toy Ordered");
			        				if (inventory.getInvAmt(1)>0){
			        					solditem=true;
			        				}
			        				else {
			        					custStatus="Item Not In Stock";
			        					solditem=false;
			        				}
			        			}
			        			if (orderId==3){
			        				custOrder="Computer Monitor";
			        				JOptionPane.showMessageDialog(null, "Computer Monitor Ordered");
			        				if (inventory.getInvAmt(2)>0){
			        					solditem=true;
			        				}
			        				else {
			        					custStatus="Item Not In Stock";
			        					solditem=false;
			        				}
			        			}
			        			totalspeed=EmpTotalSpeed();
			        			//Determine customer patience
			        			if (CustWait[p]<=MaxCustWait/3){
			        				custWait="Low";
		        					empSpeed=empSpeed1;
			        				if ((totalspeed<empSpeed1)&&(solditem==true)){
			        					solditem=false;
			        					custStatus="Ran out of patience";
			        				}
			        			}
			        			else if (CustWait[p]<=MaxCustWait/1.5){
			        				custWait="Medium";
		        					empSpeed=empSpeed2;
			        				if ((totalspeed<empSpeed2)&&(solditem==true)){
			        					solditem=false;
			        					custStatus="Ran out of patience";
			        				}
			        			}
			        			else if (CustWait[p]<=MaxCustWait){
			        				custWait="High";
			        				empSpeed=empSpeed3;
			        				if ((totalspeed<empSpeed3)&&(solditem==true)){
			        					solditem=false;
			        					custStatus="Ran out of patience";
			        				}
			        			}
			        			
			        			if (solditem==true){
			        				sellPrice=InvBuyPrice[orderId-1];
		        					custStatus="Sold for $"+sellPrice;
		        					buyBackPrice+=InvPrice[orderId-1];
		        					
		        					inventory.setSellInvItem(orderId-1);
		        					
		        					if (InvAmt[orderId-1]==0){
			        					inventory.setSellInv(orderId-1);
			        				}
		        					
		        					UpdateInvDisplay();
		        					dailyProfit+=sellPrice;
			        			}//end solditem
			        			
			        			output+="Order: "+custOrder+
			        					"\nPaitience: "+custWait+" (MinSpeed:"+empSpeed+") "+
			        					"\nStatus: "+custStatus+
			        					"\n\n";
			        			p++;
			        		}//end while
			        		totalwage = EmpTotalWage();
			        		dailyProfit -= totalwage;
			        		dailyProfit -= buyBackPrice;
			        		finalOutput="\nDay "+dayNum+" Profit/Loss: "+dailyProfit;
			        		wallet += dailyProfit;
			        		MainText();
			        		txtSide.setText(MainText);
			        		txtMain.setText(output+finalOutput);
			        		money.setMoney(wallet);
			        		txtMoney.setText(""+wallet);
			        		dayNum++;
			        		if (output=="") txtMain.setText("No Customers\n"+finalOutput);
			        		if (wallet<0){
			        			JOptionPane.showMessageDialog
			        				(null, "You Lost All Your Money...Game Over!"+
			        						"\n\nThanks for Playing!"+
			        						"\nCreated by Matt Schrum"
			        				 );
			        			System.exit(0);
			        		}
			            }
			         }
			);
		  
	//main panel
		  mainPanel.add(leftPanel, BorderLayout.WEST);
		  mainPanel.add(rightPanel, BorderLayout.EAST);
		  getContentPane().add(mainPanel);
		
		
	} //end main method
	
	
	//shortcuts for adding buttons/objects on RIGHTPANEL
	public void addMain(){
		GridBagConstraints c = new GridBagConstraints();
	      c.gridx=1;
	      c.gridy=0;
	      c.gridwidth=2;
	      c.weightx=0;
	      c.weighty=1;
	      c.fill = GridBagConstraints.NONE;
	      righttopPanel.add(btnMain,c);
	}
	public void addInv(){
		GridBagConstraints c = new GridBagConstraints();
	      c.gridx=1;
	      c.gridy=2;
	      c.gridwidth=2;
	      c.weightx=0;
	      c.weighty=1;
	      c.fill = GridBagConstraints.NONE;
	      righttopPanel.add(btnInv,c);
	}
	public void addEmp(){
		GridBagConstraints c = new GridBagConstraints();
	      c.gridx=1;
	      c.gridy=1;
	      c.gridwidth=2;
	      c.weightx=0;
	      c.weighty=1;
	      c.fill = GridBagConstraints.NONE;
	      righttopPanel.add(btnEmp,c);
	}
	public void addCombo(){
		GridBagConstraints c = new GridBagConstraints();
	      c.gridx=1;
	      c.gridy=3;
	      c.gridwidth=2;
	      c.weightx=0;
	      c.weighty=1;
	      c.fill = GridBagConstraints.NONE;
	      righttopPanel.add(combo,c);
	}
	public void addBlank(){
		GridBagConstraints c = new GridBagConstraints();
	      c.gridx=0;
	      c.gridy=4;
	      c.gridwidth=1;
	      c.weightx=0;
	      c.weighty=1;
	      righttopPanel.add(lblBlank,c);
	}
	public void addBtn1(){
		GridBagConstraints c = new GridBagConstraints();
	      c.gridx=1;
	      c.gridy=4;
	      c.gridwidth=1;
	      c.weightx=0;
	      c.weighty=1;
	      righttopPanel.add(btn1,c);
	}
	public void addBtn2(){
		GridBagConstraints c = new GridBagConstraints();
	      c.gridx=2;
	      c.gridy=4;
	      c.gridwidth=1;
	      c.weightx=1;
	      c.weighty=1;
	      righttopPanel.add(btn2,c);
	}
	public void addTextArea(){
		GridBagConstraints c = new GridBagConstraints();
	      c.gridx=0;
	      c.gridy=5;
	      c.gridwidth=3;
	      c.weightx=1;
	      c.weighty=1;
	      c.fill = GridBagConstraints.NONE;
	      rightlowPanel.add(txtSide,c);
	}
	
	
	public void MainText(){
		double totalInv=0, totalEmp=0, totalSpeed=0;
		for (int i=0; i<3; i++){
			totalInv += InvPrice[i]*InvAmt[i];
		}
		for (int i=0; i<3; i++){
			totalEmp += EmpWage[i]*EmpAmt[i];
			totalSpeed += EmpSpeed[i]*EmpAmt[i];
		}
		MainText ="Cash: $"+wallet+
					"\nTotal Inventory: $"+totalInv+
					"\nTotal Daily Wages: $"+totalEmp+
					"\nTotal Employee Speed: "+totalSpeed+
					"\nTotal Customers: "+customer.getCustTotal();
	}
	
	public void UpdateInvDisplay(){
		String output="";
		txtSide.setText("");
		InvText="";
		for (int i=0; i<3; i++){
			if (InvId[i]!=0){
				if (InvSellPrice[i]!=0){
					output="Id: "+InvId[i]+
						"\nName: "+InvName[i]+
						"\nSell Price: "+InvSellPrice[i]+
						"\nBuy Price: "+InvBuyPrice[i]+
						"\nAmount: "+InvAmt[i]+
						"\n\n";
					InvText+=output;
				}
			}
		}
		txtSide.setText(InvText);
	}
	public void UpdateEmpDisplay(){
		String output="";
		txtSide.setText("");
		EmpText="";
		for (int i=0; i<3; i++){
			if (EmpId[i]!=0){
				output="Id: "+EmpId[i]+
					"\nName: "+EmpName[i]+
					"\nWage: "+EmpWage[i]+
					"\nSpeed: "+EmpSpeed[i]+
					"\nAmount: "+EmpAmt[i]+
					"\n\n";
				EmpText+=output;
			}
		}
		txtSide.setText(EmpText);
	}
	public void BuyInvItem(int comboIndex){
		if (comboIndex==0){
			InvId[comboIndex]=1;
			InvPrice[comboIndex]=50;
			InvName[comboIndex]=inv1;
			InvSellPrice[comboIndex]=(int)(InvPrice[comboIndex]*sellPercent);
			InvAmt[comboIndex]+=1;
			InvBuyPrice[comboIndex]=InvPrice[comboIndex];
			InvBuyPrice[comboIndex]=
				(int)(InvBuyPrice[comboIndex]+=InvPrice[comboIndex]*buyPercent);
		}
		else if (comboIndex==1){
			InvId[comboIndex]=2;
			InvPrice[comboIndex]=30;
			InvName[comboIndex]=inv2;
			InvSellPrice[comboIndex]=(int)(InvPrice[comboIndex]*sellPercent);
			InvAmt[comboIndex]+=1;
			InvBuyPrice[comboIndex]=InvPrice[comboIndex];
			InvBuyPrice[comboIndex]=
				(int)(InvBuyPrice[comboIndex]+=InvPrice[comboIndex]*buyPercent);
		}
		else if (comboIndex==2){
			InvId[comboIndex]=3;
			InvPrice[comboIndex]=100;
			InvName[comboIndex]=inv3;
			InvSellPrice[comboIndex]=(int)(InvPrice[comboIndex]*sellPercent);
			InvAmt[comboIndex]+=1;
			InvBuyPrice[comboIndex]=InvPrice[comboIndex];
			InvBuyPrice[comboIndex]=
				(int)(InvBuyPrice[comboIndex]+=InvPrice[comboIndex]*buyPercent);
		}
	}
	
	public void HireEmp(int comboIndex){
		if (comboIndex==0){
			EmpId[comboIndex]=1;
			EmpWage[comboIndex]=10;
			EmpSpeed[comboIndex]=10;
			EmpName[comboIndex]=emp1;
			EmpAmt[comboIndex]+=1;
		}
		else if (comboIndex==1){
			EmpId[comboIndex]=2;
			EmpWage[comboIndex]=30;
			EmpSpeed[comboIndex]=32;
			EmpName[comboIndex]=emp2;
			EmpAmt[comboIndex]+=1;
		}
		else if (comboIndex==2){
			EmpId[comboIndex]=3;
			EmpWage[comboIndex]=50;
			EmpSpeed[comboIndex]=55;
			EmpName[comboIndex]=emp3;
			EmpAmt[comboIndex]+=1;
		}
	}
	
	public double EmpTotalWage(){
		double totalwage=0;
		for (int i=0; i<3; i++){
			totalwage += EmpWage[i]*EmpAmt[i];
		}
		return totalwage;
	}
	
	public double EmpTotalSpeed(){
		double totalspeed=0;
		for (int i=0; i<3; i++){
			totalspeed += EmpSpeed[i]*EmpAmt[i];
		}
		return totalspeed;
	}
	
	public JPanel getPanel() {
		return mainPanel;
	}
	public void setPanel (JPanel mainPanel) {
		this.mainPanel = mainPanel;
	}
	
}//end class

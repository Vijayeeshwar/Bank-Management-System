package bank.management.system;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class signupTwo extends JFrame implements ActionListener{
     JComboBox Religion,Category,Income,Education,Occupation;
	 JTextField pannumberTextField,aadharTextField;
	 JRadioButton syes,sno,eyes,eno;
	 JButton next;
	 String formno;
	 
	signupTwo(String formno){
		this.formno=formno;
		setLayout(null);
		JLabel additionalDetails=new JLabel("Page 2: Additional Details");
		additionalDetails.setFont(new Font("Raleway",Font.BOLD,22));
		additionalDetails.setBounds(290,80,400,30);
		add(additionalDetails);
		
		JLabel religion=new JLabel("Religion:");
		religion.setFont(new Font("Raleway",Font.BOLD,22));
		religion.setBounds(100,140,100,30);
		add(religion);
		
		String valreligion[]= {"Hindu","Muslim","Sikh","Chistian","Other"};
		Religion=new JComboBox(valreligion);
		Religion.setBackground(Color.WHITE);
		Religion.setBounds(300,140,400,30);
		add(Religion);
		
		JLabel category=new JLabel("Category:");
		category.setFont(new Font("Raleway",Font.BOLD,22));
		category.setBounds(100,190,200,30);
		add(category);
		
		String valcategory[]= {"General","OBC","SC","ST","Other"};
		Category=new JComboBox(valcategory);
		Category.setBackground(Color.WHITE);
		Category.setBounds(300,190,400,30);
		add(Category);
		
		JLabel income=new JLabel("Income:");
		income.setFont(new Font("Raleway",Font.BOLD,22));
		income.setBounds(100,240,200,30);
		add(income);
		
		String valIncome[]= {"Null","<1,50,000","<2,50,000","<5,00,000","upto 10,00,000"};
		Education=new JComboBox(valIncome);
		Education.setBackground(Color.WHITE);
		Education.setBounds(300,240,400,30);
		add(Education);
		
		JLabel education=new JLabel("Educational");
		education.setFont(new Font("Raleway",Font.BOLD,22));
		education.setBounds(100,290,200,30);
		add(education);
		
		JLabel qualification=new JLabel("Qualification: ");
		qualification.setFont(new Font("Raleway",Font.BOLD,22));
		qualification.setBounds(100,315,200,30); 
		add(qualification);
		
		String valeducation[]= {"Non-Graduate","Graduate","Post-Graduate","Doctrate","Others"};
		Income=new JComboBox(valeducation);
		Income.setBackground(Color.WHITE);
		Income.setBounds(300,315,400,30);
		add(Income);
		
		JLabel occupation=new JLabel("Occupation:");
		occupation.setFont(new Font("Raleway",Font.BOLD,22));
		occupation.setBounds(100,365,200,30);
		add(occupation);
		
		String valoccupation[]= {"Salaried","Self-Employed","Bussiness","Student","Retired","Others"};
		Occupation=new JComboBox(valoccupation);
		Occupation.setBackground(Color.WHITE);
		Occupation.setBounds(300,365,400,30);
		add(Occupation);
		
		JLabel pannumber=new JLabel("Pan Number:");
		pannumber.setFont(new Font("Raleway",Font.BOLD,22));
		pannumber.setBounds(100,415,200,30);
		add(pannumber);
		
		pannumberTextField=new JTextField();
		pannumberTextField.setFont(new Font("Raleway",Font.BOLD,14));
		pannumberTextField.setBounds(300,415,400,30);
		add(pannumberTextField);
		
		JLabel aadhar=new JLabel("Aadhar Number:");
		aadhar.setFont(new Font("Raleway",Font.BOLD,22));
		aadhar.setBounds(100,465,200,30);
		add(aadhar);
		
		aadharTextField=new JTextField();
		aadharTextField.setFont(new Font("Raleway",Font.BOLD,14));
		aadharTextField.setBounds(300,465,400,30);
		add(aadharTextField);
		
		JLabel senior=new JLabel("Senior Citizen:");
		senior.setFont(new Font("Raleway",Font.BOLD,22));
		senior.setBounds(100,515,200,30);
		add(senior);
		
		syes=new JRadioButton("Yes");
		syes.setBounds(300,515,100,30);
		syes.setBackground(Color.WHITE);
		add(syes);
		
		sno=new JRadioButton("No");
		sno.setBounds(400,515,100,30);
		sno.setBackground(Color.WHITE);
        add(sno);
        
        ButtonGroup seniorgroup=new ButtonGroup();
        seniorgroup.add(syes);
        seniorgroup.add(sno);
		
		JLabel exist=new JLabel("Existing Account:");
		exist.setFont(new Font("Raleway",Font.BOLD,22));
		exist.setBounds(100,565,200,30);
		add(exist);
		
		eyes=new JRadioButton("Yes");
		eyes.setBounds(300,565,100,30);
		eyes.setBackground(Color.WHITE);
		add(eyes);
		
		eno=new JRadioButton("No");
		eno.setBounds(400,565,100,30);
		eno.setBackground(Color.WHITE);
        add(eno);
		
		ButtonGroup existgroup=new ButtonGroup();
		existgroup.add(eyes);
		existgroup.add(eno);
		
		 next=new JButton("NEXT");
		next.setBackground(Color.BLACK);
		next.setForeground(Color.WHITE);
		next.setFont(new Font("Raleway",Font.BOLD,14));
		next.setBounds(620,660,80,30);
		next.addActionListener(this);
		add(next);
		
		getContentPane().setBackground(Color.WHITE);
		
		setSize(850,800);
		setLocation(350,10);
		setVisible(true);
	}
	public void actionPerformed(ActionEvent ae) {
		String religion= (String)Religion.getSelectedItem();
		String category=(String)Category.getSelectedItem();
		String income=(String)Income.getSelectedItem();
		String education=(String)Education.getSelectedItem();
		String occupation=(String)Occupation.getSelectedItem();
		String pannumber=pannumberTextField.getText();
		String aadharnumber=aadharTextField.getText();
		String senior=null;
		if(syes.isSelected()) {
			senior="Yes";
		}
		else if(sno.isSelected()) {
			senior="No";
		}
		String exist=null;
		if(eyes.isSelected()) {
			exist="Yes";
		}
		else if(eno.isSelected()) {
			exist="No";
		}
		  
		  try {
				 conn c= new conn();
				 String query="insert into signup2 values('"+formno+"','"+religion+"','"+category+"','"+income+"','"+education+"','"+occupation+"','"+pannumber+"','"+aadharnumber+"','"+senior+"','"+exist+"')";
			     c.s.executeUpdate(query);
			     setVisible(false);
			     new signupThree(formno);
		  }catch(Exception e) {
			  System.out.println(e);
		  }
	}
	public static void main(String[] args) {
     new signupTwo("");
	}

}

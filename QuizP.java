import java.awt.*;
import java.awt.event.*;

public class QuizP extends Frame implements ActionListener,Runnable
{
	BorderLayout b;
    Label choose;
    Button coptions1,coptions2,coptions3,coptions4;
    Panel pc;
    String[] questions1 = {"What is the default value of a boolean variable in Java?", 
							"What does the 'this' keyword refer to in a method?", 
							"What is the purpose of the 'static' keyword in Java?", 
							"Which exception is thrown when an array is accessed with an invalid index?", 
							"What does JVM stand for in Java?"
						  };
    String[][] options1 = {
        {"true","false","zero","NULL"},
        {"The Current Class","The Current Object","The parent class","The Calling method"},
        {"To declare a constant variable","To restrict access to a member","To make a method belong to the class rather than an instance","To define an abstract class"},
        {"ArrayIndexOutOfBoundsException","NullPointerException","IndexOutOfBoundsException","IllegalArgumentException"},
		{"Java Variable Manager"," Java Virtual Machine","Java Version Manager","Java Value Method"}
		};
    char[] answers1={'B','B','C','A','B'};

    String[] questions2 = {"What is the correct way to declare a variable in C?", 
							"Which of the following is a valid comment in C?", 
							"Which of the following is not a valid data type in C?", 
							"What will the following code snippet print? printf(\"%d\", 5 + 3 * 2);", 
							"What is the purpose of the #include directive in C?"
						  };
    String[][] options2 = {
        {"int 1x;","float x;","char x;","both B and C"},
        {" // This is a comment","/* This is a comment */","# This is a comment","Both A and B"},
        {"int","float","double","String"},
        {"16","11","13","10"},
		{"To define constants","To include standard libraries","To start the main function","To comment out code"}
    };
    char[] answers2={'D','D','D','B','B'};

    String[] questions3 = {"Which of the following is a valid way to declare a class in C++?", 
							"What is the purpose of the virtual keyword in C++?", 
							"Which of the following is used for memory allocation in C++?", 
							"Which of the following is a feature of Object-Oriented Programming?", 
							"What is the default access specifier for members of a class in C++?"
						   };
    String[][] options3 = {
        {"class MyClass {};","class MyClass();","MyClass class {};","class MyClass [] {};"},
        {"To declare a constant variable","To allow method overriding in derived classes","To create a static method","To prevent inheritance"},
        {"malloc()","new","allocate()","create()"},
        {"Inheritance","Polymorphism","Encapsulation","All of the above"},
		{"private","protected","public","None of the above"}
    };
    char[] answers3={'A','B','B','D','A'};

    String[] questions4 = {"Which of the following is used to define a function in Python?", 
							"Which of the following statements is true about Python lists?", 
							"What does the len() function do in Python?", 
							"Which keyword is used to handle exceptions in Python?", 
							"Which of the following is not a valid variable name in Python?"
						  };
    String[][] options4 = {
        {"function myFunc():","def myFunc():","define myFunc():","func myFunc():"},
		{" Lists are immutable.","Lists can contain mixed data types.","Lists can only contain integers.","Lists cannot be nested."},
        {"Returns the last element of a list","Returns the length of an object"," Returns the first element of a list","Converts an object to a list"},
        {"try","except","catch","Both A and B"},
		{"my_variable","2nd_variable","variable2","_variable"}
    };
    char[] answers4={'B','B','B','D','B'};

    int index1=0;
    int index2=0;
    int index3=0;
    int index4=0;

    Label QField,AField,BField,CField,DField;
    Button A,B,C,D;
    Panel PA,PB,PC,PD,PO,pb;
    int o1,o2,o3,o4=0;
    char Answer;
    int correct=0;
	
	Thread t;
	Panel pt;
	int i;
	boolean running=false;
	Label timer;
	Label time;
	Button End,Continue;
    QuizP()
	{
        setTitle("Quiz Application");
		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setSize(screenSize.width,screenSize.height);
		//setSize(5050,5050);
        setBackground(new Color(50,50,50));
        setResizable(true);
		home();
		
        addWindowListener(new WindowAdapter() 
		{
            public void windowClosing(WindowEvent we) 
			{
                System.exit(0);
            }
        });
    }
	
	public void home()
	{
		b=new BorderLayout();
        setLayout(b);
        setVisible(true);

        choose=new Label("Choose a Language");
        choose.setFont(new Font("MV Boli",Font.BOLD,75));
        choose.setForeground(new Color(25,255,0));
        choose.setAlignment(Label.CENTER);
        add(choose,b.NORTH);

        pc=new Panel();
        pc.setLayout(new GridLayout(2,2));
        coptions1=new Button("JAVA");
        coptions2=new Button("C");
        coptions3=new Button("C++");
        coptions4=new Button("PYTHON");
        setupButton(coptions1);
        setupButton(coptions2);
        setupButton(coptions3);
        setupButton(coptions4);

        pc.add(coptions1);
        pc.add(coptions2);
        pc.add(coptions3);
        pc.add(coptions4);
        add(pc,b.CENTER);
	}

    public void setupButton(Button button) 
	{
        button.setBackground(new Color(50,50,50));
        button.setForeground(new Color(25,255,0));
        button.setFont(new Font("MV Boli",Font.BOLD,25));
        button.addActionListener(this);
    }

    public void option1() 
	{
        if(o1==1) 
		{
            handleOption(coptions1);
            setQLayout();
            nextQuestion1(index1);
        }
    }

    public void option2() 
	{
        if(o2==1) 
		{
            handleOption(coptions2);
            setQLayout();
            nextQuestion2(index2);
        }
    }

    public void option3() 
	{
        if(o3==1) 
		{
            handleOption(coptions3);
            setQLayout();
            nextQuestion3(index3);
        }
    }

    public void option4() 
	{
        if(o4==1) 
		{
            handleOption(coptions4);
            setQLayout();
            nextQuestion4(index4);
        }
    }

    public void handleOption(Button selectedOption) 
	{
        coptions1.setBackground(new Color(50,50,50));
        coptions1.setEnabled(false);
        coptions2.setBackground(new Color(50,50,50));
        coptions2.setEnabled(false);
        coptions3.setBackground(new Color(50,50,50));
        coptions3.setEnabled(false);
        coptions4.setBackground(new Color(50,50,50));
        coptions4.setEnabled(false);
        selectedOption.setEnabled(false);
        selectedOption.setBackground(new Color(250,250,250));
        remove(pc);
        pc.setLayout(new GridLayout(4,0));
        add(pc,b.WEST);
    }

    public void setQLayout() 
	{
        QField=new Label("");
        add(QField,b.CENTER);
        A=new Button("A");
        B=new Button("B");
        C=new Button("C");
        D=new Button("D");
        setupOptionButton(A);
        setupOptionButton(B);
        setupOptionButton(C);
        setupOptionButton(D);

        AField=new Label("");
        BField=new Label("");
        CField=new Label("");
        DField=new Label("");
        PA=new Panel();
        PA.setLayout(new FlowLayout());
        PB=new Panel();
        PB.setLayout(new FlowLayout());
        PC=new Panel();
        PC.setLayout(new FlowLayout());
        PD=new Panel();
        PD.setLayout(new FlowLayout());
        PA.add(A); PA.add(AField);
        PB.add(B); PB.add(BField);
        PC.add(C); PC.add(CField);
        PD.add(D); PD.add(DField);

        PO=new Panel();
        PO.setLayout(new GridLayout(2,2));
        PO.add(PA); PO.add(PB); PO.add(PC); PO.add(PD);
        add(PO,b.SOUTH);
		
		pt=new Panel();
		timer=new Label("");
		time=new Label("Time : ");
		pt.add(time);
		pt.add(timer);
		time.setFont(new Font("MV Boli",Font.BOLD,50));
        time.setForeground(new Color(25,255,0));
		timer.setFont(new Font("MV Boli",Font.BOLD,50));
        timer.setForeground(new Color(25,255,0));
		add(pt,b.EAST);
		t=new Thread(this);
		running=true;
        t.start();
    }

    public void setupOptionButton(Button button) 
	{
        button.setBackground(new Color(250,250,250));
        button.setForeground(new Color(25,255,0));
        button.setFont(new Font("MV Boli",Font.BOLD,50));
        button.addActionListener(this);
    }

    public void nextQuestion1(int index) 
	{
        choose.setText("Question "+(index+1));
        QField.setText(questions1[index]);
        QField.setFont(new Font("MV Boli",Font.BOLD,50));
        QField.setForeground(new Color(25,255,0));
        QField.setAlignment(Label.CENTER);
        AField.setText(options1[index][0]);
        BField.setText(options1[index][1]);
        CField.setText(options1[index][2]);
        DField.setText(options1[index][3]);
        setFieldStyle(AField);
        setFieldStyle(BField);
        setFieldStyle(CField);
        setFieldStyle(DField);	
    }

    public void nextQuestion2(int index) 
	{
        choose.setText("Question "+(index+1));
        QField.setText(questions2[index]);
        QField.setFont(new Font("MV Boli",Font.BOLD,50));
        QField.setForeground(new Color(25,255,0));
        QField.setAlignment(Label.CENTER);
        AField.setText(options2[index][0]);
        BField.setText(options2[index][1]);
        CField.setText(options2[index][2]);
        DField.setText(options2[index][3]);
        setFieldStyle(AField);
        setFieldStyle(BField);
        setFieldStyle(CField);
        setFieldStyle(DField);	
    }

    public void nextQuestion3(int index) 
	{
        choose.setText("Question "+(index+1));
        QField.setText(questions3[index]);
        QField.setFont(new Font("MV Boli",Font.BOLD,50));
        QField.setForeground(new Color(25,255,0));
        QField.setAlignment(Label.CENTER);
        AField.setText(options3[index][0]);
        BField.setText(options3[index][1]);
        CField.setText(options3[index][2]);
        DField.setText(options3[index][3]);
        setFieldStyle(AField);
        setFieldStyle(BField);
        setFieldStyle(CField);
        setFieldStyle(DField);
    }

    public void nextQuestion4(int index) 
	{
        choose.setText("Question "+(index+1));
        QField.setText(questions4[index]);
        QField.setFont(new Font("MV Boli",Font.BOLD,50));
        QField.setForeground(new Color(25,255,0));
        QField.setAlignment(Label.CENTER);
        AField.setText(options4[index][0]);
        BField.setText(options4[index][1]);
        CField.setText(options4[index][2]);
        DField.setText(options4[index][3]);
        setFieldStyle(AField);
        setFieldStyle(BField);
        setFieldStyle(CField);
        setFieldStyle(DField);
    }

    private void setFieldStyle(Label field) 
	{
        field.setFont(new Font("MV Boli",Font.BOLD,30));
        field.setForeground(new Color(250,250,250));
    }

	public void run()
	{
		try 
		{
            Thread.sleep(1000);
        } 
		catch(Exception e) 
		{}
        for (int i=50;i>-2 && running;i--) 
		{
            try 
			{
                Thread.sleep(1000);
				update(i);
				repaint();
            } 
			catch(Exception e) 
			{}
        }
			i=50;
			remove(pt);
            result();
    }
	
	public void update(int a)
	{
		timer.setText(a+"");
		a=50;
	}
	
	public void paint(Graphics g)
	{
	}

    public void actionPerformed(ActionEvent e) 
	{
        if (e.getSource()==coptions1) 
		{
            o1=1;o2=0;o3=0;o4=0;revalidate();option1();
        } 
		else if(e.getSource()==coptions2) 
		{
            o2=1;o1=0;o3=0;o4=0;revalidate();option2();
        }
		else if(e.getSource()==coptions3) 
		{
            o3=1;o1=0;o2=0;o4=0;revalidate();option3();
        } 
		else if(e.getSource()==coptions4) 
		{
            o4=1;o1=0;o2=0;o3=0;revalidate();option4();
        } 
		
		else if(e.getSource()==A) 
		{
			if(o1==1)
			{
				Answer='A';
				revalidate();
				checkAnswer1(Answer);
			}
			else if(o2==1)
			{
				Answer='A';
				revalidate();
				checkAnswer2(Answer);
			}
			else if(o3==1)
			{
				Answer='A';
				revalidate();
				checkAnswer3(Answer);
			}
			else if(o4==1)
			{
				Answer='A';
				revalidate();
				checkAnswer4(Answer);
			}
        } else if(e.getSource()==B) 
		{
            if(o1==1)
			{
				Answer='B';
				revalidate();
				checkAnswer1(Answer);
			}
			else if(o2==1)
			{
				Answer='B';
				revalidate();
				checkAnswer2(Answer);
			}
			else if(o3==1)
			{
				Answer='B';
				revalidate();
				checkAnswer3(Answer);
			}
			else if(o4==1)
			{
				Answer='B';
				revalidate();
				checkAnswer4(Answer);
			}
        } else if(e.getSource()==C) 
		{
            if(o1==1)
			{
				Answer='C';
				revalidate();
				checkAnswer1(Answer);
			}
			else if(o2==1)
			{
				Answer='C';
				revalidate();
				checkAnswer2(Answer);
			}
			else if(o3==1)
			{
				Answer='C';
				revalidate();
				checkAnswer3(Answer);
			}
			else if(o4==1)
			{
				Answer='C';
				revalidate();
				checkAnswer4(Answer);
			}
        } else if(e.getSource()==D) 
		{
            if(o1==1)
			{
				Answer='D';
				revalidate();
				checkAnswer1(Answer);
			}
			else if(o2==1)
			{
				Answer='D';
				revalidate();
				checkAnswer2(Answer);
			}
			else if(o3==1)
			{
				Answer='D';
				revalidate();
				checkAnswer3(Answer);
			}
			else if(o4==1)
			{
				Answer='D';
				revalidate();
				checkAnswer4(Answer);
			}
        }
		if(e.getSource()==Continue)
		{
			removeAll();
			reset();
			home();
		}
		if(e.getSource()==End)
		{
			dispose();
		}
    }

    public void checkAnswer1(char Answer) 
	{
        if(Answer==answers1[index1]) 
		{
            correct++;
        }
        index1++;
        if(index1<questions1.length) 
		{
            nextQuestion1(index1);
        } 
		else
		{
			running=false;
			i=50;
			remove(pt);
            result();
        }
    }

    public void checkAnswer2(char Answer) 
	{
        if(Answer==answers2[index2]) 
		{
            correct++;
        }
        index2++;
        if(index2<questions2.length) 
		{
            nextQuestion2(index2);
        } 
		else
		{
			running=false;
			i=50;
			remove(pt);
            result();
        }
    }

    public void checkAnswer3(char Answer) 
	{
        if(Answer==answers3[index3]) 
		{
            correct++;
        }
        index3++;
        if(index3<questions3.length) 
		{
            nextQuestion3(index3);
        }
		else 
		{
			running=false;
			i=50;
			remove(pt);
            result();
        }
    }

    public void checkAnswer4(char Answer) 
	{
        if(Answer==answers4[index4]) 
		{
            correct++;
        }
        index4++;
        if(index4<questions4.length) 
		{
            nextQuestion4(index4);
        } 
		else 
		{
			running=false;
			i=50;
			remove(pt);
            result();
        }
    }

	public void result()
	{
		if(o1==1)
		{
			remove(PO);
			choose.setText("JAVA");
			choose.setBackground(new Color(50,50,50));
			choose.setForeground(new Color(25,255,0));
			choose.setFont(new Font("MV Boli",Font.BOLD,75));
			int total=questions1.length;
			double per=(int) ((correct / (double)total) * 100);
			QField.setAlignment(Label.CENTER);
			QField.setText("RESULT : "+correct+" / "+total+" ( "+per+"% ) ");
		}
		else if(o2==1)
		{
			remove(PO);
			choose.setText("C");
			choose.setBackground(new Color(50,50,50)); 
			choose.setForeground(new Color(25,255,0));
			choose.setFont(new Font("MV Boli",Font.BOLD,75));
			int total=questions2.length;
			double per=(int) ((correct / (double)total) * 100);
			QField.setAlignment(Label.CENTER);
			QField.setText("RESULT : "+correct+" / "+total+" ( "+per+"% ) ");
		}
		else if(o3==1)
		{
			remove(PO);
			choose.setText("C++");
			choose.setBackground(new Color(50,50,50));
			choose.setForeground(new Color(25,255,0));
			choose.setFont(new Font("MV Boli",Font.BOLD,75));
			int total=questions3.length;
			double per=(int) ((correct / (double)total) * 100);
			QField.setAlignment(Label.CENTER);
			QField.setText("RESULT : "+correct+" / "+total+" ( "+per+"% ) ");
		}
		else if(o4==1)
		{
			remove(PO);
			choose.setText("PYTHON");
			choose.setBackground(new Color(50,50,50));
			choose.setForeground(new Color(25,255,0));
			choose.setFont(new Font("MV Boli",Font.BOLD,75));
			int total=questions4.length;
			double per=(int) ((correct / (double)total) * 100);
			QField.setAlignment(Label.CENTER);
			QField.setText("RESULT : "+correct+" / "+total+" ( "+per+"% ) ");
		}
		End=new Button("End Quiz");
		End.setBackground(new Color(50,50,50));
        End.setForeground(new Color(25,255,0));
		End.setFont(new Font("MV Boli",Font.BOLD,50));
        End.addActionListener(this);
		
		Continue=new Button("Continue Quiz");
		Continue.setBackground(new Color(50,50,50));
        Continue.setForeground(new Color(25,255,0));
		Continue.setFont(new Font("MV Boli",Font.BOLD,50));
        Continue.addActionListener(this);
		
		pb=new Panel();
		pb.add(End);
		pb.add(Continue);
		add(pb,b.SOUTH);
	}
	
	public void reset()
	{
		index1=index2=index3=index4=0;
		o1=o2=o3=o4=0;
		correct=0;
		i=50;
	}
	
    public void endQuiz() 
	{
        removeAll();
        repaint();
        choose.setText("Quiz Finished! Correct Answers: " + correct);
    }

    public static void main(String args[])	
	{
        QuizP p=new QuizP();
		
    }
}

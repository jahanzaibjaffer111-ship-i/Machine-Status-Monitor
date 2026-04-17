import java.util.Scanner;
public class Machine_Status_Monitor
{
    public static void main(String[] args)
    {
        Scanner read = new Scanner(System.in);
        System.out.println("Hello");
        System.out.println("Welcome to the Machine Checker.");
        boolean condition = false;
        boolean anscondition = false;
        System.out.println();
        while(true)
        {
            try
            {
                condition = false;
                anscondition = false;
                // Ask user to input machine status in binary
                System.out.println("Please enter the status of machines in binary form (e.g., 10101):");
                String a = read.nextLine();
                String [] machine = a.split("");
                int [] machinenew1 = new int [machine.length];
                int [] machinenew = new int [machine.length];

                //saving value in (int) machinenew from (string) machine
                for(int i=0; i<machine.length; i++)
                {
                    machinenew [i] = Integer.parseInt(machine[i]);
                }

                //checking if all the values are in binary(0,1) only
                for(int i=0; i<machinenew.length; i++)
                {
                    if(machinenew[i]==0 || machinenew[i]==1)
                    {
                        continue;
                    }
                    else
                    {
                        condition = true;
                    }
                }
                if(condition == true)
                {
                    System.out.println();
                    System.out.println("Invalid input. Please enter only binary values (0 and 1).");
                    System.out.println();
                    continue;
                }
                
                //saving value in (int) machinenew1 from (int) machinenew
                for(int i=0; i<machine.length; i++)
                {
                    machinenew1 [i] =machinenew [i];
                }
                System.out.println();

                while(true)
                {
                    System.out.println("Enter the machine number you want to check:");
                    int no=read.nextInt();

                    if(no>machine.length)
                    {
                        System.out.println();
                        System.out.println("Invalid input. There are only "+machine.length+" machines available.");
                        System.out.println();
                        continue;
                    }
                    if(no<0)
                    {
                        System.out.println();
                        System.out.println("Machine number must be greater than 0.");
                        System.out.println();
                        continue;
                    }

                    //moving the asked machine status on 1st position machinenew[0]
                    for(int i=0; i<(no-1); i++)
                    {
                        for(int j=0; j<machine.length; j++)
                        {
                            if(j==(machine.length-1))
                            {
                                continue;
                            }      
                            else
                            {
                                machinenew [j] = machinenew [(j+1)];
                            }
                        }
                    }
                    System.out.println();

                    //printing on=1 and off=0
                    if(machinenew[0]==1)
                    {
                        System.out.println("------------------");
                        System.out.println("Machine status: ON");
                        System.out.println("------------------");
                    }
                    else if(machinenew[0]==0)
                    {
                        System.out.println("------------------");
                        System.out.println("Machine status: OFF");
                        System.out.println("------------------");
                    }   
                    read.nextLine();
                    System.out.println();

                    //Ask user to continue with same data or enter new data
                    System.out.println("1) Press Enter to check another machine with the same data.");
                    System.out.println("2) Type 'new' to enter new machine data.");
                    System.out.println("3) Type 'exit' to quit the program.");
                    String ans = read.nextLine();
                    System.out.println();

                    if(ans.equalsIgnoreCase("new"))
                    {
                        break;
                    }
                    else if(ans.equalsIgnoreCase("exit"))
                    {
                        System.out.println("Thank you for using Machine Checker.");
                        System.out.println("Goodbye!");
                        return;
                    }
                    else
                    {
                        for(int i=0; i<machine.length; i++)
                        {
                            machinenew [i] =machinenew1 [i];
                        }
                    }
                }
                //for closing calc
                if(anscondition == true)
                {
                    break;
                }
            }
            catch(Exception e)
            {
                System.out.println();
                System.out.println("Input error detected.");
                System.out.println("System could not process the provided data.");
                System.out.println("Please ensure correct format and try again.");
                System.out.println();
            }
        }
    }
}
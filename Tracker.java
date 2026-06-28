import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


class Expense{
    int cost;
    String Name;
    LocalDate date;
    Expense(int cost,String Name,LocalDate date){
        this.cost = cost;
        this.Name = Name;
        this.date = date;
    }
    @Override
    public String toString() {
        return "Expense [cost=" + cost + ", Name=" + Name + ", date=" + date + "]";
    }
    

}
class expenseTracker{
    List<Expense> list = new ArrayList<Expense>();
    String currentFile;
    Boolean openFile(String filename){
        File file = new File(filename);
        if(file.exists()){
            currentFile = filename;
            loadFromFile(currentFile);
            return true;
        }
        try{
            if(file.createNewFile()){
                currentFile = filename;
                System.out.println("Created A New File With filename :"+filename);
                return true;
            }
            else{
                System.out.println("File Could Not Be Created!!!");
                return false;
            }
        }
        catch(IOException e){
            System.out.println("File Could Not Be Created "+e.getMessage());
            return false;
        }
    }
    void loadFromFile(String filename){
        try(Scanner sc = new Scanner(new File(filename))) {
            if(!sc.hasNext()){
                System.out.println("File Is Empty!! Starting Fresh!");
                return;
            }
            sc.nextLine();
            int lineNumber = 1;
            while(sc.hasNextLine()){
                lineNumber++;
                String line = sc.nextLine().trim();
                if(line.isEmpty())
                    continue;
                try{
                if(line.length()<3){
                    System.out.println("Malformed Lines Skipped At Line:"+lineNumber);
                    continue;
                }
                String [] part = line.split(",");
                String Name = part[0].trim();
                int cost = Integer.parseInt(part[1].trim());
                LocalDate date = LocalDate.parse(part[2].trim());
                insert(cost, Name, date);
                    }
                    catch(NumberFormatException e){
                        System.out.println("Wrong Cost Entry Try Again After Modification "+e.getMessage());
                    }
                    catch(DateTimeParseException e){
                        System.out.println("Wrong Date Time Input"+e.getMessage());
                    }
            }
            System.out.println("Expense Are Loaded From The Specified File :"+currentFile);
    
        } catch (FileNotFoundException e) {
            // e.printStackTrace();
            System.out.println("File Not Found Try Again With The Right File Name");
        }


    }
    void insert(int cost,String Name,LocalDate date){
        Expense e1 = new Expense(cost, Name, date);
        list.add(e1);
    }
    void remove(String Name,LocalDate date,int cost){
        boolean found = false;
        for(Expense e : list){
            if(e.Name.equals(Name) && e.cost == cost && e.date.equals(date)){
                found = true;
                list.remove(e);
                System.out.println("Deleted the entries with the above data !!");
                break;
            }
        }
        if(found == false)
        System.out.println("No such Entries found!!!");
    }
    void SearchByName(String Name){
        boolean found= false;
        for(Expense e:list){
            if(e.Name.equals(Name)){
                found=true;
                System.out.println(e);
            }
        }
        if(found==false){
            System.out.println("no such entries found");
        }
    }

    void SearchByDate(LocalDate date){
        boolean found= false;
        for(Expense e:list){
            if(e.date.equals(date)){
                found=true;
                System.out.println(e);
            }
        }
        if(found==false){
            System.out.println("no such entries found");
        }
    }

        void SearchByDaterange(LocalDate start, LocalDate end){
        boolean found= false;
        for(Expense e:list){
            if((e.date.isEqual(start)|| e.date.isAfter(start)) && (e.date.isEqual(end) || e.date.isBefore(end) )){
                found=true;
                System.out.println(e);
            }
        }
        if(found==false){
            System.out.println("no such entries found");
        }

    }

            void SearchByCost(int cost){
        boolean found= false;
        for(Expense e:list){
            if(e.cost == cost){
                found=true;
                System.out.println(e);
            }
        }
        if(found==false){
            System.out.println("no such entries found");
        } 
    }
    void total(){
        int total = 0;
        for(Expense e : list){
            total = e.cost+total;
        }
        System.out.println("The Total Expenditure is ₹"+total);
    }

    void save(String currentFile)
    {
        if(currentFile == null)
            {
            System.out.println("No File To Save Data In ! Data Will Be Lost!!");
            return;
            }
        try (FileWriter writer = new FileWriter(currentFile))
            {
                writer.write("Name,Cost,Date\n");
                for(Expense e : list)
                    {
                    writer.write(e.Name+","+e.cost+","+e.date+"\n");
                    }
            }
 catch (IOException e1) {
    // e1.printStackTrace();
    System.out.println("Cannot Write The Entries Into The Given File !!");
    }
}
    
    
    void Display(){
        if(list.isEmpty())
            System.out.println("No Expenses Entered");
        else {
            int i = 1;
            for(Expense n : list){
            System.out.println("ID - "+i + " " +n );
            i++;
            }
        }
    }
    void startMenu(){
        System.out.println("Welcome To Expense Tracker!!!!");
        System.out.println("-------------------------------");
          System.out.println("Note : The Program Will Search For The File If It Exists And Loads It Else It Will Create A New File With Specified Name!!!");
        System.out.println("Everything Is Saved Upon Exiting The Program In The Specified File!!!!");
        System.out.println("----------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("Please Enter The Name Of The File!!");
      
    }

    void Menu(){
        System.out.println("-----------------------");
         System.out.println("Expense Tracker");
         System.out.println("-----------------------");
         System.out.println("1.Insert an expense");
         System.out.println("2.Display");
         System.out.println("3.Delete An Entry");
         System.out.println("4.Search");
         System.out.println("5.Total Expenditure");
         System.out.println("6.Exit");
         System.out.println("--------------------------------");
         System.out.println("Enter The Number Coresponding To Desired Menu Item!");
         System.out.println("-----------------------------------------------------");
    }

    void menuRepeat(){

            System.out.println("--------------------------------");
            System.out.println("What do you want to do know :");
            System.out.println("--------------------------------");
                        System.out.println("1.Insert an expense");
                        System.out.println("2.Display");
                        System.out.println("3.Remove an entry");
                        System.out.println("4.Search");
                        System.out.println("5.Total Expenditure");
                        System.out.println("6.Exit");
                        System.out.println("---------------------");
                        System.out.println("Enter The Number Coresponding To Desired Menu Item!");
                        System.out.println("----------------------------------------------");
    }

}



public class Tracker {
    public static void main(String[] args) {
         expenseTracker exp = new expenseTracker();
         Scanner sc = new Scanner(System.in);
        exp.startMenu();
        String filename = sc.next();
        exp.openFile(filename);
         exp.Menu();
         int deciscion = sc.nextInt();
         while(deciscion != 6){
         if(deciscion == 1){
            System.out.println("You are Inserting an expense");
            System.out.println("--------------------------------");
            System.out.println("Enter Name of the expense");
            System.out.println("--------------------------------");
            String name = sc.next();
            System.out.println("--------------------------------");
            System.out.println("Enter the cost for the expense");
            System.out.println("--------------------------------");
            int cost = sc.nextInt();
            System.out.println("--------------------------------");
            System.out.println("Enter The date of the expense as yyyy-mm-dd");
            System.out.println("--------------------------------");
            String dat = sc.next();
            LocalDate date = LocalDate.parse(dat);
            exp.insert(cost, name, date);
            System.out.println("Inserted the expense succesfully!");
            exp.menuRepeat();
            deciscion = sc.nextInt();
        
         }
         else if(deciscion == 2){
            System.out.println("You are in display");
            System.out.println("--------------------------------");
            System.out.println("These are the following expenses that are entered");
            System.out.println("--------------------------------------------------------");
            exp.Display();
            System.out.println("---------------------------------------------------------");
            System.out.println();
            exp.menuRepeat();
            deciscion = sc.nextInt();
         }
         else if(deciscion == 3){
            System.out.println("---------------------------");
            System.out.println("You are deleting an entry");
            System.out.println("-------------------------");
            System.out.println("Enter the Name of the expense you want to delete");
            System.out.println("--------------------------------");
            String Name = sc.next();
            System.out.println("--------------------------------");
            System.out.println("Enter the cost of the expense you want to remove");
            System.out.println("--------------------------------");
            int cost = sc.nextInt();
            System.out.println("--------------------------------");
            System.out.println("Enter the Date of the expense you want to delete as yyyy/mm/dd");
            System.out.println("--------------------------------");
            String dat = sc.next();
            LocalDate Date = LocalDate.parse(dat);
            System.out.println("--------------------------");
            exp.remove(Name, Date,cost);
            exp.menuRepeat();
            deciscion = sc.nextInt();
        }
         else if(deciscion == 4){
            System.out.println("Searching Options");
            System.out.println("-------------------------");
            System.out.println("1.Search by name");
            System.out.println("2.Search by date");
            System.out.println("3.Search by cost");
            System.out.println("4.Search by date range");
            System.out.println("----------------------------");
            int option = sc.nextInt();
            if(option == 1){
                System.out.println("--------------------------------");
                System.out.println("Searching by name ");
                System.out.println("---------------------");
                System.out.println("Enter the name of the expense");
                System.out.println("--------------------------------");
                String Name = sc.next();
                  System.out.println("----------------------------------");
                exp.SearchByName(Name);
            }
            if(option == 2){
                System.out.println("--------------------------------");
                System.out.println("Searching by Date ");
                System.out.println("---------------------");
                System.out.println("Enter the Date");
                String Name = sc.next();
                LocalDate Date = LocalDate.parse(Name);
                  System.out.println("----------------------------------");
                exp.SearchByDate(Date);
            }
            if(option == 3){
                System.out.println("--------------------------------");
                System.out.println("Searching by cost ");
                System.out.println("---------------------");
                System.out.println("Enter the cost of the expense");
                System.out.println("--------------------------------");
                int cost = sc.nextInt();
                System.out.println("----------------------------------");
                exp.SearchByCost(cost);
            }
            if(option == 4){
                System.out.println("--------------------------------");
                System.out.println("Searching by Date Range ");
                System.out.println("---------------------");
                System.out.println("Enter the start Date");
                System.out.println("--------------------------------");
                String Name = sc.next();
                LocalDate start = LocalDate.parse(Name);
                System.out.println("Enter the end date");
                String N = sc.next();
                LocalDate end = LocalDate.parse(N);
                System.out.println("--------------------------------");
                exp.SearchByDaterange(start,end);
            }
            exp.menuRepeat();
            deciscion = sc.nextInt();
        }
        else if(deciscion == 5){
            System.out.println("You Are In Total Expenditure");
            System.out.println("-----------------------------");
            exp.total();
            System.out.println("-------------------------------------");
            exp.menuRepeat();
            deciscion = sc.nextInt();
        }
    }
    exp.save(filename);
    sc.close();
    System.out.println("---------------------------------------------------------");
        System.out.println("Thanks for using Expense Tracker! Come back again !!");
}
}

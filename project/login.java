import DATABASE.DataBase;
import Mod.Classes.*;
import java.io.*;
import java.util.*;
public class login {
    public static void login() throws Exception {
        ////////////////////////user///////////////////////
        File fileusers = new File("DATABASE/files/Users.txt");
        if (fileusers.length() != 0) {
            try (Scanner input = new Scanner(fileusers)) {
                long i = 0;
                while (input.hasNext()) {
                    String n = input.next();
                    i = input.nextLong();
                    String p = input.next();
                    String r = input.next();
                    Mod.Classes.Users.setCounter(i);
                    Users u = new Users(n, p, r);
                    Mod.mf.funs.addUser(u);
                }
                i++;
                Mod.Classes.Users.setCounter(i);
            }
        }else {
            Mod.Classes.Users.setCounter(1);
        }
        // ////////////////////////employeetype///////////////////////
        File fileemployeetype = new File("DATABASE/files/EmployeeType.txt");
        if (fileemployeetype.length() != 0) {
            try (Scanner input = new Scanner(fileemployeetype)) {
                long i = 0;
                while (input.hasNext()) {
                    i = input.nextLong();
                    String name = input.nextLine().trim();
                    Mod.Classes.EmployeeType.setCounter(i);
                    EmployeeType et = new EmployeeType(name);
                    Mod.mf.funs.addEmployeeType(et);
                }
                i++;
                Mod.Classes.EmployeeType.setCounter(i);
            }
        }else {
            Mod.Classes.EmployeeType.setCounter(1);
        }
        // ////////////////////////employee///////////////////////
        File fileemployee = new File("DATABASE/files/Employee.txt");
        if (fileemployee.length() != 0) {
            try (Scanner input = new Scanner(fileemployee)) {
                long i = 0;
                while (input.hasNext()) {
                    String name = input.next();
                    i = input.nextLong();
                    String pass = input.next();
                    String role = input.next();
                    String hiredate = input.next();
                    long typeid = input.nextLong();
                    String type = input.nextLine();
                    Mod.Classes.Employee.setEmpCounter(i);
                    Employee e = new Employee(name, pass, role, hiredate, typeid);
                    Mod.mf.funs.addEmployee(e);
                }
                i++;
                Mod.Classes.Employee.setEmpCounter(i); 
            }
        }else {
            Mod.Classes.Employee.setEmpCounter(1);
        }
        ///////////////////////taskphases///////////////////////
        File filetaskphases = new File("DATABASE/files/TaskPhases.txt");
        if (filetaskphases.length() != 0) {
            try (Scanner input = new Scanner(filetaskphases)) {
                long id = 0;
                while (input.hasNext()) {
                    id = input.nextLong();
                    String phase = input.nextLine().trim();
                    Mod.Classes.TaskPhases.setCounter(id);
                    TaskPhases tp = new TaskPhases(phase);
                    Mod.mf.funs.addTaskPhase(tp);
                }
                id++;
                Mod.Classes.TaskPhases.setCounter(id);
            }
        }else {
            Mod.Classes.TaskPhases.setCounter(1);
        }
        ////////////////////////////projects///////////////////////
        File fileprojects = new File("DATABASE/files/Projects.txt");
        if (fileprojects.length() != 0) {
            try (Scanner input = new Scanner(fileprojects)) {
                long id = 0;
                while (input.hasNext()) {
                    id = input.nextLong();
                    String title = input.next();
                    String phase = input.nextLine();
                    Mod.Classes.Projects.setCounter(id);
                    Projects p = new Projects(title, id);
                    Mod.mf.funs.addProject(p);
                }
                id++;
                Mod.Classes.Projects.setCounter(id);
            }
        }else {
            Mod.Classes.Projects.setCounter(1);
        }
    }

    public static void logout()
    throws Exception {
        ////////////////////////user///////////////////////
        FileWriter fileusers = new FileWriter("DATABASE/files/Users.txt");
        fileusers.write("");
        fileusers.close();
        File fileusers1 = new File("DATABASE/files/Users.txt");
        if (fileusers1.length() == 0) {
            try (PrintWriter output = new PrintWriter(fileusers1)) {
                while (DataBase.users.size() != 0) {
                    Users u = DataBase.users.remove(0);
                    output.print(u.getName() + " ");
                    output.print(u.getID() + " ");
                    output.print(u.getPassword() + " ");
                    output.println(u.getRole());
                }
            }
        }
        // ////////////////////////employeetype///////////////////////
        FileWriter fileemployeetype = new FileWriter("DATABASE/files/EmployeeType.txt");
        fileemployeetype.write("");
        fileemployeetype.close();
        File fileemployeetype1 = new File("DATABASE/files/EmployeeType.txt");
        if (fileemployeetype1.length() == 0) {
            try (PrintWriter output = new PrintWriter(fileemployeetype1)) {
                while (DataBase.employeetype.size() != 0) {
                    EmployeeType et = DataBase.employeetype.remove(0);
                    output.print(et.getId() + " ");
                    output.println(et.getname());
                }
            }
        }
        // ////////////////////////employee///////////////////////
        FileWriter fileemployee = new FileWriter("DATABASE/files/Employee.txt");
        fileemployee.write("");
        fileemployee.close();
        File fileemployee1 = new File("DATABASE/files/Employee.txt");
        if (fileemployee1.length() == 0) {
            try (PrintWriter output = new PrintWriter(fileemployee1)) {
                while (DataBase.employee.size() != 0) {
                    Employee e = DataBase.employee.remove(0);
                    output.print(e.getName() + " ");
                    output.print(e.getID() + " ");
                    output.print(e.getPassword() + " ");
                    output.print(e.getRole() + " ");
                    output.print(e.getHireDate() + " ");
                    output.print(e.getTypeID() + " ");
                    output.println(e.getType());
                    // output.println(Mod.mf.funs.getTypeNameById(e.getTypeID()));
                }
            }
        }
        ///////////////////////taskphases///////////////////////
        FileWriter filetaskphases = new FileWriter("DATABASE/files/TaskPhases.txt");
        filetaskphases.write("");
        filetaskphases.close();
        File filetaskphases1 = new File("DATABASE/files/TaskPhases.txt");
        if (filetaskphases1.length() == 0) {
            try (PrintWriter output = new PrintWriter(filetaskphases1)) {
                while (DataBase.taskphases.size() != 0) {
                    TaskPhases tp = DataBase.taskphases.remove(0);
                    output.print(tp.getid() + " ");
                    output.println(tp.getphase());
                }
            }
        }
        ////////////////////////////projects///////////////////////
        FileWriter fileprojects = new FileWriter("DATABASE/files/Projects.txt");
        fileprojects.write("");
        fileprojects.close();
        File fileprojects1 = new File("DATABASE/files/Projects.txt");
        if (fileprojects1.length() == 0) {
            try (PrintWriter output = new PrintWriter(fileprojects1)) {
                while (DataBase.projects.size() != 0) {
                    Projects p = DataBase.projects.remove(0);
                    output.print(p.getID() + " ");
                    output.print(p.getTitle() + " ");
                    output.print(p.getPhaseID()+ " ");
                    output.println(p.getPhase());
                }
            }
        }
    }
}
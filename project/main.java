import DATABASE.DataBase;
import Mod.Classes.*;
import java.util.Scanner;
public class main {
    public static Users check(long ID, String pass) {
        for (Users s : DataBase.users) {
            if (s.getID() == ID && s.getPassword().equals(pass)) {
                    if (s.getRole().toLowerCase().equals("admin")) {
                        return s;
                    }
            }
        }
        return null;
    }
    public static void menu(Users u) throws Exception {
        System.out.println("Welcome " + u.getName().toUpperCase() + " to Admin Page");
        System.out.println("Welcome "+ " to Admin Page");
        System.out.println("1- Manage Users");
        System.out.println("2- Manage Employees");
        System.out.println("3- Manage Employee Types");
        System.out.println("4- Manage Projects");
        System.out.println("5- Manage Task Phases");
        System.out.println("0- Exit");
        Scanner input = new Scanner(System.in);
        int choice = input.nextInt();
        switch (choice) {
            case 1:
                manageUsers();
                break;
            case 2:
                manageEmployees();
                break;
            case 3:
                manageEmployeeTypes();
                break;
            case 4:
                manageProjects();
                break;
            case 5:
                manageTaskPhases();
                break;
            case 0:
                System.out.println("Exiting...");
                login.logout();
                break;
            default:
                System.out.println("Invalid choice");
        }
    }
    public static void manageEmployees() {
        System.out.println("Managing Employees...");
        System.out.println("1- Add Employee");
        System.err.println("2- Remove Employee");
        System.out.println("3- Update Employee");
        Scanner input = new Scanner(System.in);
        int choice = input.nextInt();
        switch (choice) {
            case 1:
                System.out.println("Adding Employee...");
                System.out.print("Employee's Name: ");
                String n = input.next();
                System.out.print("Hire Date: ");
                String hd = input.next();
                System.out.print("Employee Type ID: ");
                long etid = input.nextLong();
                while (Mod.mf.funs.getTypeNameById(etid) == null) {
                    System.out.println("Invalid Type ID. Please enter a valid Employee Type ID: ");
                    etid = input.nextLong();
                }
                System.out.print("Pass: ");
                String p = input.next();
                Mod.mf.funs.addEmployee(new Employee(n, p, "Employee", hd, etid));
                break;
            case 2:
                System.out.println("Removing Employee...");
                System.out.print("Employee's ID: ");
                long idd = input.nextLong();
                Mod.mf.funs.deleteEmployee(idd);
                break;
            case 3:
                System.out.println("Updating Employee...");
                System.out.print("Employee's ID: ");
                long idu = input.nextLong();
                System.out.print("New Name: ");
                String name = input.next();
                System.out.println("New Type ID: ");
                long typeid = input.nextLong();
                while (Mod.mf.funs.getTypeNameById(typeid) == null) {
                    System.out.println("Invalid Type ID. Please enter a valid Employee Type ID: ");
                    typeid = input.nextLong();
                }
                Mod.mf.funs.updateEmployee(idu, name, typeid);
                break;
            default:
                System.out.println("Invalid number");
        }
    }
    public static void manageEmployeeTypes() {
        System.out.println("Managing Employee Types...");
        System.out.println("1- Add Employee Type");
        System.err.println("2- Remove Employee Type");
        System.out.println("3- Update Employee Type");
        Scanner input = new Scanner(System.in);
        int choice = input.nextInt();
        System.out.println("Processing your choice...");
        input.nextLine();
        switch (choice) {
            case 1:
                System.out.println("Adding Employee Type...");
                System.out.print("Employee Type Name: ");
                String name = input.nextLine();
                Mod.mf.funs.addEmployeeType(new EmployeeType(name));
                break;
            case 2:
                System.out.println("Removing Employee Type...");
                System.out.print("Employee Type ID: ");
                long idd = input.nextLong();
                Mod.mf.funs.deleteEmployeeType(idd);
                break;
            case 3:
                System.out.println("Updating Employee Type...");
                System.out.print("Employee Type ID: ");
                long idu = input.nextLong();
                input.nextLine();
                System.out.print("New Name: ");
                String newName = input.nextLine();
                Mod.mf.funs.updateEmployeeType(idu, newName);
                break;
            default:
                System.out.println("Invalid number");
        }
    }
    public static void manageProjects() {
        System.out.println("Managing Projects...");
        System.out.println("1- Add Project");
        System.err.println("2- Remove Project");
        System.out.println("3- Update Project");
        Scanner input = new Scanner(System.in);
        int choice = input.nextInt();
        input.nextLine();
        switch (choice) {
            case 1:
                System.out.println("Adding Project...");
                System.out.print("Project Title: ");
                String title = input.nextLine();
                Mod.mf.funs.addProject(new Projects(title, 1));
                break;
            case 2:
                System.out.println("Removing Project...");
                System.out.print("Project ID: ");
                long idd = input.nextLong();
                Mod.mf.funs.deleteProject(idd);
                break;
            case 3:
                System.out.println("Updating Project...");
                System.out.print("Project ID: ");
                long idu = input.nextLong();
                System.out.print("New Title: ");
                String newTitle = input.next();
                System.out.println("New Task Phase ID: ");
                long phaseid = input.nextLong();
                while (Mod.mf.funs.getPhaseNameById(phaseid) == null) {
                    System.out.print("Invalid Type ID. Please enter a valid Phase ID: ");
                    phaseid = input.nextLong();
                }
                Mod.mf.funs.updateProject(idu, newTitle, phaseid);
                break;
            default:
                System.out.println("Invalid number");
        }
    }
    public static void manageTaskPhases() {
        System.out.println("Managing Task Phases...");
        System.out.println("1- Add Task Phase");
        System.err.println("2- Remove Task Phase");
        System.out.println("3- Update Task Phase");
        Scanner input = new Scanner(System.in);
        int choice = input.nextInt();
        input.nextLine();
        switch (choice) {
            case 1:
                System.out.println("Adding Task Phase...");
                System.out.print("Task Phase Name: ");
                String phase = input.nextLine();
                Mod.mf.funs.addTaskPhase(new TaskPhases(phase));
                break;
            case 2:
                System.out.println("Removing Task Phase...");
                System.out.print("Task Phase ID: ");
                long idd = input.nextLong();
                Mod.mf.funs.deleteTaskPhase(idd);
                break;
            case 3:
                System.out.println("Updating Task Phase...");
                System.out.print("Task Phase ID: ");
                long idu = input.nextLong(); 
                input.nextLine();
                System.out.print("New Phase Name: ");
                String newPhase = input.nextLine();
                Mod.mf.funs.updateTaskPhase(idu, newPhase);
                break;
            default:
                System.out.println("Invalid number");
        }
    }
    public static void manageUsers() {
        System.out.println("Managing Users...");
        System.out.println("1- Add User");
        System.err.println("2- Remove User");
        System.out.println("3- Update User");
        Scanner input = new Scanner(System.in);
        int choice = input.nextInt();
        switch (choice) {
            case 1:
                System.out.println("Adding User...");
                System.out.print("User's Name: ");String u=input.next();
                System.out.print("Pass: ");String p=input.next();
                System.out.print("Role: ");
                String r = input.next();
                Mod.mf.funs.addUser(new Users(u, p, r));
                break;
            case 2:
                System.out.println("Removing User...");
                System.out.print("User's ID: ");
                long idd = input.nextLong();
                Mod.mf.funs.deleteUser(idd);
                break;
            case 3:
                System.out.println("Updating User...");
                System.out.print("User's ID: ");
                long idu = input.nextLong();
                System.out.print("New Name: ");
                String name = input.next();
                System.out.print("New Pass: ");
                String pass = input.next();
                System.out.print("New Role: ");
                String Role = input.next();
                Mod.mf.funs.updateUser(idu, name, pass, Role);
                break;
            default:
                System.out.println("Invalid number");
        }
    }
    public static void main(String[] args) throws Exception{
        login.login();
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your ID: ");
        long ID = input.nextLong();
        System.out.println("Enter your Password: ");
        String Password = input.next();
        Users user = check(ID, Password);
        if (user != null) 
        {
            menu(user);
            login.logout();
        } else {
            System.out.println("Sorry this page only for admins !!");
        }
    }
}
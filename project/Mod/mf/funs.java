package Mod.mf;
import DATABASE.*;
import Mod.Classes.*;

public class funs {
    //////////////////start Users functions//////////////////////
    public static void addUser(Users u) {
        DataBase.users.add(u);
    }

    public static void updateUser(long id, String name, String pass, String role) {
        for (Users u : DataBase.users) {
            if (u.getID() == id) {
                u.setName(name);
                u.setPassword(pass);
                u.setRole(role);
            }
        }
    }

    public static void deleteUser(long id) {
        for (Users u : DataBase.users) {
            if (u.getID() == id) {
                DataBase.users.remove(u);
                break;
            }
        }
    }
    //////////////////end Users functions//////////////////////
    //////////////////start Employee functions/////////////////

    public static void addEmployee(Employee e) 
    {
        DataBase.employee.add(e);
    }

    public static void updateEmployee(long id, String name, long typeid) {
    for (Employee e : DataBase.employee) {
        if (e.getID() == id) {
            e.setName(name);
            e.setType(typeid);
            e.setTypeID(typeid);
            break;
        }   
    }
    }
    public static void deleteEmployee(long id) {
        for (Employee e : DataBase.employee) {
            if (e.getID() == id) {
                DataBase.employee.remove(e);
                break;
            }
        }
    }
//     //////////////////end Employee functions/////////////////
//     /////////////////start Projects functions///////////////
    public static void addProject(Projects p) {
        DataBase.projects.add(p);
    }

    public static void updateProject(long id, String title, long phaseid) {
        for (Projects p : DataBase.projects) {
            if (p.getID() == id) {
                p.setTitle(title);
                p.setPhaseID(phaseid);
                p.setPhase(phaseid);
                break;
            }
        }
    }
    public static void deleteProject(long id) {
        for (Projects p : DataBase.projects) {
            if (p.getID() == id) {
                DataBase.projects.remove(p);
                break;
            }
        }
    }

//     /////////////////end Projects functions///////////////
//     /////////////////start TaskPhases functions///////////////
    public static void addTaskPhase(TaskPhases tp) {
        DataBase.taskphases.add(tp);
    }

    public static void updateTaskPhase(long id, String phase) {
        for (TaskPhases tp : DataBase.taskphases) {
            if (tp.getid() == id) {
                tp.setPhase(phase);
            }
        }
    }

    public static void deleteTaskPhase(long id) {
        for (TaskPhases tp : DataBase.taskphases) {
            if (tp.getID() == id) {
                DataBase.taskphases.remove(tp);
                break;
            }
        }
    }
     public static String getPhaseNameById(long id) {
        for (TaskPhases tp : DataBase.taskphases) {
            if (tp.getid() == id) {
                return tp.getphase();
            }
        }
        return null;
    }
//     /////////////////end TaskPhases functions///////////////
//     /////////////////start EmployeeType functions///////////  
    public static void addEmployeeType(EmployeeType et) {
        DataBase.employeetype.add(et);
    }
    public static void updateEmployeeType(long id, String name) {
        for (EmployeeType et : DataBase.employeetype) {
            if (et.getId() == id) {
                et.setName(name);
            }
        }
    }

    public static String getTypeNameById(long id) {
        for (EmployeeType et : DataBase.employeetype) {
            if (et.getId() == id) {
                return et.getname();
            }
        }
        return null;
    }
    public static void deleteEmployeeType(long id) {
        for (EmployeeType et : DataBase.employeetype) {
            if (et.getID() == id) {
                DataBase.employeetype.remove(et);
                break;
            }
        }
    }
}
// // ADD user,emp,proj,TaskPhases,empType
// // DELET user,emp,proj,TaskPhases,empType
// // UPDATE user,emp,proj,TaskPhases,empType
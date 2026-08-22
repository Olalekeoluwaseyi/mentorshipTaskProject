package main;

import main.model.Task;
import main.model.TaskPriority;
import main.model.TaskStatus;
import main.repository.TaskRepository;
import main.service.TaskService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        TaskRepository repository = new TaskRepository();
        TaskService service = new TaskService(repository);

        // 1. Create Tasks
        service.createTask(1L, "Process Design and Simulation", TaskPriority.HIGH);
        service.createTask(2L, "JWT Token Verification", TaskPriority.HIGH);

        // 2. Retrieve All Tasks
        System.out.println("--- All Tasks ---");
        service.getAllTasks().forEach(System.out::println);

        // 3. Update Task Status
        service.updateTaskStatus(1L, TaskStatus.COMPLETED);
        System.out.println("\n--- After Status Update ---");
        System.out.println(service.getTaskById(1L));

        // 4. Filtering
        System.out.println("\n--- Completed Tasks ---");
        service.filterByStatus(TaskStatus.COMPLETED).forEach(System.out::println);

        // 5. Delete Task
        service.deleteTask(2L);
        System.out.println("\n--- Tasks After Deletion ---");
        service.getAllTasks().forEach(System.out::println);













//        TaskService chemicalEngineer = new TaskService();
//        TaskService softwareDeveloper = new TaskService();
//
//        // Adding Chemical Enigneering Tasks
//        chemicalEngineer.createTask(001L, "Process Design and Simulation", TaskPriority.HIGH);
//        chemicalEngineer.createTask(002L, "Equipment Selection and Specification", TaskPriority.MEDIUM);
//        chemicalEngineer.createTask(003L, "Safety, HSE and Risk Assessment", TaskPriority.LOW);
//        chemicalEngineer.createTask(004L, " Plant Operations and Optimization", TaskPriority.LOW);
//        chemicalEngineer.createTask(005L, "Quality Control", TaskPriority.MEDIUM);
//        chemicalEngineer.createTask(006L, "Cost and Financing", TaskPriority.HIGH);
//        chemicalEngineer.createTask(007L, "Engineers Mobilization", TaskPriority.HIGH);
//        chemicalEngineer.createTask(8L, "Site Preparations", TaskPriority.LOW);
//        System.out.println(" ");
//
//        //Adding Software Developer's Tasks
//        softwareDeveloper.createTask(001L, "Debugging", TaskPriority.HIGH);
//        softwareDeveloper.createTask(002L, "JWT token verification", TaskPriority.HIGH);
//        softwareDeveloper.createTask(003L, "Add password reset ", TaskPriority.HIGH);
//        softwareDeveloper.createTask(004L, "Integrate third-party API", TaskPriority.MEDIUM);
//        softwareDeveloper.createTask(005L, "Database Indexing", TaskPriority.MEDIUM);
//        softwareDeveloper.createTask(006L, "DBuild responsive", TaskPriority.LOW);
//        softwareDeveloper.createTask(007L, "Write unit tests", TaskPriority.LOW);
//        System.out.println(" ");
//
//        //Show all the Tasks available
//        System.out.println("******************* Display Chemical Engineering main.model.Task *******************");
//        chemicalEngineer.getAllTasks();
//        System.out.println(" ");
//        System.out.println("******************* Display Software Developer main.model.Task *******************");
//        softwareDeveloper.getAllTasks();
//        System.out.println(" ");
//
//        // find task operation by id
//        System.out.println("******************* Find main.model.Task by Id *******************");
//        Task chemical = chemicalEngineer.getTaskById(003L);
//        System.out.println(chemical);
//        System.out.println(" ");
//        System.out.println("******************* Filter Operation in Action *******************");
//        Task developer = softwareDeveloper.getTaskById(006L);
//        System.out.println(developer);
//        System.out.println(" ");
//
//        //Filter operation in action
//        System.out.println("******************* Filter Operation in Action *******************");
//        chemicalEngineer.filterByStatus(TaskPriority.HIGH);
//        softwareDeveloper.filterByStatus(TaskPriority.MEDIUM);






    }
}
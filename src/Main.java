//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        TaskOperation chemicalEngineer = new TaskOperation();
        TaskOperation softwareDeveloper = new TaskOperation();

        // Adding Chemical Enigneering Tasks
        chemicalEngineer.addTask(001L, "Process Design and Simulation", TaskPriority.HIGH);
        chemicalEngineer.addTask(002L, "Equipment Selection and Specification", TaskPriority.MEDIUM);
        chemicalEngineer.addTask(003L, "Safety, HSE and Risk Assessment", TaskPriority.LOW);
        chemicalEngineer.addTask(004L, " Plant Operations and Optimization", TaskPriority.LOW);
        chemicalEngineer.addTask(005L, "Quality Control", TaskPriority.MEDIUM);
        chemicalEngineer.addTask(006L, "Cost and Financing", TaskPriority.HIGH);
        chemicalEngineer.addTask(007L, "Engineers Mobilization", TaskPriority.HIGH);
        chemicalEngineer.addTask(8L, "Site Preparations", TaskPriority.LOW);
        System.out.println(" ");

        //Adding Software Developer's Tasks
        softwareDeveloper.addTask(001L, "Debugging", TaskPriority.HIGH);
        softwareDeveloper.addTask(002L, "JWT token verification", TaskPriority.HIGH);
        softwareDeveloper.addTask(003L, "Add password reset ", TaskPriority.HIGH);
        softwareDeveloper.addTask(004L, "Integrate third-party API", TaskPriority.MEDIUM);
        softwareDeveloper.addTask(005L, "Database Indexing", TaskPriority.MEDIUM);
        softwareDeveloper.addTask(006L, "DBuild responsive", TaskPriority.LOW);
        softwareDeveloper.addTask(007L, "Write unit tests", TaskPriority.LOW);
        System.out.println(" ");

        //Show all the Tasks available
        System.out.println("******************* Display Chemical Engineering Task *******************");
        chemicalEngineer.displayAllTasks();
        System.out.println(" ");
        System.out.println("******************* Display Software Developer Task *******************");
        softwareDeveloper.displayAllTasks();
        System.out.println(" ");

        // find task operation by id
        System.out.println("******************* Find Task by Id *******************");
        Task chemical = chemicalEngineer.getTaskById(003L);
        System.out.println(chemical);
        System.out.println(" ");
        System.out.println("******************* Filter Operation in Action *******************");
        Task developer = softwareDeveloper.getTaskById(006L);
        System.out.println(developer);
        System.out.println(" ");

        //Filter operation in action
        System.out.println("******************* Filter Operation in Action *******************");
        chemicalEngineer.filterByStatus(TaskPriority.HIGH);
        softwareDeveloper.filterByStatus(TaskPriority.MEDIUM);






    }
}
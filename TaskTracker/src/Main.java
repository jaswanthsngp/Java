import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaskHandler taskHandler = new TaskHandler();
        System.out.println("""
                Task Handler Wiki
                    add task name -> adds a new task named "task name"
                    list -> gives a list of tasks, along with ids and metadata
                    list done -> lists the COMPLETED tasks
                    list in-progress -> lists the IN_PROGRESS tasks
                    list todo / list not-started -> lists the NOT_STARTED tasks
                    delete task_id -> deletes a task with id == task_id
                    update task_id newname -> renames a task with id == task_id to newname
                    mark-done task_id -> marks the task with id == task_id as COMPLETED
                    mark-in-progress task_id -> marks the task with id == task_id as IN_PROGRESS
                    mark-not-started -> marks the task with id == task_id as NOT_STARTED
                    reset -> clears all the tasks
                """);
        String name, input;
        int id;
        boolean actionStatus;
        System.out.println("Start with your commands....");
        input = sc.nextLine();
        while (!input.equals("exit")) {
            String command = input.split(" ")[0];
            switch (command) {
                case "reset":
                    if(!taskHandler.tasks.isEmpty()) {
                        taskHandler = new TaskHandler();
                    } else {
                        System.out.println("Task list is empty");
                    }
                    break;
                case "add":
                    name = input.split(" ", 2)[1];
                    taskHandler.addTask(new Task(name));
                    actionStatus = true;
                    break;
                case "update":
                    name = input.split(" ", 3)[2];
                    id = Integer.parseInt(input.split(" ", 3)[1]);
                    actionStatus = taskHandler.updateTaskName(id, name);
                    break;
                case "delete":
                    id =  Integer.parseInt(input.split(" ", 2)[1]);
                    actionStatus = taskHandler.deleteTask(id);
                    break;
                case "list":
                    if(input.split(" ").length > 1) {
                        String status = input.split(" ")[1];
                        TaskStatus taskStatus = switch (status) {
                            case "done" -> TaskStatus.COMPLETED;
                            case "in-progress" -> TaskStatus.IN_PROGRESS;
                            default -> TaskStatus.NOT_STARTED;
                        };
                        taskHandler.printTasksByStatus(taskStatus);
                    } else {
                        taskHandler.printAllTasks();
                    }
                    break;
                case "mark-done":
                    id = Integer.parseInt(input.split(" ", 2)[1]);
                    actionStatus = taskHandler.updateTaskStatus(id, TaskStatus.COMPLETED);
                    break;
                case "mark-in-progress":
                    id = Integer.parseInt(input.split(" ", 2)[1]);
                    actionStatus = taskHandler.updateTaskStatus(id, TaskStatus.IN_PROGRESS);
                    break;
                case "mark-not-started":
                    id = Integer.parseInt(input.split(" ", 2)[1]);
                    actionStatus = taskHandler.updateTaskStatus(id, TaskStatus.NOT_STARTED);
                    break;
                default:
                    System.out.println("Invalid command");
            }
            input = sc.nextLine();
        }
        taskHandler.saveTasks();
    }
}

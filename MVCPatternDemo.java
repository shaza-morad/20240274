class Employee {
    private int id;
    private String name;
    private String email;

    public Employee(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}

class EmployeeView {
    public void printEmployeeDetails(Employee emp) {
        System.out.println("Employee Details:");
        System.out.println("ID: " + emp.getId());
        System.out.println("Name: " + emp.getName());
        System.out.println("Email: " + emp.getEmail());
    }
}
class EmployeeController {
    private Employee model;
    private EmployeeView view;

    public EmployeeController(Employee model, EmployeeView view) {
        this.model = model;
        this.view = view;
    }

    public void setEmployeeName(String name) {
        model.setName(name);
    }

    public String getEmployeeName() {
        return model.getName();
    }

    public void setEmployeeEmail(String email) {
        model.setEmail(email);
    }

    public String getEmployeeEmail() {
        return model.getEmail();
    }

    public void setEmployeeId(int id) {
        model.setId(id);
    }

    public int getEmployeeId() {
        return model.getId();
    }

    public void updateView() {
        view.printEmployeeDetails(model);
    }
}
public class MVCPatternDemo {
    public static void main(String[] args) {
        Employee model = new Employee(1, "Ali", "ali@email.com");

        EmployeeView view = new EmployeeView();
        EmployeeController controller = new EmployeeController(model, view);
        controller.updateView();

        System.out.println(" After Update ");

       
        controller.setEmployeeName("Ahmed");
        controller.setEmployeeEmail("ahmed@email.com");
        controller.updateView();
    }
}
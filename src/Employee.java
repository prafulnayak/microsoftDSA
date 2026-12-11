public class Employee {
    private String name;
    int age;
    int salary;
    String department;

    public Employee(String alice, int a, int s, String d) {
        name = alice;
        age = a;
        salary = s;
        department = d;
    }
        String getName(){
            return name;
        }
        int getAge(){
            return age;
        }
        int getSalary(){
            return salary;
        }
        private void setName(String name){
            this.name = name;
        }
        private void setAge(int age){
            this.age = age;
        }
        String getDepartment(){
            return department;
        }
}

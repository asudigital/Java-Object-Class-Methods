import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * | Rule                                                                                          | Explanation |
 *         | --------------------------------------------------------------------------------------------- | -
 *         | If two objects are equal (`equals()` returns true), they **must** have the same hashCode.     |
 *         | If two objects have the same hashCode, they **may or may not** be equal (collision possible). |
 *         | `hashCode()` is called before `equals()` in hash-based collections.                           |
 *         | The compiler does not decide equality — it’s handled at runtime by these methods.             |
 *         Read README.MD for more clarity
 */


public class Student {
    private int id;
    private String name;

    public Student(int id ,String name){
        this.id = id;
        this.name= name;
    }
    //Getter
    public int getId(){
        return this.id;
    }
    public String getName(){
        return this.name;
    }

//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (!(o instanceof Student student)) return false;
//        return id == student.id && Objects.equals(name, student.name);
//    }
    public boolean equals(Object obj){
        if(obj == null) return false;
        if(  !(obj instanceof  Student) ){
            return false;
        }
        // this refers to the current object i.e. the s1 object and obj refer to the s2 object
        // here we are checking the object location are equal or not , if equal return true.
        if(obj == this) return true;

        // custom logic
        return ( this.getId() ==  ((Student)obj).getId() )
                && (this.getName().equals( ((Student)obj).getName()));
    }

// another hashCode method
        @Override
//    public int hashCode() {
//        return Objects.hash(id, name);
//    }

    // my implementation of hashcode
    public int hashCode(){
        return id;
    }
    public static void main(String args[]){
        Student s1 = new Student(001,"Asutosh");
        Student s2 = new Student(001,"Asutosh");
        System.out.println("s1 and s2 are equal or not:  " +s1.equals(s2));

        long start = System.currentTimeMillis();
        Set<Student> students = new HashSet<>();
        int counter =100000;
        for(int i=0; i<counter ; i++)
        {
            students.add(new Student( i , String.valueOf(i)));
        }
        System.out.println("Total time taken= " + (System.currentTimeMillis()- start));
        System.out.println("Hashset size = " + students.size());
        System.out.println("Hashset contains 1 = " + students.contains(new Student(1,"1")));
    }


}

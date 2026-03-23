public record Student(Integer rollNO, String name,Integer marks) implements Comparable<Student> {
//    private Integer rollNO;
//    private String name;
//    private Integer marks;

//    public Student(Integer rollNO, String name, Integer marks){
//        this.rollNO = rollNO;
//        this.name = name;
//        this.marks = marks;
//    }
//    public Integer getRollNO(){ return this.rollNO;}
//    public String getName(){ return this.name;}
//    public Integer getMarks(){ return this.marks;}

    public int compareTo(Student s){
        return this.rollNO.compareTo(s.rollNO);
    }

}

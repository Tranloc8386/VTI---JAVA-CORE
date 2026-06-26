public class Student {
    int id;
    String name;
    int soTay;
    int soChan;


    public Student() {

    }



    public Student(int id, String name) {
        this.id = id;
        this.name = name;
        this.soTay = 2;
        this.soChan = 2;
    }

    public Student(int id, String name, int soTay, int soChan){
        this.id= id;
        this.name = name;
        this.soTay= soTay;
        this.soChan = soChan;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSoChan() {
        return soChan;
    }

    public void setSoChan(int soChan) {
        this.soChan = soChan;
    }

    public int getSoTay() {
        return soTay;
    }

    public void setSoTay(int soTay) {
        this.soTay = soTay;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", soTay=" + soTay +
                ", soChan=" + soChan +
                '}';
    }

}

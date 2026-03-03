package task1;

import java.time.LocalDate;

class Student {
    private final int id;
    private String firstName;
    private String lastName;
    private String patronymic;
    private LocalDate birthDate;
    private String address;
    private String phoneNumber;
    private String faculty;
    private int course;
    private String group;

    // region ctors
    Student(int id){
        this.id = id;
    }

    Student (int id, String firstName, String lastName) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    Student(int id, String firstName, String lastName, String patronymic, LocalDate birthDate, String address,
            String phoneNumber, String faculty, int course, String group) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.patronymic = patronymic;
        this.birthDate = birthDate;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.faculty = faculty;
        this.course = course;
        this.group = group;
    }
    // endregion
    // region Getters
    public String getFirstName() { return firstName;}
    public String getLastName() { return lastName;}
    public String getPatronymic() { return patronymic;}
    public LocalDate getBirthDate() { return birthDate;}
    public String getAddress() { return address;}
    public String getPhoneNumber() { return phoneNumber;}
    public String getFaculty() { return faculty;}
    public int getCourse() { return course;}
    public String getGroup() { return group;}
    public int getId() { return id;}
    // endregion

    // region Setters
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName;}
    public void setPatronymic(String patronymic) { this.patronymic = patronymic;}
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate;}
    public void setAddress(String address) { this.address = address;}
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber;}
    public void setFaculty(String faculty) { this.faculty = faculty;}
    public void setCourse(int course) { this.course = course;}
    public void setGroup(String group) { this.group = group;}
    // endregion

    @Override
    public String toString() { return firstName + " " + lastName + " гр." + group;}
}
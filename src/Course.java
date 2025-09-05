import java.util.Set;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.EnumSet;

/*
easy method to store days. could also have an array of size 7 where a 0
indicates no class that day. and a 1 indicates class. i like enum's tho
*/

enum Day {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
}

public class Course {

    // attributes
    private int courseID;
    private LocalDate startDate;
    private LocalDate endDate;
    private EnumSet<Day> daysOfWeek;
    private String professor;
    private LocalTime startTime;
    private LocalTime endTime;

    // could have here an array or a hash table of assignments

    // constructor
    public Course(int courseID, LocalDate startDate, LocalDate endDate,
                  EnumSet<Day> daysOfWeek, String professor, LocalTime startTime, LocalTime endTime){

        this.courseID = courseID;
        this.startDate = startDate;
        this.endDate = endDate;
        this.daysOfWeek = daysOfWeek;
        this.professor = professor;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    // our update function
    public void updateEntireCourse(int courseID, LocalDate startDate, LocalDate endDate, EnumSet<Day> daysOfWeek,
                                   String professor, LocalTime startTime, LocalTime endTime){
        this.courseID = courseID;
        this.startDate = startDate;
        this.endDate = endDate;
        this.daysOfWeek = daysOfWeek;
        this.professor = professor;
        this.startTime = startTime;
        this.endTime = endTime;
    }


    // as function name specifies all we do is print data to console
    public void dataToConsole() {
        System.out.println("Course ID: " + courseID);
        System.out.println("Professor: " + professor);
        System.out.println("Start Date: " + startDate);
        System.out.println("End Date: " + endDate);
        System.out.println("Start Time: " + startTime);
        System.out.println("End Time: " + endTime);
        System.out.println("Days of Week: " + daysOfWeek);
    }

    // start of all the get functions
    public int getCourseID() {
        return courseID;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public Set<Day> getDaysOfWeek() {
        return EnumSet.copyOf(daysOfWeek);
    }

    public String getProfessor() {
        return professor;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }
    public void setCourseID(int courseID) {
        this.courseID = courseID;
    }
    // all the set functions
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public void setDaysOfWeek(Set<Day> daysOfWeek) {
        this.daysOfWeek = EnumSet.copyOf(daysOfWeek);
    }

    public void setProfessor(String professor) {
        this.professor = professor;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }
    public void addDay(Day day) {
        daysOfWeek.add(day);
    }

    public void removeDay(Day day) {
        daysOfWeek.remove(day);
    }


}

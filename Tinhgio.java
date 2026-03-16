import java.text.DecimalFormat;
import java.util.*;

class Teaching {
    String teacherId;
    String courseId;
    double hours;

    Teaching(String t, String c, double h) {
        teacherId = t;
        courseId = c;
        hours = h;
    }
}

public class Tinhgio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int nCourse = Integer.parseInt(sc.nextLine());
        Map<String, String> courseName = new LinkedHashMap<>();
        for (int i = 0; i < nCourse; i++) {
            String line = sc.nextLine();
            int pos = line.indexOf(' ');
            String id = line.substring(0, pos);
            String name = line.substring(pos + 1);
            courseName.put(id, name);
        }

        int nTeacher = Integer.parseInt(sc.nextLine());
        Map<String, String> teacherName = new LinkedHashMap<>();
        for (int i = 0; i < nTeacher; i++) {
            String line = sc.nextLine();
            int pos = line.indexOf(' ');
            String id = line.substring(0, pos);
            String name = line.substring(pos + 1);
            teacherName.put(id, name);
        }

        int nClass = Integer.parseInt(sc.nextLine());
        List<Teaching> list = new ArrayList<>();
        for (int i = 0; i < nClass; i++) {
            String teacherId = sc.next();
            String courseId = sc.next();
            double hours = sc.nextDouble();
            list.add(new Teaching(teacherId, courseId, hours));
        }

        sc.nextLine();
        String teacherQuery = sc.nextLine().trim();

        System.out.println("Giang vien: " + teacherName.get(teacherQuery));

        double total = 0;
        for (Teaching t : list) {
            if (t.teacherId.equals(teacherQuery)) {
                System.out.println(courseName.get(t.courseId) + " " + t.hours);
                total += t.hours;
            }
        }

        DecimalFormat df = new DecimalFormat("0.00");
        System.out.println("Tong: " + df.format(total));
    }
}

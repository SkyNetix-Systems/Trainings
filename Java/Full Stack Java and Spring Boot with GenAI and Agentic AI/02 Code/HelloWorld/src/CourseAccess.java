public class CourseAccess {
    static void main() {
        String paymentStatus = "SUCCESS";

        if (paymentStatus.equals("SUCCESS")) {
            System.out.println("Access to the course");
        } else if (paymentStatus.equals("REFUND")) {
            System.out.println("Your course is refunded");
        } else if (paymentStatus.equals("PENDING")) {
            System.out.println("Your req is processing");
        } else {
            System.out.println("Access not allowed");
        }

        // switch condition
        switch (paymentStatus) {
            case "SUCCESS" -> System.out.println("Access to the course");
            case "REFUNDED" -> System.out.println("Your course is refunded");
            case "PENDING" -> System.out.println("Your req is processing");
            default -> System.out.println("Access not allowed");
        }

        int watchedLesson = 5;
        int totalLessons = 10;

        // How many lessons are completed
        for (int lesson = 1; lesson <= watchedLesson; lesson = lesson + 1) {
            System.out.println("Lesson " + lesson + " is completed");
        }

        int lesson = 1;
        while (lesson <= watchedLesson) {
            System.out.println("Lesson " + lesson + " is completed");
            lesson = lesson + 1;
        }
    }
}

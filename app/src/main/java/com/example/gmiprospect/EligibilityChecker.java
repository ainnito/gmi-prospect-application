package com.example.gmiprospect;

public class EligibilityChecker {

    public static boolean checkGrades(
            String[] grades,
            int minimumSubjects) {

        int count = 0;

        for (String grade : grades) {

            if (grade == null) {
                continue;
            }

            String g =
                    grade.trim().toUpperCase();

            if (g.equals("A+") ||
                    g.equals("A") ||
                    g.equals("A-") ||
                    g.equals("B+") ||
                    g.equals("B") ||
                    g.equals("C+") ||
                    g.equals("C")) {

                count++;
            }
        }

        return count >= minimumSubjects;
    }


    public static boolean checkMinimumC(
            String[] grades) {

        if (grades == null ||
                grades.length == 0) {

            return false;
        }

        for (String grade : grades) {

            if (grade == null) {
                return false;
            }

            String g =
                    grade.trim().toUpperCase();

            if (!(g.equals("A+") ||
                    g.equals("A") ||
                    g.equals("A-") ||
                    g.equals("B+") ||
                    g.equals("B") ||
                    g.equals("C+") ||
                    g.equals("C"))) {

                return false;
            }
        }

        return true;
    }
}
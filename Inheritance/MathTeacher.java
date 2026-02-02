class Teacher {
    void teach() {
        System.out.println("Teaching");
    }
}

class MathTeacher extends Teacher {
    void solveEquation() {
        System.out.println("Solving equations");
    }

    public static void main(String[] args) {
        MathTeacher m = new MathTeacher();
        m.teach();
        m.solveEquation();
    }
}

class ScienceTeacher extends Teacher {
    void conductExperiment() {
        System.out.println("Conducting experiment");
    }
}

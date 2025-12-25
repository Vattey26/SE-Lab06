class Session {

    public static final int MIN_TIME = 0;
    public static final int MAX_TIME = 23;

    private int startTime;
    private int endTime;
    private String subjectName;

    public Session(String subjectName, int startTime, int endTime) {
        this.subjectName = subjectName;
        setDuration(startTime, endTime);
    }

    public int getStartTime() {
        return startTime;
    }

    public int getEndTime() {
        return endTime;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setDuration(int startTime, int endTime) {
        if (startTime < MIN_TIME || startTime > MAX_TIME ||
                endTime < MIN_TIME || endTime > MAX_TIME) {
            throw new IllegalArgumentException("Time must be between 0 and 23.");
        }
        if (startTime >= endTime) {
            throw new IllegalArgumentException("Start time must be less than end time.");
        }
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    @Override
    public String toString() {
        return "Subject: " + subjectName + "\n" +
                "Start  : " + startTime + ":00\n" +
                "End    : " + endTime + ":00";
    }
}

class Lab6Ex2 {
    public static void main(String[] args) {

        Session morning = new Session("Software Engineering", 9, 11);
        Session afternoon = new Session("Mathematics", 13, 15);

        System.out.println(morning);
        System.out.println();
        System.out.println(afternoon);
        System.out.println();

        // Test invalid session to trigger exception instead of asking for user input
        try {
            Session invalid = new Session("Physics", 14, 13); //duration -1 error
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Test changing duration instead of asking for user input
        try {
            afternoon.setDuration(15, 14); //duration -1 error
        } catch (IllegalArgumentException e) {
            System.out.println("Error when updating session: " + e.getMessage());
        }
    }
}

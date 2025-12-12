class K2520430_FacultyFine implements K2520430_IFineStrategy {
    public double calculateFine(long daysLate) { return daysLate * 20.0; }
    public int getBorrowingLimit() { return 5; }
    public int getLoanDurationDays() { return 30; } // 30 Days
    public String getType() { return "Faculty"; }
}
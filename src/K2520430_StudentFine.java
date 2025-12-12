class K2520430_StudentFine implements K2520430_IFineStrategy {
    public double calculateFine(long daysLate) { return daysLate * 50.0; }
    public int getBorrowingLimit() { return 3; }
    public int getLoanDurationDays() { return 14; } // 14 Days
    public String getType() { return "Student"; }
}
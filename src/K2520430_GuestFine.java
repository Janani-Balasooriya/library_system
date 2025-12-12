class K2520430_GuestFine implements K2520430_IFineStrategy {
    public double calculateFine(long daysLate) { return daysLate * 100.0; }
    public int getBorrowingLimit() { return 1; }
    public int getLoanDurationDays() { return 7; }
    public String getType() { return "Guest"; }
}
interface K2520430_IFineStrategy {
    double calculateFine(long daysLate);
    int getBorrowingLimit();
    int getLoanDurationDays();
    String getType();
}
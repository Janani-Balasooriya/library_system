interface K2520430_ISubject {
    void registerObserver(K2520430_IObserver o);
    void removeObserver(K2520430_IObserver o);
    void notifyObservers(String message);
}
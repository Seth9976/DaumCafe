package io.reactivex.subjects;

public interface g {
    void add(Object arg1);

    void addFinal(Object arg1);

    boolean compareAndSet(Object arg1, Object arg2);

    Object get();

    Object getValue();

    Object[] getValues(Object[] arg1);

    void replay(ReplaySubject.ReplayDisposable arg1);

    int size();

    void trimHead();
}


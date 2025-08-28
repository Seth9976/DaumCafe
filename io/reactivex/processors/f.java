package io.reactivex.processors;

public interface f {
    void complete();

    void error(Throwable arg1);

    Throwable getError();

    Object getValue();

    Object[] getValues(Object[] arg1);

    boolean isDone();

    void next(Object arg1);

    void replay(ReplayProcessor.ReplaySubscription arg1);

    int size();

    void trimHead();
}


package be;

public interface g {
    void beforeTask(k arg1);

    void coordinatorNotify(k arg1);

    void coordinatorWait(k arg1, long arg2);

    void execute(Runnable arg1);

    long nanoTime();
}


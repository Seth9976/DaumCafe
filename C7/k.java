package C7;

public interface k extends o {
    public static final int ANY = 3;
    public static final int ASYNC = 2;
    public static final int BOUNDARY = 4;
    public static final int NONE = 0;
    public static final int SYNC = 1;

    @Override  // C7.o
    void clear();

    @Override  // C7.o
    boolean isEmpty();

    @Override  // C7.o
    boolean offer(Object arg1);

    @Override  // C7.o
    boolean offer(Object arg1, Object arg2);

    @Override  // C7.o
    Object poll();

    int requestFusion(int arg1);
}


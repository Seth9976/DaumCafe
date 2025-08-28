package c;

public final class a {
    public a() {
        super();
    }

    public final StackTraceElement coroutineBoundary() {
        return b.access$artificialFrame(new Exception(), c.class.getSimpleName());
    }

    public final StackTraceElement coroutineCreation() {
        return b.access$artificialFrame(new Exception(), d.class.getSimpleName());
    }
}


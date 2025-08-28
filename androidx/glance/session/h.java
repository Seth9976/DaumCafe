package androidx.glance.session;

public abstract class h {
    public static final SessionManagerImpl a;

    static {
        h.a = new SessionManagerImpl(SessionWorker.class);
    }

    public static final f getGlanceSessionManager() {
        return h.a;
    }
}


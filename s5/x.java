package s5;

public final class x extends r {
    public static final int DISMISS_EVENT_ACTION = 1;
    public static final int DISMISS_EVENT_CONSECUTIVE = 4;
    public static final int DISMISS_EVENT_MANUAL = 3;
    public static final int DISMISS_EVENT_SWIPE = 0;
    public static final int DISMISS_EVENT_TIMEOUT = 2;

    public x() {
        super();
    }

    @Override  // s5.r
    public void onDismissed(Object object0, int v) {
        this.onDismissed(((y)object0), v);
    }

    public void onDismissed(y y0, int v) {
    }

    @Override  // s5.r
    public void onShown(Object object0) {
        this.onShown(((y)object0));
    }

    public void onShown(y y0) {
    }
}


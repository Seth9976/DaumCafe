package androidx.glance.appwidget.action;

public final class t implements s {
    public static final int $stable = 8;
    public final Class a;
    public final boolean b;

    public t(Class class0, boolean z) {
        super();
        this.a = class0;
        this.b = z;
    }

    public final Class getServiceClass() {
        return this.a;
    }

    @Override  // androidx.glance.appwidget.action.s
    public boolean isForegroundService() {
        return this.b;
    }
}


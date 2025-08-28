package s0;

import android.widget.RemoteViews;

public final class x0 extends I0 {
    public x0() {
        super();
    }

    @Override  // s0.I0
    public void apply(E e0) {
        ((S0)e0).getBuilder().setStyle(w0.a());
    }

    @Override  // s0.I0
    public final String d() {
        return "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle";
    }

    @Override  // s0.I0
    public boolean displayCustomViewInline() {
        return true;
    }

    @Override  // s0.I0
    public RemoteViews makeBigContentView(E e0) {
        return null;
    }

    @Override  // s0.I0
    public RemoteViews makeContentView(E e0) {
        return null;
    }

    @Override  // s0.I0
    public RemoteViews makeHeadsUpContentView(E e0) {
        return null;
    }
}


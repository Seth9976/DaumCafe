package androidx.glance.appwidget.action;

import android.content.ComponentName;
import android.content.Intent;

public final class h {
    public static final int $stable = 0;
    public static final String ActionTriggerLambda = "ACTION_TRIGGER_LAMBDA";
    public static final String ExtraActionKey = "EXTRA_ACTION_KEY";
    public static final String ExtraAppWidgetId = "EXTRA_APPWIDGET_ID";
    public static final h INSTANCE;

    static {
        h.INSTANCE = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final Intent createIntent$glance_appwidget_release(ComponentName componentName0, String s, int v) {
        return new Intent().setComponent(componentName0).setAction("ACTION_TRIGGER_LAMBDA").putExtra("EXTRA_ACTION_KEY", s).putExtra("EXTRA_APPWIDGET_ID", v);
    }
}


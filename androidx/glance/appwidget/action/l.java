package androidx.glance.appwidget.action;

import a1.a;
import a1.e;
import a1.f;
import a1.g;
import kotlin.jvm.internal.A;

public abstract class l {
    public static final a actionRunCallback(f f0) {
        A.reifiedOperationMarker(4, "T");
        return l.actionRunCallback(androidx.glance.appwidget.action.a.class, f0);
    }

    public static final a actionRunCallback(Class class0, f f0) {
        return new k(class0, f0);
    }

    public static a actionRunCallback$default(f f0, int v, Object object0) {
        if((v & 1) != 0) {
            f0 = g.actionParametersOf(new e[0]);
        }
        A.reifiedOperationMarker(4, "T");
        return l.actionRunCallback(androidx.glance.appwidget.action.a.class, f0);
    }

    public static a actionRunCallback$default(Class class0, f f0, int v, Object object0) {
        if((v & 2) != 0) {
            f0 = g.actionParametersOf(new e[0]);
        }
        return l.actionRunCallback(class0, f0);
    }
}


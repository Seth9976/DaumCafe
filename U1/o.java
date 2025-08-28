package U1;

import X1.b;
import android.content.Context;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class o {
    public final h a;
    public final c b;
    public final h c;
    public final h d;

    public o(Context context0, b b0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(b0, "taskExecutor");
        this(context0, b0, null, null, null, null, 60, null);
    }

    public o(Context context0, b b0, h h0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(b0, "taskExecutor");
        A.checkNotNullParameter(h0, "batteryChargingTracker");
        this(context0, b0, h0, null, null, null, 56, null);
    }

    public o(Context context0, b b0, h h0, c c0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(b0, "taskExecutor");
        A.checkNotNullParameter(h0, "batteryChargingTracker");
        A.checkNotNullParameter(c0, "batteryNotLowTracker");
        this(context0, b0, h0, c0, null, null, 0x30, null);
    }

    public o(Context context0, b b0, h h0, c c0, h h1) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(b0, "taskExecutor");
        A.checkNotNullParameter(h0, "batteryChargingTracker");
        A.checkNotNullParameter(c0, "batteryNotLowTracker");
        A.checkNotNullParameter(h1, "networkStateTracker");
        this(context0, b0, h0, c0, h1, null, 0x20, null);
    }

    public o(Context context0, b b0, h h0, c c0, h h1, h h2) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(b0, "taskExecutor");
        A.checkNotNullParameter(h0, "batteryChargingTracker");
        A.checkNotNullParameter(c0, "batteryNotLowTracker");
        A.checkNotNullParameter(h1, "networkStateTracker");
        A.checkNotNullParameter(h2, "storageNotLowTracker");
        super();
        this.a = h0;
        this.b = c0;
        this.c = h1;
        this.d = h2;
    }

    public o(Context context0, b b0, h h0, c c0, h h1, h h2, int v, s s0) {
        h h5;
        h h4;
        c c1;
        h h3;
        if((v & 4) == 0) {
            h3 = h0;
        }
        else {
            Context context1 = context0.getApplicationContext();
            A.checkNotNullExpressionValue(context1, "context.applicationContext");
            h3 = new a(context1, b0);
        }
        if((v & 8) == 0) {
            c1 = c0;
        }
        else {
            Context context2 = context0.getApplicationContext();
            A.checkNotNullExpressionValue(context2, "context.applicationContext");
            c1 = new c(context2, b0);
        }
        if((v & 16) == 0) {
            h4 = h1;
        }
        else {
            Context context3 = context0.getApplicationContext();
            A.checkNotNullExpressionValue(context3, "context.applicationContext");
            h4 = l.NetworkStateTracker(context3, b0);
        }
        if((v & 0x20) == 0) {
            h5 = h2;
        }
        else {
            Context context4 = context0.getApplicationContext();
            A.checkNotNullExpressionValue(context4, "context.applicationContext");
            h5 = new m(context4, b0);
        }
        this(context0, b0, h3, c1, h4, h5);
    }

    public final h getBatteryChargingTracker() {
        return this.a;
    }

    public final c getBatteryNotLowTracker() {
        return this.b;
    }

    public final h getNetworkStateTracker() {
        return this.c;
    }

    public final h getStorageNotLowTracker() {
        return this.d;
    }
}


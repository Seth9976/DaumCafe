package androidx.activity.result;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import kotlin.jvm.internal.A;

public final class o {
    public final IntentSender a;
    public Intent b;
    public int c;
    public int d;

    public o(PendingIntent pendingIntent0) {
        A.checkNotNullParameter(pendingIntent0, "pendingIntent");
        IntentSender intentSender0 = pendingIntent0.getIntentSender();
        A.checkNotNullExpressionValue(intentSender0, "pendingIntent.intentSender");
        this(intentSender0);
    }

    public o(IntentSender intentSender0) {
        A.checkNotNullParameter(intentSender0, "intentSender");
        super();
        this.a = intentSender0;
    }

    public final IntentSenderRequest build() {
        return new IntentSenderRequest(this.a, this.b, this.c, this.d);
    }

    public final o setFillInIntent(Intent intent0) {
        this.b = intent0;
        return this;
    }

    public final o setFlags(int v, int v1) {
        this.d = v;
        this.c = v1;
        return this;
    }
}


package androidx.work;

import android.annotation.SuppressLint;
import androidx.work.impl.model.K;
import java.util.Set;
import java.util.UUID;
import kotlin.jvm.internal.A;

public abstract class a0 {
    public static final Z Companion = null;
    public static final long DEFAULT_BACKOFF_DELAY_MILLIS = 30000L;
    @SuppressLint({"MinMaxConstant"})
    public static final long MAX_BACKOFF_MILLIS = 18000000L;
    @SuppressLint({"MinMaxConstant"})
    public static final long MIN_BACKOFF_MILLIS = 10000L;
    public final UUID a;
    public final K b;
    public final Set c;

    static {
        a0.Companion = new Z(null);
    }

    public a0(UUID uUID0, K k0, Set set0) {
        A.checkNotNullParameter(uUID0, "id");
        A.checkNotNullParameter(k0, "workSpec");
        A.checkNotNullParameter(set0, "tags");
        super();
        this.a = uUID0;
        this.b = k0;
        this.c = set0;
    }

    public UUID getId() {
        return this.a;
    }

    public final String getStringId() {
        String s = this.getId().toString();
        A.checkNotNullExpressionValue(s, "id.toString()");
        return s;
    }

    public final Set getTags() {
        return this.c;
    }

    public final K getWorkSpec() {
        return this.b;
    }
}


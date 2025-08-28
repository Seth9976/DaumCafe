package androidx.compose.foundation.content.internal;

import androidx.compose.foundation.content.d;
import kotlin.jvm.internal.A;

public final class f extends e {
    public final d a;

    public f(d d0) {
        super();
        this.a = d0;
    }

    public final d component1() {
        return this.a;
    }

    public final f copy(d d0) {
        return new f(d0);
    }

    public static f copy$default(f f0, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            d0 = f0.a;
        }
        return f0.copy(d0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof f ? A.areEqual(this.a, ((f)object0).a) : false;
    }

    @Override  // androidx.compose.foundation.content.internal.e
    public d getReceiveContentListener() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "ReceiveContentConfigurationImpl(receiveContentListener=" + this.a + ')';
    }
}


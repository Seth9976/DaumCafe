package androidx.compose.foundation.content;

import android.net.Uri;
import android.os.Bundle;
import kotlin.jvm.internal.A;

public final class c {
    public static final int $stable = 8;
    public final Uri a;
    public final Bundle b;

    public c(Uri uri0, Bundle bundle0) {
        super();
        this.a = uri0;
        this.b = bundle0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof c)) {
            return false;
        }
        return A.areEqual(this.a, ((c)object0).a) ? A.areEqual(this.b, ((c)object0).b) : false;
    }

    public final Bundle getExtras() {
        return this.b;
    }

    public final Uri getLinkUri() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a == null ? this.b.hashCode() : this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "PlatformTransferableContent(linkUri=" + this.a + ", extras=" + this.b + ')';
    }
}


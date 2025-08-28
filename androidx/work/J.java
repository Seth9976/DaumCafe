package androidx.work;

import android.net.Uri;
import kotlin.jvm.internal.A;

public final class j {
    public final Uri a;
    public final boolean b;

    public j(Uri uri0, boolean z) {
        A.checkNotNullParameter(uri0, "uri");
        super();
        this.a = uri0;
        this.b = z;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        Class class0 = object0 == null ? null : object0.getClass();
        if(!A.areEqual(j.class, class0)) {
            return false;
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
        return A.areEqual(this.a, ((j)object0).a) ? this.b == ((j)object0).b : false;
    }

    public final Uri getUri() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.b) + this.a.hashCode() * 0x1F;
    }

    public final boolean isTriggeredForDescendants() {
        return this.b;
    }
}


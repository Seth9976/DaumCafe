package x1;

import android.net.Uri;
import com.google.common.base.z;
import kotlin.jvm.internal.A;

public final class i {
    public final Uri a;
    public final boolean b;

    public i(Uri uri0, boolean z) {
        A.checkNotNullParameter(uri0, "registrationUri");
        super();
        this.a = uri0;
        this.b = z;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof i ? A.areEqual(this.a, ((i)object0).a) && this.b == ((i)object0).b : false;
    }

    public final boolean getDebugKeyAllowed() {
        return this.b;
    }

    public final Uri getRegistrationUri() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.b) + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("WebTriggerParams { RegistrationUri=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", DebugKeyAllowed=");
        return z.l(stringBuilder0, this.b, " }");
    }
}


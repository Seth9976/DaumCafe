package x1;

import android.net.Uri;
import java.util.List;
import kotlin.jvm.internal.A;

public final class j {
    public final List a;
    public final Uri b;

    public j(List list0, Uri uri0) {
        A.checkNotNullParameter(list0, "webTriggerParams");
        A.checkNotNullParameter(uri0, "destination");
        super();
        this.a = list0;
        this.b = uri0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof j ? A.areEqual(this.a, ((j)object0).a) && A.areEqual(this.b, ((j)object0).b) : false;
    }

    public final Uri getDestination() {
        return this.b;
    }

    public final List getWebTriggerParams() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "WebTriggerRegistrationRequest { WebTriggerParams=" + this.a + ", Destination=" + this.b;
    }
}


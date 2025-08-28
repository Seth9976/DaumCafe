package t7;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import kotlin.jvm.internal.A;

public final class m {
    public final long a;
    public final String b;
    public final int c;
    public final long d;
    public final String e;

    public m(long v, String s, int v1, long v2, String s1) {
        A.checkNotNullParameter(s, "uri");
        A.checkNotNullParameter(s1, "json");
        super();
        this.a = v;
        this.b = s;
        this.c = v1;
        this.d = v2;
        this.e = s1;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof m)) {
            return false;
        }
        if(this.a != ((m)object0).a) {
            return false;
        }
        if(!A.areEqual(this.b, ((m)object0).b)) {
            return false;
        }
        if(this.c != ((m)object0).c) {
            return false;
        }
        return this.d == ((m)object0).d ? A.areEqual(this.e, ((m)object0).e) : false;
    }

    @Override
    public final int hashCode() {
        return this.e.hashCode() + a.c(j0.c(this.c, j0.e(Long.hashCode(this.a) * 0x1F, 0x1F, this.b), 0x1F), 0x1F, this.d);
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder0 = z.n("HistoryEntity(id=", this.a, ", uri=", this.b);
        stringBuilder0.append(", step=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", lastUpdatedTime=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", json=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}


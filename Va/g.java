package va;

import android.content.Context;
import androidx.compose.ui.contentcapture.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;

public final class g {
    public final String a;
    public final boolean b;

    public g(String s, boolean z) {
        A.checkNotNullParameter(s, "subTitle");
        super();
        this.a = s;
        this.b = z;
    }

    public final String component1() {
        return this.a;
    }

    public final boolean component2() {
        return this.b;
    }

    public final g copy(String s, boolean z) {
        A.checkNotNullParameter(s, "subTitle");
        return new g(s, z);
    }

    public static g copy$default(g g0, String s, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            s = g0.a;
        }
        if((v & 2) != 0) {
            z = g0.b;
        }
        return g0.copy(s, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof g)) {
            return false;
        }
        return A.areEqual(this.a, ((g)object0).a) ? this.b == ((g)object0).b : false;
    }

    public final String getSubTitle() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.b) + this.a.hashCode() * 0x1F;
    }

    public final boolean isNew() {
        return this.b;
    }

    public final String toContentDescription(Context context0) {
        if(this.b) {
            if(context0 != null) {
                String s = context0.getString(Z0.acc_new_updated);
                return a.s(new StringBuilder(), this.a, " ", s);
            }
            return a.s(new StringBuilder(), this.a, " ", null);
        }
        return a.s(new StringBuilder(), this.a, " ", "");
    }

    @Override
    public String toString() {
        return "SubTitleContentDescription(subTitle=" + this.a + ", isNew=" + this.b + ")";
    }
}


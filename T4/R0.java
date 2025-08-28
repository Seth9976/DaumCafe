package t4;

import com.google.android.gms.common.Feature;
import u4.r;

public final class r0 {
    public final b a;
    public final Feature b;

    public r0(b b0, Feature feature0) {
        super();
        this.a = b0;
        this.b = feature0;
    }

    // 去混淆评级： 低(30)
    @Override
    public final boolean equals(Object object0) {
        return object0 != null && object0 instanceof r0 && r.equal(this.a, ((r0)object0).a) && r.equal(this.b, ((r0)object0).b);
    }

    @Override
    public final int hashCode() {
        return r.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final String toString() {
        return r.toStringHelper(this).add("key", this.a).add("feature", this.b).toString();
    }
}


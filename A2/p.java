package a2;

import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import kotlin.jvm.internal.A;

public final class p extends q {
    public final KDPhoto a;

    public p(KDPhoto kDPhoto0) {
        A.checkNotNullParameter(kDPhoto0, "updated");
        super(0);
        this.a = kDPhoto0;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof p ? A.areEqual(this.a, ((p)object0).a) : false;
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public final String toString() {
        return "UpdatePhoto(updated=" + this.a + ")";
    }
}


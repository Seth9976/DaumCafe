package a2;

import com.kakao.kandinsky.launcher.KandinskyInput;
import kotlin.jvm.internal.A;

public final class i extends q {
    public final KandinskyInput a;
    public final boolean b;

    public i(KandinskyInput kandinskyInput0, boolean z) {
        A.checkNotNullParameter(kandinskyInput0, "input");
        super(0);
        this.a = kandinskyInput0;
        this.b = z;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof i)) {
            return false;
        }
        return A.areEqual(this.a, ((i)object0).a) ? this.b == ((i)object0).b : false;
    }

    @Override
    public final int hashCode() {
        return Boolean.hashCode(this.b) + this.a.hashCode() * 0x1F;
    }

    @Override
    public final String toString() {
        return "Init(input=" + this.a + ", fromSavedState=" + this.b + ")";
    }
}


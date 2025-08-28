package a2;

import com.kakao.kandinsky.launcher.KandinskyOutput;
import kotlin.jvm.internal.A;

public final class g extends q {
    public final KandinskyOutput a;

    public g(KandinskyOutput kandinskyOutput0) {
        A.checkNotNullParameter(kandinskyOutput0, "kandinskyOutput");
        super(0);
        this.a = kandinskyOutput0;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof g ? A.areEqual(this.a, ((g)object0).a) : false;
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public final String toString() {
        return "FinishSavePhoto(kandinskyOutput=" + this.a + ")";
    }
}


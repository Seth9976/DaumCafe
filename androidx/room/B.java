package androidx.room;

import U7.l;
import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class b implements l {
    public final String b;

    public b(String s) {
        super();
        this.b = s;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((Throwable)object0));
    }

    public final Void invoke(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "error");
        throw new IllegalStateException(j0.r(new StringBuilder("Unable to open database \'"), this.b, "\'. Was a proper path / name used in Room\'s database builder?"), throwable0);
    }
}


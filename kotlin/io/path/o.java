package kotlin.io.path;

import Fa.Y;
import U7.l;
import U7.q;
import java.nio.file.Path;
import java.util.ArrayList;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class o implements l {
    public final ArrayList b;
    public final q c;
    public final Path d;
    public final Path e;
    public final Path f;
    public final q g;

    public o(ArrayList arrayList0, q q0, Path path0, Path path1, Path path2, q q1) {
        super();
        this.b = arrayList0;
        this.c = q0;
        this.d = path0;
        this.e = path1;
        this.f = path2;
        this.g = q1;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        A.checkNotNullParameter(((e)object0), "$this$visitFileTree");
        ((f)(((e)object0))).onPreVisitDirectory(new p(this.b, this.c, this.d, this.e, this.f, this.g));
        ((f)(((e)object0))).onVisitFile(new kotlin.io.path.PathsKt__PathRecursiveFunctionsKt.copyToRecursively.5.2(this.b, this.c, this.d, this.e, this.f, this.g));
        ((f)(((e)object0))).onVisitFileFailed(new kotlin.io.path.PathsKt__PathRecursiveFunctionsKt.copyToRecursively.5.3(this.g, this.d, this.e, this.f));
        ((f)(((e)object0))).onPostVisitDirectory(new Y(this.b, this.g, this.d, this.e, this.f, 2));
        return L.INSTANCE;
    }
}


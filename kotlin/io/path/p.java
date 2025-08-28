package kotlin.io.path;

import U7.q;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import kotlin.jvm.internal.A;

public final class p implements U7.p {
    public final ArrayList b;
    public final q c;
    public final Path d;
    public final Path e;
    public final Path f;
    public final q g;

    public p(ArrayList arrayList0, q q0, Path path0, Path path1, Path path2, q q1) {
        super();
        this.b = arrayList0;
        this.c = q0;
        this.d = path0;
        this.e = path1;
        this.f = path2;
        this.g = q1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        A.checkNotNullParameter(((Path)object0), "directory");
        A.checkNotNullParameter(((BasicFileAttributes)object1), "attributes");
        ArrayList arrayList0 = this.b;
        Object object2 = PathsKt__PathRecursiveFunctionsKt.b(arrayList0, this.c, this.d, this.e, this.f, this.g, ((Path)object0));
        if(object2 == FileVisitResult.CONTINUE) {
            arrayList0.add(((Path)object0));
        }
        return object2;
    }
}


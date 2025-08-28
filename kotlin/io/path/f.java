package kotlin.io.path;

import U7.p;
import java.nio.file.FileVisitor;
import kotlin.jvm.internal.A;

public final class f implements e {
    public p a;
    public p b;
    public p c;
    public p d;
    public boolean e;

    public f() {
        super();
    }

    public final void a() {
        if(this.e) {
            throw new IllegalStateException("This builder was already built");
        }
    }

    public static void b(Object object0, String s) {
        if(object0 != null) {
            throw new IllegalStateException(s + " was already defined");
        }
    }

    public final FileVisitor build() {
        this.a();
        this.e = true;
        return new g(this.a, this.b, this.c, this.d);
    }

    @Override  // kotlin.io.path.e
    public void onPostVisitDirectory(p p0) {
        A.checkNotNullParameter(p0, "function");
        this.a();
        f.b(this.d, "onPostVisitDirectory");
        this.d = p0;
    }

    @Override  // kotlin.io.path.e
    public void onPreVisitDirectory(p p0) {
        A.checkNotNullParameter(p0, "function");
        this.a();
        f.b(this.a, "onPreVisitDirectory");
        this.a = p0;
    }

    @Override  // kotlin.io.path.e
    public void onVisitFile(p p0) {
        A.checkNotNullParameter(p0, "function");
        this.a();
        f.b(this.b, "onVisitFile");
        this.b = p0;
    }

    @Override  // kotlin.io.path.e
    public void onVisitFileFailed(p p0) {
        A.checkNotNullParameter(p0, "function");
        this.a();
        f.b(this.c, "onVisitFileFailed");
        this.c = p0;
    }
}


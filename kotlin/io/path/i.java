package kotlin.io.path;

import java.nio.file.Path;
import java.util.Iterator;
import kotlin.jvm.internal.A;

public final class i {
    public final Path a;
    public final Object b;
    public final i c;
    public Iterator d;

    public i(Path path0, Object object0, i i0) {
        A.checkNotNullParameter(path0, "path");
        super();
        this.a = path0;
        this.b = object0;
        this.c = i0;
    }

    public final Iterator getContentIterator() {
        return this.d;
    }

    public final Object getKey() {
        return this.b;
    }

    public final i getParent() {
        return this.c;
    }

    public final Path getPath() {
        return this.a;
    }

    public final void setContentIterator(Iterator iterator0) {
        this.d = iterator0;
    }
}


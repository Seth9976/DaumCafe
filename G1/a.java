package g1;

import android.graphics.Path;
import android.os.Build.VERSION;
import androidx.graphics.path.PathIterator.ConicEvaluation;
import androidx.graphics.path.PathIteratorPreApi34Impl;
import androidx.graphics.path.PathSegment.Type;
import java.util.Iterator;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class a implements V7.a, Iterator {
    public final Path b;
    public final PathIterator.ConicEvaluation c;
    public final float d;
    public final e e;

    public a(Path path0, PathIterator.ConicEvaluation pathIterator$ConicEvaluation0, float f) {
        A.checkNotNullParameter(path0, "path");
        A.checkNotNullParameter(pathIterator$ConicEvaluation0, "conicEvaluation");
        super();
        this.b = path0;
        this.c = pathIterator$ConicEvaluation0;
        this.d = f;
        b b0 = Build.VERSION.SDK_INT >= 34 ? new b(path0, pathIterator$ConicEvaluation0, f) : new PathIteratorPreApi34Impl(path0, pathIterator$ConicEvaluation0, f);
        this.e = b0;
    }

    public a(Path path0, PathIterator.ConicEvaluation pathIterator$ConicEvaluation0, float f, int v, s s0) {
        if((v & 2) != 0) {
            pathIterator$ConicEvaluation0 = PathIterator.ConicEvaluation.AsQuadratics;
        }
        if((v & 4) != 0) {
            f = 0.25f;
        }
        this(path0, pathIterator$ConicEvaluation0, f);
    }

    public final int calculateSize(boolean z) {
        return this.e.calculateSize(z);
    }

    public static int calculateSize$default(a a0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = true;
        }
        return a0.calculateSize(z);
    }

    public final PathIterator.ConicEvaluation getConicEvaluation() {
        return this.c;
    }

    public final Path getPath() {
        return this.b;
    }

    public final float getTolerance() {
        return this.d;
    }

    @Override
    public boolean hasNext() {
        return this.e.hasNext();
    }

    public final PathSegment.Type next(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "points");
        return a.next$default(this, arr_f, 0, 2, null);
    }

    public final PathSegment.Type next(float[] arr_f, int v) {
        A.checkNotNullParameter(arr_f, "points");
        return this.e.next(arr_f, v);
    }

    public g next() {
        return this.e.next();
    }

    @Override
    public Object next() {
        return this.next();
    }

    public static PathSegment.Type next$default(a a0, float[] arr_f, int v, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = 0;
        }
        return a0.next(arr_f, v);
    }

    public final PathSegment.Type peek() {
        return this.e.peek();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}


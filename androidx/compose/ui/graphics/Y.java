package androidx.compose.ui.graphics;

import O.i;
import O.j;
import android.graphics.Path;
import android.graphics.PathMeasure;
import kotlin.jvm.internal.A;

public final class y implements a1 {
    public final PathMeasure a;
    public float[] b;
    public float[] c;

    public y(PathMeasure pathMeasure0) {
        super();
        this.a = pathMeasure0;
    }

    @Override  // androidx.compose.ui.graphics.a1
    public float getLength() {
        return this.a.getLength();
    }

    @Override  // androidx.compose.ui.graphics.a1
    public long getPosition-tuRUvjQ(float f) {
        if(this.b == null) {
            this.b = new float[2];
        }
        if(this.c == null) {
            this.c = new float[2];
        }
        if(this.a.getPosTan(f, this.b, this.c)) {
            float[] arr_f = this.b;
            A.checkNotNull(arr_f);
            float f1 = arr_f[0];
            float[] arr_f1 = this.b;
            A.checkNotNull(arr_f1);
            return j.Offset(f1, arr_f1[1]);
        }
        return i.Companion.getUnspecified-F1C5BW0();
    }

    @Override  // androidx.compose.ui.graphics.a1
    public boolean getSegment(float f, float f1, U0 u00, boolean z) {
        if(!(u00 instanceof r)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path0 = ((r)u00).getInternalPath();
        return this.a.getSegment(f, f1, path0, z);
    }

    @Override  // androidx.compose.ui.graphics.a1
    public long getTangent-tuRUvjQ(float f) {
        if(this.b == null) {
            this.b = new float[2];
        }
        if(this.c == null) {
            this.c = new float[2];
        }
        if(this.a.getPosTan(f, this.b, this.c)) {
            float[] arr_f = this.c;
            A.checkNotNull(arr_f);
            float f1 = arr_f[0];
            float[] arr_f1 = this.c;
            A.checkNotNull(arr_f1);
            return j.Offset(f1, arr_f1[1]);
        }
        return i.Companion.getUnspecified-F1C5BW0();
    }

    @Override  // androidx.compose.ui.graphics.a1
    public void setPath(U0 u00, boolean z) {
        Path path0;
        if(u00 == null) {
            path0 = null;
        }
        else {
            if(!(u00 instanceof r)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            path0 = ((r)u00).getInternalPath();
        }
        this.a.setPath(path0, z);
    }
}


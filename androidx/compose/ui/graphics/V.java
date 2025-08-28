package androidx.compose.ui.graphics;

import android.graphics.Path;
import g1.a;
import kotlin.NoWhenBranchMatchedException;

public final class v implements Z0 {
    public final U0 b;
    public final PathIterator.ConicEvaluation c;
    public final float d;
    public final float[] e;
    public final a f;

    public v(U0 u00, PathIterator.ConicEvaluation pathIterator$ConicEvaluation0, float f) {
        super();
        androidx.graphics.path.PathIterator.ConicEvaluation pathIterator$ConicEvaluation1;
        this.b = u00;
        this.c = pathIterator$ConicEvaluation0;
        this.d = f;
        this.e = new float[8];
        U0 u01 = this.getPath();
        if(!(u01 instanceof r)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path0 = ((r)u01).getInternalPath();
        switch(u.$EnumSwitchMapping$0[this.getConicEvaluation().ordinal()]) {
            case 1: {
                pathIterator$ConicEvaluation1 = androidx.graphics.path.PathIterator.ConicEvaluation.AsConic;
                break;
            }
            case 2: {
                pathIterator$ConicEvaluation1 = androidx.graphics.path.PathIterator.ConicEvaluation.AsQuadratics;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        this.f = new a(path0, pathIterator$ConicEvaluation1, this.getTolerance());
    }

    @Override  // androidx.compose.ui.graphics.Z0
    public int calculateSize(boolean z) {
        return this.f.calculateSize(z);
    }

    @Override  // androidx.compose.ui.graphics.Z0
    public PathIterator.ConicEvaluation getConicEvaluation() {
        return this.c;
    }

    @Override  // androidx.compose.ui.graphics.Z0
    public U0 getPath() {
        return this.b;
    }

    @Override  // androidx.compose.ui.graphics.Z0
    public float getTolerance() {
        return this.d;
    }

    @Override  // androidx.compose.ui.graphics.Z0
    public boolean hasNext() {
        return this.f.hasNext();
    }

    @Override  // androidx.compose.ui.graphics.Z0
    public PathSegment.Type next(float[] arr_f, int v) {
        return x.access$toPathSegmentType(this.f.next(arr_f, v));
    }

    @Override  // androidx.compose.ui.graphics.Z0
    public d1 next() {
        float[] arr_f2;
        float[] arr_f = this.e;
        PathSegment.Type pathSegment$Type0 = x.access$toPathSegmentType(this.f.next(arr_f, 0));
        if(pathSegment$Type0 == PathSegment.Type.Done) {
            return e1.getDoneSegment();
        }
        if(pathSegment$Type0 == PathSegment.Type.Close) {
            return e1.getCloseSegment();
        }
        switch(u.$EnumSwitchMapping$1[pathSegment$Type0.ordinal()]) {
            case 1: {
                arr_f2 = new float[]{arr_f[0], arr_f[1]};
                return pathSegment$Type0 == PathSegment.Type.Conic ? new d1(pathSegment$Type0, arr_f2, arr_f[6]) : new d1(pathSegment$Type0, arr_f2, 0.0f);
            }
            case 2: {
                arr_f2 = new float[]{arr_f[0], arr_f[1], arr_f[2], arr_f[3]};
                return pathSegment$Type0 == PathSegment.Type.Conic ? new d1(pathSegment$Type0, arr_f2, arr_f[6]) : new d1(pathSegment$Type0, arr_f2, 0.0f);
            }
            case 3: {
                arr_f2 = new float[]{arr_f[0], arr_f[1], arr_f[2], arr_f[3], arr_f[4], arr_f[5]};
                return pathSegment$Type0 == PathSegment.Type.Conic ? new d1(pathSegment$Type0, arr_f2, arr_f[6]) : new d1(pathSegment$Type0, arr_f2, 0.0f);
            }
            case 4: {
                arr_f2 = new float[]{arr_f[0], arr_f[1], arr_f[2], arr_f[3], arr_f[4], arr_f[5]};
                return pathSegment$Type0 == PathSegment.Type.Conic ? new d1(pathSegment$Type0, arr_f2, arr_f[6]) : new d1(pathSegment$Type0, arr_f2, 0.0f);
            }
            case 5: {
                arr_f2 = new float[]{arr_f[0], arr_f[1], arr_f[2], arr_f[3], arr_f[4], arr_f[5], arr_f[6], arr_f[7]};
                return pathSegment$Type0 == PathSegment.Type.Conic ? new d1(pathSegment$Type0, arr_f2, arr_f[6]) : new d1(pathSegment$Type0, arr_f2, 0.0f);
            }
            default: {
                float[] arr_f1 = new float[0];
                return pathSegment$Type0 == PathSegment.Type.Conic ? new d1(pathSegment$Type0, arr_f1, arr_f[6]) : new d1(pathSegment$Type0, arr_f1, 0.0f);
            }
        }
    }

    @Override
    public Object next() {
        return this.next();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}


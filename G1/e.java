package g1;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.graphics.path.PathIterator.ConicEvaluation;
import androidx.graphics.path.PathSegment.Type;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public abstract class e {
    public final Path a;
    public final PathIterator.ConicEvaluation b;
    public final float c;
    public final float[] d;

    static {
        new c(null);
        System.loadLibrary("androidx.graphics.path");
    }

    public e(Path path0, PathIterator.ConicEvaluation pathIterator$ConicEvaluation0, float f) {
        A.checkNotNullParameter(path0, "path");
        A.checkNotNullParameter(pathIterator$ConicEvaluation0, "conicEvaluation");
        super();
        this.a = path0;
        this.b = pathIterator$ConicEvaluation0;
        this.c = f;
        this.d = new float[8];
    }

    public e(Path path0, PathIterator.ConicEvaluation pathIterator$ConicEvaluation0, float f, int v, s s0) {
        if((v & 2) != 0) {
            pathIterator$ConicEvaluation0 = PathIterator.ConicEvaluation.AsQuadratics;
        }
        if((v & 4) != 0) {
            f = 0.25f;
        }
        this(path0, pathIterator$ConicEvaluation0, f);
    }

    public abstract int calculateSize(boolean arg1);

    public final PathIterator.ConicEvaluation getConicEvaluation() {
        return this.b;
    }

    public final Path getPath() {
        return this.a;
    }

    public final float getTolerance() {
        return this.c;
    }

    public abstract boolean hasNext();

    public abstract PathSegment.Type next(float[] arg1, int arg2);

    public final g next() {
        float[] arr_f = this.d;
        PathSegment.Type pathSegment$Type0 = this.next(arr_f, 0);
        if(pathSegment$Type0 == PathSegment.Type.Done) {
            return h.getDoneSegment();
        }
        if(pathSegment$Type0 == PathSegment.Type.Close) {
            return h.getCloseSegment();
        }
        float f = pathSegment$Type0 == PathSegment.Type.Conic ? arr_f[6] : 0.0f;
        switch(d.$EnumSwitchMapping$0[pathSegment$Type0.ordinal()]) {
            case 1: {
                return new g(pathSegment$Type0, new PointF[]{new PointF(arr_f[0], arr_f[1])}, f);
            }
            case 2: {
                return new g(pathSegment$Type0, new PointF[]{new PointF(arr_f[0], arr_f[1]), new PointF(arr_f[2], arr_f[3])}, f);
            }
            case 3: 
            case 4: {
                return new g(pathSegment$Type0, new PointF[]{new PointF(arr_f[0], arr_f[1]), new PointF(arr_f[2], arr_f[3]), new PointF(arr_f[4], arr_f[5])}, f);
            }
            case 5: {
                return new g(pathSegment$Type0, new PointF[]{new PointF(arr_f[0], arr_f[1]), new PointF(arr_f[2], arr_f[3]), new PointF(arr_f[4], arr_f[5]), new PointF(arr_f[6], arr_f[7])}, f);
            }
            default: {
                return new g(pathSegment$Type0, new PointF[0], f);
            }
        }
    }

    public static PathSegment.Type next$default(e e0, float[] arr_f, int v, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: next");
        }
        if((v1 & 2) != 0) {
            v = 0;
        }
        return e0.next(arr_f, v);
    }

    public abstract PathSegment.Type peek();
}


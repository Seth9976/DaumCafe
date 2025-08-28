package g1;

import android.graphics.Path;
import android.graphics.PathIterator;
import androidx.graphics.path.ConicConverter;
import androidx.graphics.path.PathIterator.ConicEvaluation;
import androidx.graphics.path.PathSegment.Type;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class b extends e {
    public final PathIterator e;
    public final ConicConverter f;

    public b(Path path0, PathIterator.ConicEvaluation pathIterator$ConicEvaluation0, float f) {
        A.checkNotNullParameter(path0, "path");
        A.checkNotNullParameter(pathIterator$ConicEvaluation0, "conicEvaluation");
        super(path0, pathIterator$ConicEvaluation0, f);
        PathIterator pathIterator0 = path0.getPathIterator();
        A.checkNotNullExpressionValue(pathIterator0, "path.pathIterator");
        this.e = pathIterator0;
        this.f = new ConicConverter();
    }

    public b(Path path0, PathIterator.ConicEvaluation pathIterator$ConicEvaluation0, float f, int v, s s0) {
        if((v & 2) != 0) {
            pathIterator$ConicEvaluation0 = PathIterator.ConicEvaluation.AsQuadratics;
        }
        if((v & 4) != 0) {
            f = 0.25f;
        }
        this(path0, pathIterator$ConicEvaluation0, f);
    }

    @Override  // g1.e
    public int calculateSize(boolean z) {
        boolean z1 = z && this.getConicEvaluation() == PathIterator.ConicEvaluation.AsQuadratics;
        PathIterator pathIterator0 = this.getPath().getPathIterator();
        A.checkNotNullExpressionValue(pathIterator0, "path.pathIterator");
        float[] arr_f = new float[8];
        int v = 0;
        while(pathIterator0.hasNext()) {
            if(pathIterator0.next(arr_f, 0) == 3 && z1) {
                ConicConverter.convert$default(this.f, arr_f, arr_f[6], this.getTolerance(), 0, 8, null);
                v += this.f.getQuadraticCount();
            }
            else {
                ++v;
            }
        }
        return v;
    }

    @Override  // g1.e
    public boolean hasNext() {
        return this.e.hasNext();
    }

    @Override  // g1.e
    public PathSegment.Type next(float[] arr_f, int v) {
        A.checkNotNullParameter(arr_f, "points");
        ConicConverter conicConverter0 = this.f;
        if(conicConverter0.getCurrentQuadratic() < conicConverter0.getQuadraticCount()) {
            conicConverter0.nextQuadratic(arr_f, v);
            return PathSegment.Type.Quadratic;
        }
        PathSegment.Type pathSegment$Type0 = f.access$platformToAndroidXSegmentType(this.e.next(arr_f, v));
        if(pathSegment$Type0 == PathSegment.Type.Conic && this.getConicEvaluation() == PathIterator.ConicEvaluation.AsQuadratics) {
            conicConverter0.convert(arr_f, arr_f[v + 6], this.getTolerance(), v);
            if(conicConverter0.getQuadraticCount() > 0) {
                conicConverter0.nextQuadratic(arr_f, v);
            }
            return PathSegment.Type.Quadratic;
        }
        return pathSegment$Type0;
    }

    @Override  // g1.e
    public PathSegment.Type peek() {
        return f.access$platformToAndroidXSegmentType(this.e.peek());
    }
}


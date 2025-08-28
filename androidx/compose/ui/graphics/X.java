package androidx.compose.ui.graphics;

import kotlin.NoWhenBranchMatchedException;

public abstract class x {
    public static final Z0 PathIterator(U0 u00, PathIterator.ConicEvaluation pathIterator$ConicEvaluation0, float f) {
        return new v(u00, pathIterator$ConicEvaluation0, f);
    }

    public static Z0 PathIterator$default(U0 u00, PathIterator.ConicEvaluation pathIterator$ConicEvaluation0, float f, int v, Object object0) {
        if((v & 2) != 0) {
            pathIterator$ConicEvaluation0 = PathIterator.ConicEvaluation.AsQuadratics;
        }
        if((v & 4) != 0) {
            f = 0.25f;
        }
        return x.PathIterator(u00, pathIterator$ConicEvaluation0, f);
    }

    public static final PathSegment.Type access$toPathSegmentType(androidx.graphics.path.PathSegment.Type pathSegment$Type0) {
        switch(w.$EnumSwitchMapping$0[pathSegment$Type0.ordinal()]) {
            case 1: {
                return PathSegment.Type.Move;
            }
            case 2: {
                return PathSegment.Type.Line;
            }
            case 3: {
                return PathSegment.Type.Quadratic;
            }
            case 4: {
                return PathSegment.Type.Conic;
            }
            case 5: {
                return PathSegment.Type.Cubic;
            }
            case 6: {
                return PathSegment.Type.Close;
            }
            case 7: {
                return PathSegment.Type.Done;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}


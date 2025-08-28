package g1;

import B.e;
import android.graphics.PointF;
import androidx.graphics.path.PathSegment.Type;
import java.util.Arrays;
import kotlin.jvm.internal.A;

public final class g {
    public final PathSegment.Type a;
    public final PointF[] b;
    public final float c;

    public g(PathSegment.Type pathSegment$Type0, PointF[] arr_pointF, float f) {
        A.checkNotNullParameter(pathSegment$Type0, "type");
        A.checkNotNullParameter(arr_pointF, "points");
        super();
        this.a = pathSegment$Type0;
        this.b = arr_pointF;
        this.c = f;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        Class class0 = object0 == null ? null : object0.getClass();
        if(!A.areEqual(g.class, class0)) {
            return false;
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type androidx.graphics.path.PathSegment");
        if(this.a != ((g)object0).a) {
            return false;
        }
        return Arrays.equals(this.b, ((g)object0).b) ? this.c == ((g)object0).c : false;
    }

    public final PointF[] getPoints() {
        return this.b;
    }

    public final PathSegment.Type getType() {
        return this.a;
    }

    public final float getWeight() {
        return this.c;
    }

    @Override
    public int hashCode() {
        int v = Arrays.hashCode(this.b);
        return Float.hashCode(this.c) + (this.a.hashCode() * 0x1F + v) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("PathSegment(type=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", points=");
        String s = Arrays.toString(this.b);
        A.checkNotNullExpressionValue(s, "toString(this)");
        stringBuilder0.append(s);
        stringBuilder0.append(", weight=");
        return e.q(stringBuilder0, this.c, ')');
    }
}


package androidx.compose.ui.graphics;

import B.e;
import java.util.Arrays;
import kotlin.jvm.internal.A;

public final class d1 {
    public final PathSegment.Type a;
    public final float[] b;
    public final float c;

    public d1(PathSegment.Type pathSegment$Type0, float[] arr_f, float f) {
        super();
        this.a = pathSegment$Type0;
        this.b = arr_f;
        this.c = f;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            if(d1.class != class0 || this.a != ((d1)object0).a) {
                return false;
            }
            return Arrays.equals(this.b, ((d1)object0).b) ? this.c == ((d1)object0).c : false;
        }
        return false;
    }

    public final float[] getPoints() {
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
        return Float.hashCode(this.c) + (v + this.a.hashCode() * 0x1F) * 0x1F;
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


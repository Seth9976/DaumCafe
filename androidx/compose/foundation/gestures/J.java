package androidx.compose.foundation.gestures;

import U7.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.U;
import kotlinx.coroutines.r;

public final class j {
    public static final int $stable = 8;
    public final a a;
    public final r b;

    public j(a a0, r r0) {
        super();
        this.a = a0;
        this.b = r0;
    }

    public final r getContinuation() {
        return this.b;
    }

    public final a getCurrentBounds() {
        return this.a;
    }

    @Override
    public String toString() {
        String s2;
        r r0 = this.b;
        U u0 = (U)r0.getContext().get(U.Key);
        String s = u0 == null ? null : u0.getName();
        StringBuilder stringBuilder0 = new StringBuilder("Request@");
        String s1 = Integer.toString(this.hashCode(), 16);
        A.checkNotNullExpressionValue(s1, "toString(this, checkRadix(radix))");
        stringBuilder0.append(s1);
        if(s == null) {
            s2 = "(";
        }
        else {
            s2 = "[" + s + "](";
            if(s2 == null) {
                s2 = "(";
            }
        }
        stringBuilder0.append(s2);
        stringBuilder0.append("currentBounds()=");
        stringBuilder0.append(this.a.invoke());
        stringBuilder0.append(", continuation=");
        stringBuilder0.append(r0);
        stringBuilder0.append(')');
        return stringBuilder0.toString();
    }
}


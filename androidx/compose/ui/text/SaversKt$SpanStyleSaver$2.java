package androidx.compose.ui.text;

import U7.l;
import androidx.compose.runtime.saveable.i;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.u1;
import androidx.compose.ui.text.font.H;
import androidx.compose.ui.text.font.J;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.style.G;
import androidx.compose.ui.text.style.b;
import androidx.compose.ui.text.style.z;
import f0.g;
import g0.D;
import g0.E;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Landroidx/compose/ui/text/S;", "invoke", "(Ljava/lang/Object;)Landroidx/compose/ui/text/S;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SaversKt.SpanStyleSaver.2 extends Lambda implements l {
    public static final SaversKt.SpanStyleSaver.2 INSTANCE;

    static {
        SaversKt.SpanStyleSaver.2.INSTANCE = new SaversKt.SpanStyleSaver.2();
    }

    public SaversKt.SpanStyleSaver.2() {
        super(1);
    }

    public final S invoke(Object object0) {
        z z0;
        b0 b01;
        g g1;
        G g0;
        b b0;
        E e1;
        T t0;
        E e0;
        b0 b00;
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        Object object1 = ((List)object0).get(0);
        a0 a00 = b0.Companion;
        i i0 = Q.getSaver(a00);
        if(A.areEqual(object1, Boolean.FALSE) && !(i0 instanceof v)) {
            b00 = null;
        }
        else if(object1 != null) {
            b00 = (b0)i0.restore(object1);
        }
        else {
            b00 = null;
        }
        A.checkNotNull(b00);
        long v = b00.unbox-impl();
        Object object2 = ((List)object0).get(1);
        D d0 = E.Companion;
        i i1 = Q.getSaver(d0);
        if(A.areEqual(object2, Boolean.FALSE) && !(i1 instanceof v)) {
            e0 = null;
        }
        else if(object2 != null) {
            e0 = (E)i1.restore(object2);
        }
        else {
            e0 = null;
        }
        A.checkNotNull(e0);
        long v1 = e0.unbox-impl();
        Object object3 = ((List)object0).get(2);
        i i2 = Q.getSaver(T.Companion);
        if(A.areEqual(object3, Boolean.FALSE) && !(i2 instanceof v)) {
            t0 = null;
        }
        else if(object3 != null) {
            t0 = (T)i2.restore(object3);
        }
        else {
            t0 = null;
        }
        Object object4 = ((List)object0).get(3);
        H h0 = object4 == null ? null : ((H)object4);
        Object object5 = ((List)object0).get(4);
        J j0 = object5 == null ? null : ((J)object5);
        Object object6 = ((List)object0).get(6);
        String s = object6 == null ? null : ((String)object6);
        Object object7 = ((List)object0).get(7);
        i i3 = Q.getSaver(d0);
        if(A.areEqual(object7, Boolean.FALSE) && !(i3 instanceof v)) {
            e1 = null;
        }
        else if(object7 != null) {
            e1 = (E)i3.restore(object7);
        }
        else {
            e1 = null;
        }
        A.checkNotNull(e1);
        long v2 = e1.unbox-impl();
        Object object8 = ((List)object0).get(8);
        i i4 = Q.getSaver(b.Companion);
        if(A.areEqual(object8, Boolean.FALSE) && !(i4 instanceof v)) {
            b0 = null;
        }
        else if(object8 != null) {
            b0 = (b)i4.restore(object8);
        }
        else {
            b0 = null;
        }
        Object object9 = ((List)object0).get(9);
        i i5 = Q.getSaver(G.Companion);
        if(A.areEqual(object9, Boolean.FALSE) && !(i5 instanceof v)) {
            g0 = null;
        }
        else if(object9 != null) {
            g0 = (G)i5.restore(object9);
        }
        else {
            g0 = null;
        }
        Object object10 = ((List)object0).get(10);
        i i6 = Q.getSaver(g.Companion);
        if(A.areEqual(object10, Boolean.FALSE) && !(i6 instanceof v)) {
            g1 = null;
        }
        else if(object10 != null) {
            g1 = (g)i6.restore(object10);
        }
        else {
            g1 = null;
        }
        Object object11 = ((List)object0).get(11);
        i i7 = Q.getSaver(a00);
        if(A.areEqual(object11, Boolean.FALSE) && !(i7 instanceof v)) {
            b01 = null;
        }
        else if(object11 != null) {
            b01 = (b0)i7.restore(object11);
        }
        else {
            b01 = null;
        }
        A.checkNotNull(b01);
        long v3 = b01.unbox-impl();
        Object object12 = ((List)object0).get(12);
        i i8 = Q.getSaver(z.Companion);
        if(A.areEqual(object12, Boolean.FALSE) && !(i8 instanceof v)) {
            z0 = null;
        }
        else if(object12 != null) {
            z0 = (z)i8.restore(object12);
        }
        else {
            z0 = null;
        }
        Object object13 = ((List)object0).get(13);
        i i9 = Q.getSaver(u1.Companion);
        if(A.areEqual(object13, Boolean.FALSE) && !(i9 instanceof v)) {
            return new S(v, v1, t0, h0, j0, null, s, v2, b0, g0, g1, v3, z0, null, null, null, 0xC020, null);
        }
        return object13 == null ? new S(v, v1, t0, h0, j0, null, s, v2, b0, g0, g1, v3, z0, null, null, null, 0xC020, null) : new S(v, v1, t0, h0, j0, null, s, v2, b0, g0, g1, v3, z0, ((u1)i9.restore(object13)), null, null, 0xC020, null);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(object0);
    }
}


package com.kakao.kandinsky.crop.math;

import O.i;
import O.j;
import O.l;
import androidx.compose.ui.contentcapture.a;
import com.kakao.kandinsky.crop.contract.TouchCirclePoint;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0002\u0012\u0006\u0010\u0006\u001A\u00020\u0002\u00A2\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001A\u00020\u00002\u0006\u0010\t\u001A\u00020\u0002\u00F8\u0001\u0000\u00A2\u0006\u0004\b\n\u0010\u000BJ\r\u0010\r\u001A\u00020\u0000\u00A2\u0006\u0004\b\r\u0010\u000EJ\r\u0010\u0010\u001A\u00020\u000F\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0015\u001A\u00020\u00142\u0006\u0010\u0013\u001A\u00020\u0012\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0019\u001A\u00020\u0002H\u00C6\u0003\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u001B\u001A\u00020\u0002H\u00C6\u0003\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\u0004\b\u001A\u0010\u0018J\u0016\u0010\u001D\u001A\u00020\u0002H\u00C6\u0003\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\u0004\b\u001C\u0010\u0018J\u0016\u0010\u001F\u001A\u00020\u0002H\u00C6\u0003\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\u0004\b\u001E\u0010\u0018J;\u0010\"\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0004\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00022\b\b\u0002\u0010\u0006\u001A\u00020\u0002H\u00C6\u0001\u00F8\u0001\u0000\u00A2\u0006\u0004\b \u0010!J\u0010\u0010$\u001A\u00020#H\u00D6\u0001\u00A2\u0006\u0004\b$\u0010%J\u0010\u0010\'\u001A\u00020&H\u00D6\u0001\u00A2\u0006\u0004\b\'\u0010(J\u001A\u0010+\u001A\u00020*2\b\u0010)\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003\u00A2\u0006\u0004\b+\u0010,R\u001D\u0010\u0003\u001A\u00020\u00028\u0006\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\f\n\u0004\b\u0003\u0010-\u001A\u0004\b.\u0010\u0018R\u001D\u0010\u0004\u001A\u00020\u00028\u0006\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\f\n\u0004\b\u0004\u0010-\u001A\u0004\b/\u0010\u0018R\u001D\u0010\u0005\u001A\u00020\u00028\u0006\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\f\n\u0004\b\u0005\u0010-\u001A\u0004\b0\u0010\u0018R\u001D\u0010\u0006\u001A\u00020\u00028\u0006\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\f\n\u0004\b\u0006\u0010-\u001A\u0004\b1\u0010\u0018R\u0017\u00103\u001A\u0002028\u0006\u00A2\u0006\f\n\u0004\b3\u00104\u001A\u0004\b5\u00106R\u0017\u00107\u001A\u0002028\u0006\u00A2\u0006\f\n\u0004\b7\u00104\u001A\u0004\b8\u00106R\u0017\u00109\u001A\u0002028\u0006\u00A2\u0006\f\n\u0004\b9\u00104\u001A\u0004\b:\u00106R\u0017\u0010;\u001A\u0002028\u0006\u00A2\u0006\f\n\u0004\b;\u00104\u001A\u0004\b<\u00106R\u001D\u0010?\u001A\b\u0012\u0004\u0012\u00020>0=8\u0006\u00A2\u0006\f\n\u0004\b?\u0010@\u001A\u0004\bA\u0010BR\u0017\u0010D\u001A\u00020\u00028F\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0006\u001A\u0004\bC\u0010\u0018\u0082\u0002\u000B\n\u0005\b\u00A1\u001E0\u0001\n\u0002\b!\u00A8\u0006E"}, d2 = {"Lcom/kakao/kandinsky/crop/math/RectVertex;", "", "LO/i;", "topLeft", "topRight", "bottomRight", "bottomLeft", "<init>", "(JJJJLkotlin/jvm/internal/s;)V", "offset", "translate-k-4lQ0M", "(J)Lcom/kakao/kandinsky/crop/math/RectVertex;", "translate", "sorted", "()Lcom/kakao/kandinsky/crop/math/RectVertex;", "LO/l;", "toRect", "()LO/l;", "Lcom/kakao/kandinsky/crop/contract/TouchCirclePoint;", "point", "Lcom/kakao/kandinsky/crop/math/NamedVertex;", "toNamedVertex", "(Lcom/kakao/kandinsky/crop/contract/TouchCirclePoint;)Lcom/kakao/kandinsky/crop/math/NamedVertex;", "component1-F1C5BW0", "()J", "component1", "component2-F1C5BW0", "component2", "component3-F1C5BW0", "component3", "component4-F1C5BW0", "component4", "copy-zwwh4xc", "(JJJJ)Lcom/kakao/kandinsky/crop/math/RectVertex;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getTopLeft-F1C5BW0", "getTopRight-F1C5BW0", "getBottomRight-F1C5BW0", "getBottomLeft-F1C5BW0", "", "top", "F", "getTop", "()F", "left", "getLeft", "right", "getRight", "bottom", "getBottom", "", "Lcom/kakao/kandinsky/crop/math/Line;", "lines", "Ljava/util/List;", "getLines", "()Ljava/util/List;", "getCenter-F1C5BW0", "center", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class RectVertex {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[TouchCirclePoint.values().length];
            try {
                arr_v[TouchCirclePoint.TopLeft.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[TouchCirclePoint.TopRight.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[TouchCirclePoint.BottomRight.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[TouchCirclePoint.BottomLeft.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    public static final int $stable = 8;
    private final float bottom;
    private final long bottomLeft;
    private final long bottomRight;
    private final float left;
    private final List lines;
    private final float right;
    private final float top;
    private final long topLeft;
    private final long topRight;

    private RectVertex(long v, long v1, long v2, long v3) {
        super();
        this.topLeft = v;
        this.topRight = v1;
        this.bottomRight = v2;
        this.bottomLeft = v3;
        this.top = Math.min(i.getY-impl(v), i.getY-impl(v1));
        this.left = Math.min(i.getX-impl(v), i.getX-impl(v3));
        this.right = Math.max(i.getX-impl(v1), i.getX-impl(v2));
        this.bottom = Math.max(i.getY-impl(v3), i.getY-impl(v2));
        this.lines = h0.listOf(new Line[]{new Line(v, v3, null), new Line(v1, v2, null), new Line(v, v1, null), new Line(v3, v2, null)});
    }

    public RectVertex(long v, long v1, long v2, long v3, s s0) {
        this(v, v1, v2, v3);
    }

    public final long component1-F1C5BW0() {
        return this.topLeft;
    }

    public final long component2-F1C5BW0() {
        return this.topRight;
    }

    public final long component3-F1C5BW0() {
        return this.bottomRight;
    }

    public final long component4-F1C5BW0() {
        return this.bottomLeft;
    }

    public final RectVertex copy-zwwh4xc(long v, long v1, long v2, long v3) {
        return new RectVertex(v, v1, v2, v3, null);
    }

    public static RectVertex copy-zwwh4xc$default(RectVertex rectVertex0, long v, long v1, long v2, long v3, int v4, Object object0) {
        long v5 = (v4 & 1) == 0 ? v : rectVertex0.topLeft;
        long v6 = (v4 & 2) == 0 ? v1 : rectVertex0.topRight;
        long v7 = (v4 & 4) == 0 ? v2 : rectVertex0.bottomRight;
        return (v4 & 8) == 0 ? rectVertex0.copy-zwwh4xc(v5, v6, v7, v3) : rectVertex0.copy-zwwh4xc(v5, v6, v7, rectVertex0.bottomLeft);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof RectVertex)) {
            return false;
        }
        if(!i.equals-impl0(this.topLeft, ((RectVertex)object0).topLeft)) {
            return false;
        }
        if(!i.equals-impl0(this.topRight, ((RectVertex)object0).topRight)) {
            return false;
        }
        return i.equals-impl0(this.bottomRight, ((RectVertex)object0).bottomRight) ? i.equals-impl0(this.bottomLeft, ((RectVertex)object0).bottomLeft) : false;
    }

    public final float getBottom() {
        return this.bottom;
    }

    public final long getBottomLeft-F1C5BW0() {
        return this.bottomLeft;
    }

    public final long getBottomRight-F1C5BW0() {
        return this.bottomRight;
    }

    public final long getCenter-F1C5BW0() {
        return j.Offset((this.left + this.right) / 2.0f, (this.top + this.bottom) / 2.0f);
    }

    public final float getLeft() {
        return this.left;
    }

    public final List getLines() {
        return this.lines;
    }

    public final float getRight() {
        return this.right;
    }

    public final float getTop() {
        return this.top;
    }

    public final long getTopLeft-F1C5BW0() {
        return this.topLeft;
    }

    public final long getTopRight-F1C5BW0() {
        return this.topRight;
    }

    @Override
    public int hashCode() {
        return i.hashCode-impl(this.bottomLeft) + (i.hashCode-impl(this.bottomRight) + (i.hashCode-impl(this.topRight) + i.hashCode-impl(this.topLeft) * 0x1F) * 0x1F) * 0x1F;
    }

    public final RectVertex sorted() {
        Iterable iterable0 = h0.listOf(new i[]{i.box-impl(this.topLeft), i.box-impl(this.topRight), i.box-impl(this.bottomRight), i.box-impl(this.bottomLeft)});
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object0 = iterator0.next();
        float f;
        for(f = i.getX-impl(((i)object0).unbox-impl()); iterator0.hasNext(); f = Math.min(f, i.getX-impl(((i)object1).unbox-impl()))) {
            Object object1 = iterator0.next();
        }
        Iterator iterator1 = iterable0.iterator();
        if(!iterator1.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object2 = iterator1.next();
        float f1;
        for(f1 = i.getY-impl(((i)object2).unbox-impl()); iterator1.hasNext(); f1 = Math.min(f1, i.getY-impl(((i)object3).unbox-impl()))) {
            Object object3 = iterator1.next();
        }
        Iterator iterator2 = iterable0.iterator();
        if(!iterator2.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object4 = iterator2.next();
        float f2;
        for(f2 = i.getX-impl(((i)object4).unbox-impl()); iterator2.hasNext(); f2 = Math.max(f2, i.getX-impl(((i)object5).unbox-impl()))) {
            Object object5 = iterator2.next();
        }
        Iterator iterator3 = iterable0.iterator();
        if(!iterator3.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object6 = iterator3.next();
        float f3;
        for(f3 = i.getY-impl(((i)object6).unbox-impl()); iterator3.hasNext(); f3 = Math.max(f3, i.getY-impl(((i)object7).unbox-impl()))) {
            Object object7 = iterator3.next();
        }
        return new RectVertex(j.Offset(f, f1), j.Offset(f2, f1), j.Offset(f2, f3), j.Offset(f, f3), null);
    }

    public final NamedVertex toNamedVertex(TouchCirclePoint touchCirclePoint0) {
        A.checkNotNullParameter(touchCirclePoint0, "point");
        switch(WhenMappings.$EnumSwitchMapping$0[touchCirclePoint0.ordinal()]) {
            case 1: {
                List list0 = h0.listOf(new i[]{i.box-impl(this.topRight), i.box-impl(this.bottomLeft)});
                return new NamedVertex(this.bottomRight, this.topLeft, list0, null);
            }
            case 2: {
                List list1 = h0.listOf(new i[]{i.box-impl(this.topLeft), i.box-impl(this.bottomRight)});
                return new NamedVertex(this.bottomLeft, this.topRight, list1, null);
            }
            case 3: {
                List list2 = h0.listOf(new i[]{i.box-impl(this.bottomLeft), i.box-impl(this.topRight)});
                return new NamedVertex(this.topLeft, this.bottomRight, list2, null);
            }
            case 4: {
                List list3 = h0.listOf(new i[]{i.box-impl(this.topLeft), i.box-impl(this.bottomRight)});
                return new NamedVertex(this.topRight, this.bottomLeft, list3, null);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final l toRect() {
        Iterable iterable0 = h0.listOf(new i[]{i.box-impl(this.topLeft), i.box-impl(this.topRight), i.box-impl(this.bottomRight), i.box-impl(this.bottomLeft)});
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object0 = iterator0.next();
        float f;
        for(f = i.getX-impl(((i)object0).unbox-impl()); iterator0.hasNext(); f = Math.min(f, i.getX-impl(((i)object1).unbox-impl()))) {
            Object object1 = iterator0.next();
        }
        Iterator iterator1 = iterable0.iterator();
        if(!iterator1.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object2 = iterator1.next();
        float f1;
        for(f1 = i.getY-impl(((i)object2).unbox-impl()); iterator1.hasNext(); f1 = Math.min(f1, i.getY-impl(((i)object3).unbox-impl()))) {
            Object object3 = iterator1.next();
        }
        Iterator iterator2 = iterable0.iterator();
        if(!iterator2.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object4 = iterator2.next();
        float f2;
        for(f2 = i.getX-impl(((i)object4).unbox-impl()); iterator2.hasNext(); f2 = Math.max(f2, i.getX-impl(((i)object5).unbox-impl()))) {
            Object object5 = iterator2.next();
        }
        Iterator iterator3 = iterable0.iterator();
        if(!iterator3.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object6 = iterator3.next();
        float f3;
        for(f3 = i.getY-impl(((i)object6).unbox-impl()); iterator3.hasNext(); f3 = Math.max(f3, i.getY-impl(((i)object7).unbox-impl()))) {
            Object object7 = iterator3.next();
        }
        return new l(f, f1, f2, f3);
    }

    @Override
    public String toString() {
        String s = i.toString-impl(this.topLeft);
        String s1 = i.toString-impl(this.topRight);
        String s2 = i.toString-impl(this.bottomRight);
        String s3 = i.toString-impl(this.bottomLeft);
        return a.t(a.w("RectVertex(topLeft=", s, ", topRight=", s1, ", bottomRight="), s2, ", bottomLeft=", s3, ")");
    }

    public final RectVertex translate-k-4lQ0M(long v) {
        return new RectVertex(i.plus-MK-Hz9U(this.topLeft, v), i.plus-MK-Hz9U(this.topRight, v), i.plus-MK-Hz9U(this.bottomRight, v), i.plus-MK-Hz9U(this.bottomLeft, v), null);
    }
}


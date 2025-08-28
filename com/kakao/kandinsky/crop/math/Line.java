package com.kakao.kandinsky.crop.math;

import O.i;
import Z7.h;
import androidx.compose.ui.contentcapture.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 12\u00020\u0001:\u00011B\u001B\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001A\u0010\n\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001A\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u001D\u0010\u000E\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u000B\u001A\u00020\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0013\u001A\u00020\u00102\u0006\u0010\u000F\u001A\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J(\u0010\u0019\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u0014\u001A\u00020\u00022\f\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00000\u0015ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u001C\u001A\u00020\u0002HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001A\u0010\u001BJ\u0016\u0010\u001E\u001A\u00020\u0002HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001D\u0010\u001BJ\'\u0010!\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0004\u001A\u00020\u0002HÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\u001F\u0010 J\u0010\u0010#\u001A\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001A\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010\'J\u001A\u0010)\u001A\u00020\u00102\b\u0010(\u001A\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\u001D\u0010\u0003\u001A\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0003\u0010+\u001A\u0004\b,\u0010\u001BR\u001D\u0010\u0004\u001A\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0004\u0010+\u001A\u0004\b-\u0010\u001BR\u0014\u0010/\u001A\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100\u0082\u0002\u000B\n\u0005\b¡\u001E0\u0001\n\u0002\b!¨\u00062"}, d2 = {"Lcom/kakao/kandinsky/crop/math/Line;", "", "LO/i;", "start", "end", "<init>", "(JJLkotlin/jvm/internal/s;)V", "point", "getPerpendicularLine-PeaRLWg", "(J)LO/i;", "getPerpendicularLine", "line", "findIntersection-x-9fifI", "(Lcom/kakao/kandinsky/crop/math/Line;)LO/i;", "findIntersection", "offset", "", "inRange-k-4lQ0M", "(J)Z", "inRange", "target", "", "candidates", "findNearestIntersection-H5M4yMg", "(JLjava/util/List;)LO/i;", "findNearestIntersection", "component1-F1C5BW0", "()J", "component1", "component2-F1C5BW0", "component2", "copy-0a9Yr6o", "(JJ)Lcom/kakao/kandinsky/crop/math/Line;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "J", "getStart-F1C5BW0", "getEnd-F1C5BW0", "Lcom/kakao/kandinsky/crop/math/LinearEquation;", "equation", "Lcom/kakao/kandinsky/crop/math/LinearEquation;", "Companion", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class Line {
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/kakao/kandinsky/crop/math/Line$Companion;", "", "()V", "INTERSECT_THRESHOLD", "", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final int $stable = 0;
    public static final Companion Companion = null;
    private static final float INTERSECT_THRESHOLD = 0.1f;
    private final long end;
    private final LinearEquation equation;
    private final long start;

    static {
        Line.Companion = new Companion(null);
    }

    private Line(long v, long v1) {
        super();
        this.start = v;
        this.end = v1;
        this.equation = LinearEquation.Companion.from-0a9Yr6o(v, v1);
    }

    public Line(long v, long v1, int v2, s s0) {
        if((v2 & 1) != 0) {
            v = i.Companion.getZero-F1C5BW0();
        }
        if((v2 & 2) != 0) {
            v1 = i.Companion.getZero-F1C5BW0();
        }
        this(v, v1, null);
    }

    public Line(long v, long v1, s s0) {
        this(v, v1);
    }

    public final long component1-F1C5BW0() {
        return this.start;
    }

    public final long component2-F1C5BW0() {
        return this.end;
    }

    public final Line copy-0a9Yr6o(long v, long v1) {
        return new Line(v, v1, null);
    }

    public static Line copy-0a9Yr6o$default(Line line0, long v, long v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = line0.start;
        }
        if((v2 & 2) != 0) {
            v1 = line0.end;
        }
        return line0.copy-0a9Yr6o(v, v1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Line)) {
            return false;
        }
        return i.equals-impl0(this.start, ((Line)object0).start) ? i.equals-impl0(this.end, ((Line)object0).end) : false;
    }

    public final i findIntersection-x-9fifI(Line line0) {
        A.checkNotNullParameter(line0, "line");
        return this.equation.intersection-x-9fifI(line0.equation);
    }

    public final i findNearestIntersection-H5M4yMg(long v, List list0) {
        Object object0;
        A.checkNotNullParameter(list0, "candidates");
        ArrayList arrayList0 = new ArrayList();
        Iterator iterator0 = list0.iterator();
        while(true) {
            object0 = null;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object1 = iterator0.next();
            Line line0 = (Line)object1;
            i i0 = this.findIntersection-x-9fifI(line0);
            if(i0 != null) {
                long v1 = i0.unbox-impl();
                if(this.inRange-k-4lQ0M(v1) && line0.inRange-k-4lQ0M(v1)) {
                    object0 = i0;
                }
            }
            if(object0 != null) {
                arrayList0.add(object0);
            }
        }
        Iterator iterator1 = arrayList0.iterator();
        if(iterator1.hasNext()) {
            object0 = iterator1.next();
            if(iterator1.hasNext()) {
                float f = i.getDistance-impl(i.minus-MK-Hz9U(((i)object0).unbox-impl(), v));
                while(true) {
                    Object object2 = iterator1.next();
                    float f1 = i.getDistance-impl(i.minus-MK-Hz9U(((i)object2).unbox-impl(), v));
                    if(Float.compare(f, f1) > 0) {
                        object0 = object2;
                        f = f1;
                    }
                    if(!iterator1.hasNext()) {
                        break;
                    }
                }
            }
        }
        return (i)object0;
    }

    public final long getEnd-F1C5BW0() {
        return this.end;
    }

    public final i getPerpendicularLine-PeaRLWg(long v) {
        i i0 = this.equation.perpendicularIntersection-PeaRLWg(v);
        if(i0 != null) {
            Line line0 = new Line(v, i0.unbox-impl(), null);
            return this.inRange-k-4lQ0M(line0.end) ? i.box-impl(line0.end) : null;
        }
        return null;
    }

    public final long getStart-F1C5BW0() {
        return this.start;
    }

    @Override
    public int hashCode() {
        return i.hashCode-impl(this.end) + i.hashCode-impl(this.start) * 0x1F;
    }

    public final boolean inRange-k-4lQ0M(long v) {
        h h0 = Float.compare(i.getX-impl(this.start), i.getX-impl(this.end)) >= 0 ? Z7.A.rangeTo(i.getX-impl(this.end) - 0.1f, i.getX-impl(this.start) + 0.1f) : Z7.A.rangeTo(i.getX-impl(this.start) - 0.1f, i.getX-impl(this.end) + 0.1f);
        h h1 = i.getY-impl(this.start) < i.getY-impl(this.end) ? Z7.A.rangeTo(i.getY-impl(this.start) - 0.1f, i.getY-impl(this.end) + 0.1f) : Z7.A.rangeTo(i.getY-impl(this.end) - 0.1f, i.getY-impl(this.start) + 0.1f);
        return h0.contains(i.getX-impl(v)) && h1.contains(i.getY-impl(v));
    }

    @Override
    public String toString() {
        return a.r("Line(start=", i.toString-impl(this.start), ", end=", i.toString-impl(this.end), ")");
    }
}


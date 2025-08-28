package com.kakao.kandinsky.crop.math;

import O.i;
import androidx.compose.ui.contentcapture.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.widget.errorlayout.d;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0002\u0012\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u000B\u001A\u00020\u0002HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\r\u001A\u00020\u0002HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\nJ\u0016\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000E\u0010\u000FJ7\u0010\u0012\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0004\u001A\u00020\u00022\u000E\b\u0002\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0014\u001A\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001A\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001A\u0010\u001B\u001A\u00020\u001A2\b\u0010\u0019\u001A\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001B\u0010\u001CR\u001D\u0010\u0003\u001A\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0003\u0010\u001D\u001A\u0004\b\u001E\u0010\nR\u001D\u0010\u0004\u001A\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0004\u0010\u001D\u001A\u0004\b\u001F\u0010\nR\u001D\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010 \u001A\u0004\b!\u0010\u000F\u0082\u0002\u000B\n\u0002\b!\n\u0005\b¡\u001E0\u0001¨\u0006\""}, d2 = {"Lcom/kakao/kandinsky/crop/math/NamedVertex;", "", "LO/i;", "fixPoint", "movePoint", "", "others", "<init>", "(JJLjava/util/List;Lkotlin/jvm/internal/s;)V", "component1-F1C5BW0", "()J", "component1", "component2-F1C5BW0", "component2", "component3", "()Ljava/util/List;", "copy-Wko1d7g", "(JJLjava/util/List;)Lcom/kakao/kandinsky/crop/math/NamedVertex;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getFixPoint-F1C5BW0", "getMovePoint-F1C5BW0", "Ljava/util/List;", "getOthers", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class NamedVertex {
    public static final int $stable = 8;
    private final long fixPoint;
    private final long movePoint;
    private final List others;

    private NamedVertex(long v, long v1, List list0) {
        A.checkNotNullParameter(list0, "others");
        super();
        this.fixPoint = v;
        this.movePoint = v1;
        this.others = list0;
    }

    public NamedVertex(long v, long v1, List list0, s s0) {
        this(v, v1, list0);
    }

    public final long component1-F1C5BW0() {
        return this.fixPoint;
    }

    public final long component2-F1C5BW0() {
        return this.movePoint;
    }

    public final List component3() {
        return this.others;
    }

    public final NamedVertex copy-Wko1d7g(long v, long v1, List list0) {
        A.checkNotNullParameter(list0, "others");
        return new NamedVertex(v, v1, list0, null);
    }

    public static NamedVertex copy-Wko1d7g$default(NamedVertex namedVertex0, long v, long v1, List list0, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = namedVertex0.fixPoint;
        }
        if((v2 & 2) != 0) {
            v1 = namedVertex0.movePoint;
        }
        if((v2 & 4) != 0) {
            list0 = namedVertex0.others;
        }
        return namedVertex0.copy-Wko1d7g(v, v1, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof NamedVertex)) {
            return false;
        }
        if(!i.equals-impl0(this.fixPoint, ((NamedVertex)object0).fixPoint)) {
            return false;
        }
        return i.equals-impl0(this.movePoint, ((NamedVertex)object0).movePoint) ? A.areEqual(this.others, ((NamedVertex)object0).others) : false;
    }

    public final long getFixPoint-F1C5BW0() {
        return this.fixPoint;
    }

    public final long getMovePoint-F1C5BW0() {
        return this.movePoint;
    }

    public final List getOthers() {
        return this.others;
    }

    @Override
    public int hashCode() {
        return this.others.hashCode() + (i.hashCode-impl(this.movePoint) + i.hashCode-impl(this.fixPoint) * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        return d.d(a.w("NamedVertex(fixPoint=", i.toString-impl(this.fixPoint), ", movePoint=", i.toString-impl(this.movePoint), ", others="), this.others, ")");
    }
}


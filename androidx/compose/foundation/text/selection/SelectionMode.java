package androidx.compose.foundation.text.selection;

import O.i;
import O.l;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000B\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001E\u0010\n\u001A\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001A\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\"\u0010\u0010\u001A\u00020\r2\u0006\u0010\u000B\u001A\u00020\u00052\u0006\u0010\f\u001A\u00020\u0004H ø\u0001\u0000¢\u0006\u0004\b\u000E\u0010\u000FJ*\u0010\u0015\u001A\u00020\u00072\u0006\u0010\f\u001A\u00020\u00042\u0006\u0010\u0011\u001A\u00020\u00052\u0006\u0010\u0012\u001A\u00020\u0005H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014j\u0002\b\u0016j\u0002\b\u0017\u0082\u0002\u0007\n\u0005\b¡\u001E0\u0001¨\u0006\u0018"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionMode;", "", "<init>", "(Ljava/lang/String;I)V", "LO/l;", "LO/i;", "offset", "", "containsInclusive-Uv8p0NA", "(LO/l;J)Z", "containsInclusive", "position", "bounds", "", "compare-3MmeM6k$foundation_release", "(JLO/l;)I", "compare", "start", "end", "isSelected-2x9bVx0$foundation_release", "(LO/l;JJ)Z", "isSelected", "Vertical", "Horizontal", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public abstract class SelectionMode extends Enum {
    @Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J\"\u0010\t\u001A\u00020\u00062\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u0004H\u0010ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u0082\u0002\u0007\n\u0005\b¡\u001E0\u0001¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionMode$Horizontal;", "Landroidx/compose/foundation/text/selection/SelectionMode;", "LO/i;", "position", "LO/l;", "bounds", "", "compare-3MmeM6k$foundation_release", "(JLO/l;)I", "compare", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
    static final class Horizontal extends SelectionMode {
        public Horizontal(String s, int v) {
            super(s, v, null);
        }

        @Override  // androidx.compose.foundation.text.selection.SelectionMode
        public int compare-3MmeM6k$foundation_release(long v, l l0) {
            if(G.containsInclusive-Uv8p0NA(l0, v)) {
                return 0;
            }
            if(Float.compare(i.getX-impl(v), l0.getLeft()) < 0) {
                return -1;
            }
            return i.getY-impl(v) >= l0.getTop() || i.getX-impl(v) >= l0.getRight() ? 1 : -1;
        }
    }

    @Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J\"\u0010\t\u001A\u00020\u00062\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u0004H\u0010ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u0082\u0002\u0007\n\u0005\b¡\u001E0\u0001¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionMode$Vertical;", "Landroidx/compose/foundation/text/selection/SelectionMode;", "LO/i;", "position", "LO/l;", "bounds", "", "compare-3MmeM6k$foundation_release", "(JLO/l;)I", "compare", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
    static final class Vertical extends SelectionMode {
        public Vertical(String s, int v) {
            super(s, v, null);
        }

        @Override  // androidx.compose.foundation.text.selection.SelectionMode
        public int compare-3MmeM6k$foundation_release(long v, l l0) {
            if(G.containsInclusive-Uv8p0NA(l0, v)) {
                return 0;
            }
            if(Float.compare(i.getY-impl(v), l0.getTop()) < 0) {
                return -1;
            }
            return i.getX-impl(v) >= l0.getLeft() || i.getY-impl(v) >= l0.getBottom() ? 1 : -1;
        }
    }

    private static final SelectionMode[] $VALUES;
    public static final enum SelectionMode Horizontal;
    public static final enum SelectionMode Vertical;

    private static final SelectionMode[] $values() [...] // Inlined contents

    static {
        SelectionMode.Vertical = new Vertical("Vertical", 0);
        SelectionMode.Horizontal = new Horizontal("Horizontal", 1);
        SelectionMode.$VALUES = new SelectionMode[]{SelectionMode.Vertical, SelectionMode.Horizontal};
    }

    private SelectionMode(String s, int v) {
        super(s, v);
    }

    public SelectionMode(String s, int v, s s1) {
        this(s, v);
    }

    public abstract int compare-3MmeM6k$foundation_release(long arg1, l arg2);

    private final boolean containsInclusive-Uv8p0NA(l l0, long v) {
        float f = i.getX-impl(v);
        if(l0.getLeft() <= f && f <= l0.getRight()) {
            float f1 = i.getY-impl(v);
            return l0.getTop() <= f1 && f1 <= l0.getBottom();
        }
        return false;
    }

    public final boolean isSelected-2x9bVx0$foundation_release(l l0, long v, long v1) {
        int v2 = 1;
        if(!this.containsInclusive-Uv8p0NA(l0, v) && !this.containsInclusive-Uv8p0NA(l0, v1)) {
            int v3 = this.compare-3MmeM6k$foundation_release(v, l0);
            if(this.compare-3MmeM6k$foundation_release(v1, l0) <= 0) {
                v2 = 0;
            }
            return (v3 <= 0 ? 0 : 1) ^ v2;
        }
        return true;
    }

    public static SelectionMode valueOf(String s) {
        return (SelectionMode)Enum.valueOf(SelectionMode.class, s);
    }

    public static SelectionMode[] values() {
        return (SelectionMode[])SelectionMode.$VALUES.clone();
    }
}


package com.kakao.kandinsky.designsystem.common;

import androidx.compose.animation.j0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.b0;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B9\b\u0000\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0002\u0012\u0006\u0010\u0006\u001A\u00020\u0002\u0012\u0006\u0010\u0007\u001A\u00020\u0002\u0012\u0006\u0010\b\u001A\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00020\u000E2\u0006\u0010\f\u001A\u00020\u000B2\u0006\u0010\r\u001A\u00020\u000BH\u0001¢\u0006\u0004\b\u000F\u0010\u0010J%\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00020\u000E2\u0006\u0010\f\u001A\u00020\u000B2\u0006\u0010\r\u001A\u00020\u000BH\u0001¢\u0006\u0004\b\u0011\u0010\u0010J\u001A\u0010\u0013\u001A\u00020\u000B2\b\u0010\u0012\u001A\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000F\u0010\u0016\u001A\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001A\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u001A\u0010\u0004\u001A\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0004\u0010\u0018R\u001A\u0010\u0005\u001A\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u001A\u0010\u0006\u001A\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0006\u0010\u0018R\u001A\u0010\u0007\u001A\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u001A\u0010\b\u001A\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\b\u0010\u0018\u0082\u0002\u000B\n\u0005\b¡\u001E0\u0001\n\u0002\b!¨\u0006\u0019"}, d2 = {"Lcom/kakao/kandinsky/designsystem/common/KDToggleButtonColors;", "", "Landroidx/compose/ui/graphics/b0;", "containerColor", "contentColor", "disabledContainerColor", "disabledContentColor", "checkedContainerColor", "checkedContentColor", "<init>", "(JJJJJJLkotlin/jvm/internal/s;)V", "", "enabled", "checked", "Landroidx/compose/runtime/a2;", "containerColor$designsystem_release", "(ZZLandroidx/compose/runtime/o;I)Landroidx/compose/runtime/a2;", "contentColor$designsystem_release", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "designsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class KDToggleButtonColors {
    public static final int $stable;
    private final long checkedContainerColor;
    private final long checkedContentColor;
    private final long containerColor;
    private final long contentColor;
    private final long disabledContainerColor;
    private final long disabledContentColor;

    private KDToggleButtonColors(long v, long v1, long v2, long v3, long v4, long v5) {
        super();
        this.containerColor = v;
        this.contentColor = v1;
        this.disabledContainerColor = v2;
        this.disabledContentColor = v3;
        this.checkedContainerColor = v4;
        this.checkedContentColor = v5;
    }

    public KDToggleButtonColors(long v, long v1, long v2, long v3, long v4, long v5, s s0) {
        this(v, v1, v2, v3, v4, v5);
    }

    public final a2 containerColor$designsystem_release(boolean z, boolean z1, o o0, int v) {
        long v1;
        ((androidx.compose.runtime.s)o0).startReplaceGroup(0xEFF13845);
        if(z) {
            v1 = z1 ? this.checkedContainerColor : this.containerColor;
        }
        else {
            v1 = this.disabledContainerColor;
        }
        a2 a20 = N1.rememberUpdatedState(b0.box-impl(v1), ((androidx.compose.runtime.s)o0), 0);
        ((androidx.compose.runtime.s)o0).endReplaceGroup();
        return a20;
    }

    public final a2 contentColor$designsystem_release(boolean z, boolean z1, o o0, int v) {
        long v1;
        ((androidx.compose.runtime.s)o0).startReplaceGroup(-160544563);
        if(z) {
            v1 = z1 ? this.checkedContentColor : this.contentColor;
        }
        else {
            v1 = this.disabledContentColor;
        }
        a2 a20 = N1.rememberUpdatedState(b0.box-impl(v1), ((androidx.compose.runtime.s)o0), 0);
        ((androidx.compose.runtime.s)o0).endReplaceGroup();
        return a20;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null || !(object0 instanceof KDToggleButtonColors) || !b0.equals-impl0(this.containerColor, ((KDToggleButtonColors)object0).containerColor)) {
            return false;
        }
        if(!b0.equals-impl0(this.contentColor, ((KDToggleButtonColors)object0).contentColor)) {
            return false;
        }
        if(!b0.equals-impl0(this.disabledContainerColor, ((KDToggleButtonColors)object0).disabledContainerColor)) {
            return false;
        }
        if(!b0.equals-impl0(this.disabledContentColor, ((KDToggleButtonColors)object0).disabledContentColor)) {
            return false;
        }
        return b0.equals-impl0(this.checkedContainerColor, ((KDToggleButtonColors)object0).checkedContainerColor) ? b0.equals-impl0(this.checkedContentColor, ((KDToggleButtonColors)object0).checkedContentColor) : false;
    }

    @Override
    public int hashCode() {
        return b0.hashCode-impl(this.checkedContentColor) + j0.d(j0.d(j0.d(j0.d(b0.hashCode-impl(this.containerColor) * 0x1F, 0x1F, this.contentColor), 0x1F, this.disabledContainerColor), 0x1F, this.disabledContentColor), 0x1F, this.checkedContainerColor);
    }
}


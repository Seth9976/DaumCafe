package com.kakao.kandinsky.designsystem.common;

import androidx.compose.animation.j0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.b0;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0002\u0012\u0006\u0010\u0006\u001A\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001D\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00020\u000B2\u0006\u0010\n\u001A\u00020\tH\u0001¢\u0006\u0004\b\f\u0010\rJ\u001D\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00020\u000B2\u0006\u0010\n\u001A\u00020\tH\u0001¢\u0006\u0004\b\u000E\u0010\rJ\u001A\u0010\u0010\u001A\u00020\t2\b\u0010\u000F\u001A\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000F\u0010\u0013\u001A\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001A\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u001A\u0010\u0004\u001A\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0004\u0010\u0015R\u001A\u0010\u0005\u001A\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u001A\u0010\u0006\u001A\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015\u0082\u0002\u000B\n\u0005\b¡\u001E0\u0001\n\u0002\b!¨\u0006\u0016"}, d2 = {"Lcom/kakao/kandinsky/designsystem/common/KDButtonColors;", "", "Landroidx/compose/ui/graphics/b0;", "containerColor", "contentColor", "disabledContainerColor", "disabledContentColor", "<init>", "(JJJJLkotlin/jvm/internal/s;)V", "", "enabled", "Landroidx/compose/runtime/a2;", "containerColor$designsystem_release", "(ZLandroidx/compose/runtime/o;I)Landroidx/compose/runtime/a2;", "contentColor$designsystem_release", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "designsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class KDButtonColors {
    public static final int $stable;
    private final long containerColor;
    private final long contentColor;
    private final long disabledContainerColor;
    private final long disabledContentColor;

    private KDButtonColors(long v, long v1, long v2, long v3) {
        super();
        this.containerColor = v;
        this.contentColor = v1;
        this.disabledContainerColor = v2;
        this.disabledContentColor = v3;
    }

    public KDButtonColors(long v, long v1, long v2, long v3, s s0) {
        this(v, v1, v2, v3);
    }

    public final a2 containerColor$designsystem_release(boolean z, o o0, int v) {
        ((androidx.compose.runtime.s)o0).startReplaceGroup(0xDAA92C1D);
        a2 a20 = N1.rememberUpdatedState(b0.box-impl((z ? this.containerColor : this.disabledContainerColor)), ((androidx.compose.runtime.s)o0), 0);
        ((androidx.compose.runtime.s)o0).endReplaceGroup();
        return a20;
    }

    public final a2 contentColor$designsystem_release(boolean z, o o0, int v) {
        ((androidx.compose.runtime.s)o0).startReplaceGroup(0x5E24AA5);
        a2 a20 = N1.rememberUpdatedState(b0.box-impl((z ? this.contentColor : this.disabledContentColor)), ((androidx.compose.runtime.s)o0), 0);
        ((androidx.compose.runtime.s)o0).endReplaceGroup();
        return a20;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null || !(object0 instanceof KDButtonColors) || !b0.equals-impl0(this.containerColor, ((KDButtonColors)object0).containerColor)) {
            return false;
        }
        if(!b0.equals-impl0(this.contentColor, ((KDButtonColors)object0).contentColor)) {
            return false;
        }
        return b0.equals-impl0(this.disabledContainerColor, ((KDButtonColors)object0).disabledContainerColor) ? b0.equals-impl0(this.disabledContentColor, ((KDButtonColors)object0).disabledContentColor) : false;
    }

    @Override
    public int hashCode() {
        return b0.hashCode-impl(this.disabledContentColor) + j0.d(j0.d(b0.hashCode-impl(this.containerColor) * 0x1F, 0x1F, this.contentColor), 0x1F, this.disabledContainerColor);
    }
}


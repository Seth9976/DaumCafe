package androidx.compose.material3;

import U7.l;
import U7.p;
import androidx.compose.material3.internal.AnchoredDraggableKt;
import androidx.compose.material3.internal.E;
import androidx.compose.material3.internal.v;
import androidx.compose.material3.internal.w;
import g0.A;
import g0.c;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Lambda;
import kotlin.t;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001A\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lg0/A;", "sheetSize", "Lg0/c;", "constraints", "Lkotlin/Pair;", "Landroidx/compose/material3/internal/v;", "Landroidx/compose/material3/SheetValue;", "invoke-GpV2Q24", "(JJ)Lkotlin/Pair;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class BottomSheetScaffoldKt.StandardBottomSheet.1.1 extends Lambda implements p {
    final float $peekHeightPx;
    final SheetState $state;

    public BottomSheetScaffoldKt.StandardBottomSheet.1.1(SheetState sheetState0, float f) {
        this.$state = sheetState0;
        this.$peekHeightPx = f;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke-GpV2Q24(((A)object0).unbox-impl(), ((c)object1).unbox-impl());
    }

    public final Pair invoke-GpV2Q24(long v, long v1) {
        SheetValue sheetValue1;
        v v2 = AnchoredDraggableKt.DraggableAnchors(new l(((float)c.getMaxHeight-impl(v1)), this.$peekHeightPx, ((float)A.getHeight-impl(v))) {
            final float $layoutHeight;
            final float $peekHeightPx;
            final float $sheetHeight;
            final SheetState $state;

            {
                this.$state = sheetState0;
                this.$layoutHeight = f;
                this.$peekHeightPx = f1;
                this.$sheetHeight = f2;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((w)object0));
                return L.INSTANCE;
            }

            public final void invoke(w w0) {
                if(!this.$state.getSkipPartiallyExpanded$material3_release()) {
                    w0.at(SheetValue.PartiallyExpanded, this.$layoutHeight - this.$peekHeightPx);
                }
                float f = this.$sheetHeight;
                if(f != this.$peekHeightPx) {
                    w0.at(SheetValue.Expanded, Math.max(this.$layoutHeight - f, 0.0f));
                }
                if(!this.$state.getSkipHiddenState$material3_release()) {
                    w0.at(SheetValue.Hidden, this.$layoutHeight);
                }
            }
        });
        SheetValue sheetValue0 = (SheetValue)this.$state.getAnchoredDraggableState$material3_release().getTargetValue();
        switch(androidx.compose.material3.l.$EnumSwitchMapping$0[sheetValue0.ordinal()]) {
            case 1: {
                return ((E)v2).hasAnchorFor(SheetValue.Hidden) ? t.to(v2, SheetValue.Hidden) : t.to(v2, sheetValue0);
            }
            case 2: {
                sheetValue1 = SheetValue.PartiallyExpanded;
                if(!((E)v2).hasAnchorFor(sheetValue1)) {
                    sheetValue1 = SheetValue.Expanded;
                    if(!((E)v2).hasAnchorFor(sheetValue1)) {
                        return ((E)v2).hasAnchorFor(SheetValue.Hidden) ? t.to(v2, SheetValue.Hidden) : t.to(v2, sheetValue0);
                    }
                }
                break;
            }
            case 3: {
                sheetValue1 = SheetValue.Expanded;
                if(!((E)v2).hasAnchorFor(sheetValue1)) {
                    sheetValue1 = SheetValue.PartiallyExpanded;
                    if(!((E)v2).hasAnchorFor(sheetValue1)) {
                        return ((E)v2).hasAnchorFor(SheetValue.Hidden) ? t.to(v2, SheetValue.Hidden) : t.to(v2, sheetValue0);
                    }
                }
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return t.to(v2, sheetValue1);
    }
}


package androidx.compose.material3;

import U7.l;
import androidx.compose.animation.core.E0;
import androidx.compose.animation.core.G;
import androidx.compose.animation.core.f;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.i;
import androidx.compose.ui.input.nestedscroll.a;
import androidx.compose.ui.platform.CompositionLocalsKt;
import g0.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public abstract class SheetDefaultsKt {
    public static final float a;
    public static final E0 b;

    static {
        SheetDefaultsKt.a = 22.0f;
        SheetDefaultsKt.b = f.tween$default(300, 0, G.getFastOutSlowInEasing(), 2, null);
    }

    public static final a ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(SheetState sheetState0, Orientation orientation0, l l0) {
        return new g2(sheetState0, orientation0, l0);
    }

    public static final float access$getDragHandleVerticalPadding$p() {
        return SheetDefaultsKt.a;
    }

    public static final SheetState rememberSheetState(boolean z, l l0, SheetValue sheetValue0, boolean z1, o o0, int v, int v1) {
        int v2 = 0;
        boolean z2 = (v1 & 1) == 0 ? z : false;
        l l1 = (v1 & 2) == 0 ? l0 : androidx.compose.material3.SheetDefaultsKt.rememberSheetState.1.INSTANCE;
        SheetValue sheetValue1 = (v1 & 4) == 0 ? sheetValue0 : SheetValue.Hidden;
        boolean z3 = (v1 & 8) == 0 ? z1 : false;
        e e0 = (e)((s)o0).consume(CompositionLocalsKt.getLocalDensity());
        Object[] arr_object = {Boolean.valueOf(z2), l1, Boolean.valueOf(z3)};
        i i0 = SheetState.Companion.Saver(z2, l1, e0, z3);
        boolean z4 = (v & 14 ^ 6) > 4 && ((s)o0).changed(z2) || (v & 6) == 4;
        boolean z5 = ((s)o0).changed(e0);
        int v3 = ((v & 0x380 ^ 0x180) <= 0x100 || !((s)o0).changed(sheetValue1)) && (v & 0x180) != 0x100 ? 0 : 1;
        int v4 = ((v & 0x70 ^ 0x30) <= 0x20 || !((s)o0).changed(l1)) && (v & 0x30) != 0x20 ? 0 : 1;
        if((v & 0x1C00 ^ 0xC00) > 0x800 && ((s)o0).changed(z3) || (v & 0xC00) == 0x800) {
            v2 = 1;
        }
        Object object0 = ((s)o0).rememberedValue();
        if((z4 | z5 | v3 | v4 | v2) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new U7.a(z2, e0, sheetValue1, l1, z3) {
                final l $confirmValueChange;
                final e $density;
                final SheetValue $initialValue;
                final boolean $skipHiddenState;
                final boolean $skipPartiallyExpanded;

                {
                    this.$skipPartiallyExpanded = z;
                    this.$density = e0;
                    this.$initialValue = sheetValue0;
                    this.$confirmValueChange = l0;
                    this.$skipHiddenState = z1;
                    super(0);
                }

                public final SheetState invoke() {
                    return new SheetState(this.$skipPartiallyExpanded, this.$density, this.$initialValue, this.$confirmValueChange, this.$skipHiddenState);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
            ((s)o0).updateRememberedValue(object0);
        }
        return (SheetState)RememberSaveableKt.rememberSaveable(arr_object, i0, null, ((U7.a)object0), ((s)o0), 0, 4);

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.SheetDefaultsKt.rememberSheetState.1 extends Lambda implements l {
            public static final androidx.compose.material3.SheetDefaultsKt.rememberSheetState.1 INSTANCE;

            static {
                androidx.compose.material3.SheetDefaultsKt.rememberSheetState.1.INSTANCE = new androidx.compose.material3.SheetDefaultsKt.rememberSheetState.1();
            }

            public androidx.compose.material3.SheetDefaultsKt.rememberSheetState.1() {
                super(1);
            }

            public final Boolean invoke(SheetValue sheetValue0) {
                return true;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((SheetValue)object0));
            }
        }

    }
}


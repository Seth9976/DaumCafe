package androidx.compose.material3;

import U7.a;
import U7.l;
import androidx.compose.material3.internal.AnchoredDraggableKt;
import androidx.compose.material3.internal.AnchoredDraggableState;
import androidx.compose.material3.internal.E;
import g0.e;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

public final class SheetState {
    public static final int $stable;
    public static final SheetState.Companion Companion;
    public final boolean a;
    public final boolean b;
    public AnchoredDraggableState c;

    static {
        SheetState.Companion = new SheetState.Companion(null);
    }

    public SheetState(boolean z, e e0, SheetValue sheetValue0, l l0, boolean z1) {
        super();
        this.a = z;
        this.b = z1;
        if(z && sheetValue0 == SheetValue.PartiallyExpanded) {
            throw new IllegalArgumentException("The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true.");
        }
        if(z1 && sheetValue0 == SheetValue.Hidden) {
            throw new IllegalArgumentException("The initial value must not be set to Hidden if skipHiddenState is set to true.");
        }
        this.c = new AnchoredDraggableState(sheetValue0, new l() {
            final e $density;

            {
                this.$density = e0;
                super(1);
            }

            public final Float invoke(float f) {
                return this.$density.toPx-0680j_4(56.0f);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).floatValue());
            }
        }, new a() {
            final e $density;

            {
                this.$density = e0;
                super(0);
            }

            public final Float invoke() {
                return this.$density.toPx-0680j_4(125.0f);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, SheetDefaultsKt.b, l0);
    }

    public SheetState(boolean z, e e0, SheetValue sheetValue0, l l0, boolean z1, int v, s s0) {
        if((v & 4) != 0) {
            sheetValue0 = SheetValue.Hidden;
        }
        if((v & 8) != 0) {
            l0 = androidx.compose.material3.SheetState.1.INSTANCE;
        }
        if((v & 16) != 0) {
            z1 = false;
        }
        this(z, e0, sheetValue0, l0, z1);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Landroidx/compose/material3/SheetValue;", "invoke", "(Landroidx/compose/material3/SheetValue;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.SheetState.1 extends Lambda implements l {
            public static final androidx.compose.material3.SheetState.1 INSTANCE;

            static {
                androidx.compose.material3.SheetState.1.INSTANCE = new androidx.compose.material3.SheetState.1();
            }

            public androidx.compose.material3.SheetState.1() {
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

    public final Object animateTo$material3_release(SheetValue sheetValue0, float f, d d0) {
        Object object0 = AnchoredDraggableKt.animateTo(this.c, sheetValue0, f, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object animateTo$material3_release$default(SheetState sheetState0, SheetValue sheetValue0, float f, d d0, int v, Object object0) {
        if((v & 2) != 0) {
            f = sheetState0.c.getLastVelocity();
        }
        return sheetState0.animateTo$material3_release(sheetValue0, f, d0);
    }

    public final Object expand(d d0) {
        Object object0 = AnchoredDraggableKt.animateTo$default(this.c, SheetValue.Expanded, 0.0f, d0, 2, null);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final AnchoredDraggableState getAnchoredDraggableState$material3_release() {
        return this.c;
    }

    public final SheetValue getCurrentValue() {
        return (SheetValue)this.c.getCurrentValue();
    }

    public final boolean getHasExpandedState() {
        return ((E)this.c.getAnchors()).hasAnchorFor(SheetValue.Expanded);
    }

    public final boolean getHasPartiallyExpandedState() {
        return ((E)this.c.getAnchors()).hasAnchorFor(SheetValue.PartiallyExpanded);
    }

    public final Float getOffset$material3_release() {
        return this.c.getOffset();
    }

    public final boolean getSkipHiddenState$material3_release() {
        return this.b;
    }

    public final boolean getSkipPartiallyExpanded$material3_release() {
        return this.a;
    }

    public final SheetValue getTargetValue() {
        return (SheetValue)this.c.getTargetValue();
    }

    public final Object hide(d d0) {
        if(this.b) {
            throw new IllegalStateException("Attempted to animate to hidden when skipHiddenState was enabled. Set skipHiddenState to false to use this function.");
        }
        Object object0 = SheetState.animateTo$material3_release$default(this, SheetValue.Hidden, 0.0f, d0, 2, null);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final boolean isVisible() {
        return this.c.getCurrentValue() != SheetValue.Hidden;
    }

    public final Object partialExpand(d d0) {
        if(this.a) {
            throw new IllegalStateException("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.");
        }
        Object object0 = SheetState.animateTo$material3_release$default(this, SheetValue.PartiallyExpanded, 0.0f, d0, 2, null);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final float requireOffset() {
        return this.c.requireOffset();
    }

    public final void setAnchoredDraggableState$material3_release(AnchoredDraggableState anchoredDraggableState0) {
        this.c = anchoredDraggableState0;
    }

    public final Object settle$material3_release(float f, d d0) {
        Object object0 = this.c.settle(f, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object show(d d0) {
        Object object0 = SheetState.animateTo$material3_release$default(this, (this.getHasPartiallyExpandedState() ? SheetValue.PartiallyExpanded : SheetValue.Expanded), 0.0f, d0, 2, null);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object snapTo$material3_release(SheetValue sheetValue0, d d0) {
        Object object0 = AnchoredDraggableKt.snapTo(this.c, sheetValue0, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}


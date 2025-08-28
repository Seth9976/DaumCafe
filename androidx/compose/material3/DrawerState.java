package androidx.compose.material3;

import U7.a;
import U7.l;
import androidx.compose.animation.core.e;
import androidx.compose.material3.internal.AnchoredDraggableKt;
import androidx.compose.material3.internal.AnchoredDraggableState;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.f;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

public final class DrawerState {
    public static final int $stable;
    public static final DrawerState.Companion Companion;
    public final AnchoredDraggableState a;
    public final u0 b;
    public final D0 c;

    static {
        DrawerState.Companion = new DrawerState.Companion(null);
    }

    public DrawerState(DrawerValue drawerValue0, l l0) {
        super();
        androidx.compose.material3.DrawerState.anchoredDraggableState.2 drawerState$anchoredDraggableState$20 = new a() {
            {
                DrawerState.this = drawerState0;
                super(0);
            }

            public final Float invoke() {
                return DrawerState.access$requireDensity(DrawerState.this).toPx-0680j_4(NavigationDrawerKt.access$getDrawerVelocityThreshold$p());
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        this.a = new AnchoredDraggableState(drawerValue0, androidx.compose.material3.DrawerState.anchoredDraggableState.1.INSTANCE, drawerState$anchoredDraggableState$20, NavigationDrawerKt.access$getAnimationSpec$p(), l0);
        this.b = new u0(this);
        this.c = S1.mutableStateOf$default(null, null, 2, null);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "distance", "invoke", "(F)Ljava/lang/Float;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.DrawerState.anchoredDraggableState.1 extends Lambda implements l {
            public static final androidx.compose.material3.DrawerState.anchoredDraggableState.1 INSTANCE;

            static {
                androidx.compose.material3.DrawerState.anchoredDraggableState.1.INSTANCE = new androidx.compose.material3.DrawerState.anchoredDraggableState.1();
            }

            public androidx.compose.material3.DrawerState.anchoredDraggableState.1() {
                super(1);
            }

            public final Float invoke(float f) {
                return (float)(0.5f * f);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).floatValue());
            }
        }

    }

    public DrawerState(DrawerValue drawerValue0, l l0, int v, s s0) {
        if((v & 2) != 0) {
            l0 = androidx.compose.material3.DrawerState.1.INSTANCE;
        }
        this(drawerValue0, l0);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Landroidx/compose/material3/DrawerValue;", "invoke", "(Landroidx/compose/material3/DrawerValue;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.DrawerState.1 extends Lambda implements l {
            public static final androidx.compose.material3.DrawerState.1 INSTANCE;

            static {
                androidx.compose.material3.DrawerState.1.INSTANCE = new androidx.compose.material3.DrawerState.1();
            }

            public androidx.compose.material3.DrawerState.1() {
                super(1);
            }

            public final Boolean invoke(DrawerValue drawerValue0) {
                return true;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((DrawerValue)object0));
            }
        }

    }

    public static Object a(DrawerState drawerState0, DrawerValue drawerValue0, e e0, d d0, int v) {
        if((v & 2) != 0) {
            e0 = NavigationDrawerKt.access$getAnimationSpec$p();
        }
        float f = drawerState0.a.getLastVelocity();
        drawerState0.getClass();
        DrawerState.animateTo.3 drawerState$animateTo$30 = new DrawerState.animateTo.3(drawerState0, f, e0, null);
        Object object0 = AnchoredDraggableState.anchoredDrag$default(drawerState0.a, drawerValue0, null, drawerState$animateTo$30, d0, 2, null);
        return object0 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    public static final Object access$animateTo(DrawerState drawerState0, DrawerValue drawerValue0, e e0, float f, d d0) {
        drawerState0.getClass();
        DrawerState.animateTo.3 drawerState$animateTo$30 = new DrawerState.animateTo.3(drawerState0, f, e0, null);
        Object object0 = AnchoredDraggableState.anchoredDrag$default(drawerState0.a, drawerValue0, null, drawerState$animateTo$30, d0, 2, null);
        return object0 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    public static final g0.e access$requireDensity(DrawerState drawerState0) {
        g0.e e0 = drawerState0.getDensity$material3_release();
        if(e0 == null) {
            throw new IllegalArgumentException(("The density on DrawerState (" + drawerState0 + ") was not set. Did you use DrawerState with the ModalNavigationDrawer or DismissibleNavigationDrawer composables?").toString());
        }
        return e0;
    }

    @f
    public final Object animateTo(DrawerValue drawerValue0, e e0, d d0) {
        Object object0 = DrawerState.a(this, drawerValue0, e0, d0, 4);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object close(d d0) {
        Object object0 = DrawerState.a(this, DrawerValue.Closed, null, d0, 6);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final AnchoredDraggableState getAnchoredDraggableState$material3_release() {
        return this.a;
    }

    public final float getCurrentOffset() {
        return this.a.getOffset();
    }

    public final DrawerValue getCurrentValue() {
        return (DrawerValue)this.a.getCurrentValue();
    }

    public final g0.e getDensity$material3_release() {
        return (g0.e)this.c.getValue();
    }

    public final a2 getOffset() {
        return this.b;
    }

    @f
    public static void getOffset$annotations() {
    }

    public final DrawerValue getTargetValue() {
        return (DrawerValue)this.a.getTargetValue();
    }

    public final boolean isAnimationRunning() {
        return this.a.isAnimationRunning();
    }

    public final boolean isClosed() {
        return this.getCurrentValue() == DrawerValue.Closed;
    }

    public final boolean isOpen() {
        return this.getCurrentValue() == DrawerValue.Open;
    }

    public final Object open(d d0) {
        Object object0 = DrawerState.a(this, DrawerValue.Open, null, d0, 6);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final float requireOffset$material3_release() {
        return this.a.requireOffset();
    }

    public final void setDensity$material3_release(g0.e e0) {
        this.c.setValue(e0);
    }

    public final Object snapTo(DrawerValue drawerValue0, d d0) {
        Object object0 = AnchoredDraggableKt.snapTo(this.a, drawerValue0, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}


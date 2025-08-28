package androidx.compose.foundation.lazy.layout;

import U7.a;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.node.r;
import androidx.compose.ui.node.s;
import g0.c;
import java.util.Arrays;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.V;

public final class LazyLayoutItemAnimator.ItemInfo {
    public LazyLayoutItemAnimation[] a;
    public c b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final D h;

    public LazyLayoutItemAnimator.ItemInfo(D d0) {
        this.h = d0;
        super();
        this.a = E.a;
        this.e = 1;
    }

    public final LazyLayoutItemAnimation[] getAnimations() {
        return this.a;
    }

    public final c getConstraints-DWUhwKw() {
        return this.b;
    }

    public final int getCrossAxisOffset() {
        return this.c;
    }

    public final int getLane() {
        return this.d;
    }

    public final int getLayoutMaxOffset() {
        return this.g;
    }

    public final int getLayoutMinOffset() {
        return this.f;
    }

    public final int getSpan() {
        return this.e;
    }

    public final void setConstraints-_Sx5XlM(c c0) {
        this.b = c0;
    }

    public final void setCrossAxisOffset(int v) {
        this.c = v;
    }

    public final void setLane(int v) {
        this.d = v;
    }

    public final void setSpan(int v) {
        this.e = v;
    }

    public final void updateAnimation(S s0, V v0, u0 u00, int v1, int v2, int v3) {
        LazyLayoutItemAnimation[] arr_lazyLayoutItemAnimation = this.a;
        for(int v5 = 0; true; ++v5) {
            if(v5 >= arr_lazyLayoutItemAnimation.length) {
                this.f = v1;
                this.g = v2;
                break;
            }
            LazyLayoutItemAnimation lazyLayoutItemAnimation0 = arr_lazyLayoutItemAnimation[v5];
            if(lazyLayoutItemAnimation0 != null && lazyLayoutItemAnimation0.isRunningMovingAwayAnimation()) {
                break;
            }
        }
        for(int v6 = s0.getPlaceablesCount(); v6 < this.a.length; ++v6) {
            LazyLayoutItemAnimation lazyLayoutItemAnimation1 = this.a[v6];
            if(lazyLayoutItemAnimation1 != null) {
                lazyLayoutItemAnimation1.release();
            }
        }
        if(this.a.length != s0.getPlaceablesCount()) {
            Object[] arr_object = Arrays.copyOf(this.a, s0.getPlaceablesCount());
            A.checkNotNullExpressionValue(arr_object, "copyOf(this, newSize)");
            this.a = (LazyLayoutItemAnimation[])arr_object;
        }
        this.b = c.box-impl(s0.getConstraints-msEJaDk());
        this.c = v3;
        this.d = s0.getLane();
        this.e = s0.getSpan();
        int v7 = s0.getPlaceablesCount();
        for(int v4 = 0; v4 < v7; ++v4) {
            k k0 = E.access$getSpecs(s0.getParentData(v4));
            if(k0 == null) {
                LazyLayoutItemAnimation lazyLayoutItemAnimation2 = this.a[v4];
                if(lazyLayoutItemAnimation2 != null) {
                    lazyLayoutItemAnimation2.release();
                }
                this.a[v4] = null;
            }
            else {
                LazyLayoutItemAnimation lazyLayoutItemAnimation3 = this.a[v4];
                if(lazyLayoutItemAnimation3 == null) {
                    lazyLayoutItemAnimation3 = new LazyLayoutItemAnimation(v0, u00, new a() {
                        {
                            D.this = d0;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            this.invoke();
                            return L.INSTANCE;
                        }

                        public final void invoke() {
                            r r0 = D.this.j;
                            if(r0 != null) {
                                s.invalidateDraw(r0);
                            }
                        }
                    });
                    this.a[v4] = lazyLayoutItemAnimation3;
                }
                lazyLayoutItemAnimation3.setFadeInSpec(k0.getFadeInSpec());
                lazyLayoutItemAnimation3.setPlacementSpec(k0.getPlacementSpec());
                lazyLayoutItemAnimation3.setFadeOutSpec(k0.getFadeOutSpec());
            }
        }
    }

    public static void updateAnimation$default(LazyLayoutItemAnimator.ItemInfo lazyLayoutItemAnimator$ItemInfo0, S s0, V v0, u0 u00, int v1, int v2, int v3, int v4, Object object0) {
        if((v4 & 0x20) != 0) {
            v3 = D.access$getCrossAxisOffset(lazyLayoutItemAnimator$ItemInfo0.h, s0);
        }
        lazyLayoutItemAnimator$ItemInfo0.updateAnimation(s0, v0, u00, v1, v2, v3);
    }
}


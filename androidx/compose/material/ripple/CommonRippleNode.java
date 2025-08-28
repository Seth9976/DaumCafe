package androidx.compose.material.ripple;

import O.i;
import U7.a;
import U7.p;
import androidx.collection.l0;
import androidx.compose.foundation.interaction.m;
import androidx.compose.foundation.interaction.r;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.layout.N;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

public final class CommonRippleNode extends RippleNode {
    public static final int $stable = 8;
    public final l0 y;

    public CommonRippleNode(m m0, boolean z, float f, i0 i00, a a0, s s0) {
        super(m0, z, f, i00, a0, null);
        this.y = new l0(0, 1, null);
    }

    @Override  // androidx.compose.material.ripple.RippleNode
    public void addRipple-12SF9DM(r r0, long v, float f) {
        l0 l00 = this.y;
        Object[] arr_object = l00.keys;
        Object[] arr_object1 = l00.values;
        long[] arr_v = l00.metadata;
        int v1 = arr_v.length - 2;
        if(v1 >= 0) {
            int v2 = 0;
            while(true) {
                long v3 = arr_v[v2];
                if((~v3 << 7 & v3 & 0x8080808080808080L) != 0x8080808080808080L) {
                    int v4 = 8 - (~(v2 - v1) >>> 0x1F);
                    for(int v5 = 0; v5 < v4; ++v5) {
                        if((0xFFL & v3) < 0x80L) {
                            int v6 = (v2 << 3) + v5;
                            Object object0 = arr_object[v6];
                            RippleAnimation rippleAnimation0 = (RippleAnimation)arr_object1[v6];
                            r r1 = (r)object0;
                            rippleAnimation0.finish();
                        }
                        v3 >>= 8;
                    }
                    if(v4 == 8) {
                        goto label_22;
                    }
                    break;
                }
            label_22:
                if(v2 == v1) {
                    break;
                }
                ++v2;
            }
        }
        RippleAnimation rippleAnimation1 = new RippleAnimation((this.p ? i.box-impl(r0.getPressPosition-F1C5BW0()) : null), f, this.p, null);
        l00.set(r0, rippleAnimation1);
        l.launch$default(this.getCoroutineScope(), null, null, new p(this, r0, null) {
            final r $interaction;
            final RippleAnimation $rippleAnimation;
            int label;

            {
                this.$rippleAnimation = rippleAnimation0;
                CommonRippleNode.this = commonRippleNode0;
                this.$interaction = r0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.material.ripple.CommonRippleNode.addRipple.2(this.$rippleAnimation, CommonRippleNode.this, this.$interaction, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.material.ripple.CommonRippleNode.addRipple.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        try {
                            this.label = 1;
                            if(this.$rippleAnimation.animate(this) == object1) {
                                return object1;
                            label_7:
                                kotlin.r.throwOnFailure(object0);
                            }
                            break;
                        }
                        catch(Throwable throwable0) {
                            CommonRippleNode.this.y.remove(this.$interaction);
                            androidx.compose.ui.node.s.invalidateDraw(CommonRippleNode.this);
                            throw throwable0;
                        }
                    }
                    case 1: {
                        goto label_7;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                CommonRippleNode.this.y.remove(this.$interaction);
                androidx.compose.ui.node.s.invalidateDraw(CommonRippleNode.this);
                return L.INSTANCE;
            }
        }, 3, null);
        androidx.compose.ui.node.s.invalidateDraw(this);
    }

    @Override  // androidx.compose.material.ripple.RippleNode
    public void drawRipples(DrawScope drawScope0) {
        int v8;
        int v7;
        float f = ((e)this.s.invoke()).getPressedAlpha();
        if(f != 0.0f) {
            Object[] arr_object = this.y.keys;
            Object[] arr_object1 = this.y.values;
            long[] arr_v = this.y.metadata;
            int v = arr_v.length - 2;
            if(v >= 0) {
                int v1 = 0;
                while(true) {
                    long v2 = arr_v[v1];
                    if((~v2 << 7 & v2 & 0x8080808080808080L) != 0x8080808080808080L) {
                        int v3 = 8 - (~(v1 - v) >>> 0x1F);
                        long v4 = v2;
                        int v5 = 0;
                        while(v5 < v3) {
                            if((v4 & 0xFFL) < 0x80L) {
                                int v6 = (v1 << 3) + v5;
                                Object object0 = arr_object[v6];
                                RippleAnimation rippleAnimation0 = (RippleAnimation)arr_object1[v6];
                                r r0 = (r)object0;
                                v7 = v5;
                                v8 = v3;
                                rippleAnimation0.draw-4WTKRHQ(drawScope0, b0.copy-wmQWz5c$default(this.getRippleColor-0d7_KjU(), f, 0.0f, 0.0f, 0.0f, 14, null));
                            }
                            else {
                                v7 = v5;
                                v8 = v3;
                            }
                            v4 >>= 8;
                            v5 = v7 + 1;
                            v3 = v8;
                        }
                        if(v3 == 8) {
                            goto label_30;
                        }
                        break;
                    }
                label_30:
                    if(v1 == v) {
                        break;
                    }
                    ++v1;
                }
            }
        }
    }

    @Override  // androidx.compose.ui.v
    public void onDetach() {
        this.y.clear();
    }

    @Override  // androidx.compose.material.ripple.RippleNode
    public void onMeasureResultChanged() {
        super.onMeasureResultChanged();
    }

    @Override  // androidx.compose.material.ripple.RippleNode
    public void onPlaced(N n0) {
        super.onPlaced(n0);
    }

    @Override  // androidx.compose.material.ripple.RippleNode
    public void removeRipple(r r0) {
        RippleAnimation rippleAnimation0 = (RippleAnimation)this.y.get(r0);
        if(rippleAnimation0 != null) {
            rippleAnimation0.finish();
        }
    }
}


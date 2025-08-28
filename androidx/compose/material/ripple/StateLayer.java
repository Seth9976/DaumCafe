package androidx.compose.material.ripple;

import B.e;
import O.r;
import U7.a;
import U7.p;
import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.interaction.c;
import androidx.compose.foundation.interaction.f;
import androidx.compose.foundation.interaction.g;
import androidx.compose.foundation.interaction.i;
import androidx.compose.foundation.interaction.j;
import androidx.compose.foundation.interaction.l;
import androidx.compose.ui.graphics.Z;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.d;
import java.util.ArrayList;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.V;

public final class StateLayer {
    public final boolean a;
    public final a b;
    public final Animatable c;
    public final ArrayList d;
    public l e;

    public StateLayer(boolean z, a a0) {
        super();
        this.a = z;
        this.b = a0;
        this.c = androidx.compose.animation.core.a.Animatable$default(0.0f, 0.0f, 2, null);
        this.d = new ArrayList();
    }

    public final void drawStateLayer-mxwnekA(DrawScope drawScope0, float f, long v) {
        long v4;
        float f1 = ((Number)this.c.getValue()).floatValue();
        if(f1 > 0.0f) {
            long v1 = b0.copy-wmQWz5c$default(v, f1, 0.0f, 0.0f, 0.0f, 14, null);
            if(this.a) {
                float f2 = r.getWidth-impl(drawScope0.getSize-NH-jbRc());
                float f3 = r.getHeight-impl(drawScope0.getSize-NH-jbRc());
                int v2 = Z.Companion.getIntersect-rtfAjoo();
                b b0 = (b)drawScope0.getDrawContext();
                long v3 = b0.getSize-NH-jbRc();
                b0.getCanvas().save();
                try {
                    v4 = v3;
                    ((d)b0.getTransform()).clipRect-N_I0leg(0.0f, 0.0f, f2, f3, v2);
                    v4 = v3;
                    DrawScope.drawCircle-VaOC9Bg$default(drawScope0, v1, f, 0L, 0.0f, null, null, 0, 0x7C, null);
                }
                catch(Throwable throwable0) {
                    e.A(b0, v4);
                    throw throwable0;
                }
                e.A(b0, v4);
                return;
            }
            DrawScope.drawCircle-VaOC9Bg$default(drawScope0, v1, f, 0L, 0.0f, null, null, 0, 0x7C, null);
        }
    }

    public final void handleInteraction$material_ripple_release(l l0, V v0) {
        float f;
        ArrayList arrayList0 = this.d;
        if(l0 instanceof i) {
            arrayList0.add(l0);
            goto label_21;
        }
        else if(l0 instanceof j) {
            arrayList0.remove(((j)l0).getEnter());
            goto label_21;
        }
        else if(l0 instanceof f) {
            arrayList0.add(l0);
            goto label_21;
        }
        else if(l0 instanceof g) {
            arrayList0.remove(((g)l0).getFocus());
            goto label_21;
        }
        else if(l0 instanceof androidx.compose.foundation.interaction.b) {
            arrayList0.add(l0);
            goto label_21;
        }
        else if(l0 instanceof c) {
            arrayList0.remove(((c)l0).getStart());
            goto label_21;
        }
        else if(l0 instanceof androidx.compose.foundation.interaction.a) {
            arrayList0.remove(((androidx.compose.foundation.interaction.a)l0).getStart());
        label_21:
            l l1 = (l)s0.lastOrNull(arrayList0);
            if(!A.areEqual(this.e, l1)) {
                if(l1 == null) {
                    kotlinx.coroutines.l.launch$default(v0, null, null, new p(androidx.compose.material.ripple.l.access$outgoingStateLayerAnimationSpecFor(this.e), null) {
                        final androidx.compose.animation.core.e $outgoingAnimationSpec;
                        int label;

                        {
                            StateLayer.this = stateLayer0;
                            this.$outgoingAnimationSpec = e0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                            return new androidx.compose.material.ripple.StateLayer.handleInteraction.2(StateLayer.this, this.$outgoingAnimationSpec, d0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                        }

                        public final Object invoke(V v0, kotlin.coroutines.d d0) {
                            return ((androidx.compose.material.ripple.StateLayer.handleInteraction.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    kotlin.r.throwOnFailure(object0);
                                    this.label = 1;
                                    return Animatable.animateTo$default(StateLayer.this.c, O7.a.boxFloat(0.0f), this.$outgoingAnimationSpec, null, null, this, 12, null) == object1 ? object1 : L.INSTANCE;
                                }
                                case 1: {
                                    kotlin.r.throwOnFailure(object0);
                                    return L.INSTANCE;
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                        }
                    }, 3, null);
                }
                else {
                    androidx.compose.material.ripple.e e0 = (androidx.compose.material.ripple.e)this.b.invoke();
                    if(l0 instanceof i) {
                        f = e0.getHoveredAlpha();
                    }
                    else if(l0 instanceof f) {
                        f = e0.getFocusedAlpha();
                    }
                    else {
                        f = l0 instanceof androidx.compose.foundation.interaction.b ? e0.getDraggedAlpha() : 0.0f;
                    }
                    kotlinx.coroutines.l.launch$default(v0, null, null, new p(f, androidx.compose.material.ripple.l.access$incomingStateLayerAnimationSpecFor(l1), null) {
                        final androidx.compose.animation.core.e $incomingAnimationSpec;
                        final float $targetAlpha;
                        int label;

                        {
                            StateLayer.this = stateLayer0;
                            this.$targetAlpha = f;
                            this.$incomingAnimationSpec = e0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                            return new androidx.compose.material.ripple.StateLayer.handleInteraction.1(StateLayer.this, this.$targetAlpha, this.$incomingAnimationSpec, d0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                        }

                        public final Object invoke(V v0, kotlin.coroutines.d d0) {
                            return ((androidx.compose.material.ripple.StateLayer.handleInteraction.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    kotlin.r.throwOnFailure(object0);
                                    this.label = 1;
                                    return Animatable.animateTo$default(StateLayer.this.c, O7.a.boxFloat(this.$targetAlpha), this.$incomingAnimationSpec, null, null, this, 12, null) == object1 ? object1 : L.INSTANCE;
                                }
                                case 1: {
                                    kotlin.r.throwOnFailure(object0);
                                    return L.INSTANCE;
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                        }
                    }, 3, null);
                }
                this.e = l1;
            }
        }
    }
}


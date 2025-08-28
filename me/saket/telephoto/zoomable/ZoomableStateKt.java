package me.saket.telephoto.zoomable;

import O.r;
import U7.a;
import U7.p;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.V;
import me.saket.telephoto.zoomable.internal.b;

public abstract class ZoomableStateKt {
    public static final ZoomableState rememberZoomableState(i i0, boolean z, o o0, int v, int v1) {
        ((s)o0).startReplaceableGroup(877571028);
        boolean z1 = false;
        if((v1 & 1) != 0) {
            i0 = new i(0.0f, false, 3, null);
        }
        if((v1 & 2) != 0) {
            z = true;
        }
        ((s)o0).startReplaceableGroup(1516803106);
        androidx.compose.runtime.saveable.i i1 = ZoomableState.Companion.getSaver$zoomable_release();
        ((s)o0).startReplaceableGroup(0x44FAF204);
        boolean z2 = ((s)o0).changed(Boolean.valueOf(z));
        Object object0 = ((s)o0).rememberedValue();
        if(z2 || object0 == o.Companion.getEmpty()) {
            object0 = new a(z) {
                final boolean $autoApplyTransformations;

                {
                    this.$autoApplyTransformations = z;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }

                public final ZoomableState invoke() {
                    return new ZoomableState(null, this.$autoApplyTransformations, 1, null);
                }
            };
            ((s)o0).updateRememberedValue(object0);
        }
        ((s)o0).endReplaceableGroup();
        ZoomableState zoomableState0 = (ZoomableState)RememberSaveableKt.rememberSaveable(new Object[0], i1, null, ((a)object0), ((s)o0), 72, 4);
        zoomableState0.setZoomSpec$zoomable_release(i0);
        zoomableState0.setLayoutDirection$zoomable_release(((LayoutDirection)((s)o0).consume(CompositionLocalsKt.getLocalLayoutDirection())));
        zoomableState0.setDeviceInfo$zoomable_release(b.deviceInfo(((s)o0), 0));
        ((s)o0).endReplaceableGroup();
        if(zoomableState0.isReadyToInteract$zoomable_release()) {
            r r0 = r.box-impl(zoomableState0.getContentLayoutSize-NH-jbRc$zoomable_release());
            g g0 = zoomableState0.getContentAlignment();
            B b0 = zoomableState0.getContentScale();
            LayoutDirection layoutDirection0 = zoomableState0.getLayoutDirection$zoomable_release();
            if(zoomableState0.getRawTransformation$zoomable_release() == null) {
                z1 = true;
            }
            Object[] arr_object = {r0, g0, b0, layoutDirection0, Boolean.valueOf(z1)};
            ((s)o0).startReplaceableGroup(0x44FAF204);
            boolean z3 = ((s)o0).changed(zoomableState0);
            Object object1 = ((s)o0).rememberedValue();
            if(z3 || object1 == o.Companion.getEmpty()) {
                object1 = new p(zoomableState0, null) {
                    final ZoomableState $state;
                    int label;

                    {
                        this.$state = zoomableState0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new me.saket.telephoto.zoomable.ZoomableStateKt.rememberZoomableState.1.1(this.$state, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((me.saket.telephoto.zoomable.ZoomableStateKt.rememberZoomableState.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                this.label = 1;
                                return this.$state.refreshContentTransformation$zoomable_release(this) == object1 ? object1 : L.INSTANCE;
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
                };
                ((s)o0).updateRememberedValue(object1);
            }
            ((s)o0).endReplaceableGroup();
            EffectsKt.LaunchedEffect(arr_object, ((p)object1), ((s)o0), 72);
        }
        ((s)o0).endReplaceableGroup();
        return zoomableState0;
    }
}


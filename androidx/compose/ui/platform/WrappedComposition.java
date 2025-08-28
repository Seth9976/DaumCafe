package androidx.compose.ui.platform;

import U7.l;
import U7.p;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.J;
import androidx.compose.runtime.K;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.tooling.e;
import androidx.compose.runtime.u;
import androidx.compose.ui.B;
import androidx.lifecycle.C;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.y;
import java.util.Set;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.M;
import kotlin.r;
import kotlinx.coroutines.V;

public final class WrappedComposition implements K, u, C {
    public final AndroidComposeView b;
    public final u c;
    public boolean d;
    public y e;
    public p f;

    public WrappedComposition(AndroidComposeView androidComposeView0, u u0) {
        super();
        this.b = androidComposeView0;
        this.c = u0;
        this.f = y0.INSTANCE.getLambda-1$ui_release();
    }

    @Override  // androidx.compose.runtime.u
    public void dispose() {
        if(!this.d) {
            this.d = true;
            this.b.setTag(B.wrapped_composition_tag, null);
            y y0 = this.e;
            if(y0 != null) {
                y0.removeObserver(this);
            }
        }
        this.c.dispose();
    }

    @Override  // androidx.compose.runtime.K
    public Object getCompositionService(J j0) {
        K k0 = this.c instanceof K ? ((K)this.c) : null;
        return k0 == null ? null : k0.getCompositionService(j0);
    }

    @Override  // androidx.compose.runtime.u
    public boolean getHasInvalidations() {
        return this.c.getHasInvalidations();
    }

    public final u getOriginal() {
        return this.c;
    }

    public final AndroidComposeView getOwner() {
        return this.b;
    }

    @Override  // androidx.compose.runtime.u
    public boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override  // androidx.lifecycle.C
    public void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        if(lifecycle$Event0 == Lifecycle.Event.ON_DESTROY) {
            this.dispose();
            return;
        }
        if(lifecycle$Event0 == Lifecycle.Event.ON_CREATE && !this.d) {
            this.setContent(this.f);
        }
    }

    @Override  // androidx.compose.runtime.u
    public void setContent(p p0) {
        androidx.compose.ui.platform.WrappedComposition.setContent.1 wrappedComposition$setContent$10 = new l(p0) {
            final p $content;

            {
                WrappedComposition.this = wrappedComposition0;
                this.$content = p0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((w)object0));
                return L.INSTANCE;
            }

            public final void invoke(w w0) {
                if(!WrappedComposition.this.d) {
                    y y0 = w0.getLifecycleOwner().getLifecycle();
                    WrappedComposition.this.f = this.$content;
                    if(WrappedComposition.this.e == null) {
                        WrappedComposition.this.e = y0;
                        y0.addObserver(WrappedComposition.this);
                        return;
                    }
                    if(y0.getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
                        WrappedComposition.this.getOriginal().setContent(b.composableLambdaInstance(-2000640158, true, new p(this.$content) {
                            final p $content;

                            {
                                WrappedComposition.this = wrappedComposition0;
                                this.$content = p0;
                                super(2);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                this.invoke(((o)object0), ((Number)object1).intValue());
                                return L.INSTANCE;
                            }

                            public final void invoke(o o0, int v) {
                                if((v & 3) == 2 && ((s)o0).getSkipping()) {
                                    ((s)o0).skipToGroupEnd();
                                    return;
                                }
                                Object object0 = WrappedComposition.this.getOwner().getTag(B.inspection_slot_table_set);
                                Set set0 = M.isMutableSet(object0) ? ((Set)object0) : null;
                                if(set0 == null) {
                                    ViewParent viewParent0 = WrappedComposition.this.getOwner().getParent();
                                    View view0 = viewParent0 instanceof View ? ((View)viewParent0) : null;
                                    Object object1 = view0 == null ? null : view0.getTag(B.inspection_slot_table_set);
                                    set0 = M.isMutableSet(object1) ? ((Set)object1) : null;
                                }
                                if(set0 != null) {
                                    set0.add(((s)o0).getCompositionData());
                                    ((s)o0).collectParameterInformation();
                                }
                                AndroidComposeView androidComposeView0 = WrappedComposition.this.getOwner();
                                boolean z = ((s)o0).changedInstance(WrappedComposition.this);
                                WrappedComposition wrappedComposition0 = WrappedComposition.this;
                                Object object2 = ((s)o0).rememberedValue();
                                if(z || object2 == o.Companion.getEmpty()) {
                                    object2 = new p(null) {
                                        int label;

                                        {
                                            WrappedComposition.this = wrappedComposition0;
                                            super(2, d0);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final d create(Object object0, d d0) {
                                            return new androidx.compose.ui.platform.WrappedComposition.setContent.1.1.1.1(WrappedComposition.this, d0);
                                        }

                                        @Override  // U7.p
                                        public Object invoke(Object object0, Object object1) {
                                            return this.invoke(((V)object0), ((d)object1));
                                        }

                                        public final Object invoke(V v0, d d0) {
                                            return ((androidx.compose.ui.platform.WrappedComposition.setContent.1.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object object0) {
                                            Object object1 = a.getCOROUTINE_SUSPENDED();
                                            switch(this.label) {
                                                case 0: {
                                                    r.throwOnFailure(object0);
                                                    this.label = 1;
                                                    return WrappedComposition.this.getOwner().boundsUpdatesAccessibilityEventLoop(this) == object1 ? object1 : L.INSTANCE;
                                                }
                                                case 1: {
                                                    r.throwOnFailure(object0);
                                                    return L.INSTANCE;
                                                }
                                                default: {
                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                }
                                            }
                                        }
                                    };
                                    ((s)o0).updateRememberedValue(object2);
                                }
                                EffectsKt.LaunchedEffect(androidComposeView0, ((p)object2), ((s)o0), 0);
                                AndroidComposeView androidComposeView1 = WrappedComposition.this.getOwner();
                                boolean z1 = ((s)o0).changedInstance(WrappedComposition.this);
                                WrappedComposition wrappedComposition1 = WrappedComposition.this;
                                Object object3 = ((s)o0).rememberedValue();
                                if(z1 || object3 == o.Companion.getEmpty()) {
                                    object3 = new p(null) {
                                        int label;

                                        {
                                            WrappedComposition.this = wrappedComposition0;
                                            super(2, d0);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final d create(Object object0, d d0) {
                                            return new androidx.compose.ui.platform.WrappedComposition.setContent.1.1.2.1(WrappedComposition.this, d0);
                                        }

                                        @Override  // U7.p
                                        public Object invoke(Object object0, Object object1) {
                                            return this.invoke(((V)object0), ((d)object1));
                                        }

                                        public final Object invoke(V v0, d d0) {
                                            return ((androidx.compose.ui.platform.WrappedComposition.setContent.1.1.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object object0) {
                                            Object object1 = a.getCOROUTINE_SUSPENDED();
                                            switch(this.label) {
                                                case 0: {
                                                    r.throwOnFailure(object0);
                                                    this.label = 1;
                                                    return WrappedComposition.this.getOwner().boundsUpdatesContentCaptureEventLoop(this) == object1 ? object1 : L.INSTANCE;
                                                }
                                                case 1: {
                                                    r.throwOnFailure(object0);
                                                    return L.INSTANCE;
                                                }
                                                default: {
                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                }
                                            }
                                        }
                                    };
                                    ((s)o0).updateRememberedValue(object3);
                                }
                                EffectsKt.LaunchedEffect(androidComposeView1, ((p)object3), ((s)o0), 0);
                                CompositionLocalKt.CompositionLocalProvider(e.getLocalInspectionTables().provides(set0), b.rememberComposableLambda(-1193460702, true, new p(this.$content) {
                                    final p $content;

                                    {
                                        WrappedComposition.this = wrappedComposition0;
                                        this.$content = p0;
                                        super(2);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        this.invoke(((o)object0), ((Number)object1).intValue());
                                        return L.INSTANCE;
                                    }

                                    public final void invoke(o o0, int v) {
                                        if((v & 3) == 2 && ((s)o0).getSkipping()) {
                                            ((s)o0).skipToGroupEnd();
                                            return;
                                        }
                                        AndroidCompositionLocals_androidKt.ProvideAndroidCompositionLocals(WrappedComposition.this.getOwner(), this.$content, o0, 0);
                                    }
                                }, ((s)o0), 54), ((s)o0), a1.$stable | 0x30);
                            }
                        }));
                    }
                }
            }
        };
        this.b.setOnViewTreeOwnersAvailable(wrappedComposition$setContent$10);
    }
}


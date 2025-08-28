package androidx.compose.foundation.text;

import B.e;
import O.i;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.gestures.PressGestureScopeImpl;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.o;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.I;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.s;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.n;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.V;

public abstract class TextFieldPressGestureFilterKt {
    // 去混淆评级： 低(20)
    public static final w tapPressTextFieldModifier(w w0, o o0, boolean z, l l0) {
        return z ? n.composed$default(w0, null, new q(l0, o0) {
            final o $interactionSource;
            final l $onTap;

            {
                this.$onTap = l0;
                this.$interactionSource = o0;
                super(3);
            }

            public final w invoke(w w0, androidx.compose.runtime.o o0, int v) {
                ((s)o0).startReplaceGroup(0xF9DFB8D5);
                Object object0 = ((s)o0).rememberedValue();
                androidx.compose.runtime.n n0 = androidx.compose.runtime.o.Companion;
                if(object0 == n0.getEmpty()) {
                    object0 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, ((s)o0)), ((s)o0));
                }
                V v1 = ((I)object0).getCoroutineScope();
                Object object1 = ((s)o0).rememberedValue();
                if(object1 == n0.getEmpty()) {
                    object1 = S1.mutableStateOf$default(null, null, 2, null);
                    ((s)o0).updateRememberedValue(object1);
                }
                a2 a20 = N1.rememberUpdatedState(this.$onTap, ((s)o0), 0);
                o o1 = this.$interactionSource;
                boolean z = ((s)o0).changed(o1);
                o o2 = this.$interactionSource;
                Object object2 = ((s)o0).rememberedValue();
                if(z || object2 == n0.getEmpty()) {
                    object2 = new l(o2) {
                        final o $interactionSource;
                        final D0 $pressedInteraction;

                        {
                            this.$pressedInteraction = d00;
                            this.$interactionSource = o0;
                            super(1);
                        }

                        public final Y invoke(a0 a00) {
                            return new W(this.$pressedInteraction, this.$interactionSource);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke(((a0)object0));
                        }
                    };
                    ((s)o0).updateRememberedValue(object2);
                }
                EffectsKt.DisposableEffect(o1, ((l)object2), ((s)o0), 0);
                t t0 = w.Companion;
                o o3 = this.$interactionSource;
                boolean z1 = ((s)o0).changedInstance(v1);
                boolean z2 = ((s)o0).changed(this.$interactionSource);
                boolean z3 = ((s)o0).changed(a20);
                o o4 = this.$interactionSource;
                Object object3 = ((s)o0).rememberedValue();
                if((z1 | z2 | z3) != 0 || object3 == n0.getEmpty()) {
                    androidx.compose.foundation.text.TextFieldPressGestureFilterKt.tapPressTextFieldModifier.1.2.1 textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$10 = new p(((D0)object1), o4, a20, null) {
                        final o $interactionSource;
                        final a2 $onTapState;
                        final D0 $pressedInteraction;
                        final V $scope;
                        private Object L$0;
                        int label;

                        {
                            this.$scope = v0;
                            this.$pressedInteraction = d00;
                            this.$interactionSource = o0;
                            this.$onTapState = a20;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            d d1 = new androidx.compose.foundation.text.TextFieldPressGestureFilterKt.tapPressTextFieldModifier.1.2.1(this.$scope, this.$pressedInteraction, this.$interactionSource, this.$onTapState, d0);
                            d1.L$0 = object0;
                            return d1;
                        }

                        public final Object invoke(H h0, d d0) {
                            return ((androidx.compose.foundation.text.TextFieldPressGestureFilterKt.tapPressTextFieldModifier.1.2.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((H)object0), ((d)object1));
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    H h0 = (H)this.L$0;
                                    androidx.compose.foundation.text.TextFieldPressGestureFilterKt.tapPressTextFieldModifier.1.2.1.1 textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$10 = new q(this.$pressedInteraction, this.$interactionSource, null) {
                                        final o $interactionSource;
                                        final D0 $pressedInteraction;
                                        final V $scope;
                                        long J$0;
                                        private Object L$0;
                                        int label;

                                        {
                                            this.$scope = v0;
                                            this.$pressedInteraction = d00;
                                            this.$interactionSource = o0;
                                            super(3, d0);
                                        }

                                        @Override  // U7.q
                                        public Object invoke(Object object0, Object object1, Object object2) {
                                            return this.invoke-d-4ec7I(((androidx.compose.foundation.gestures.H)object0), ((i)object1).unbox-impl(), ((d)object2));
                                        }

                                        public final Object invoke-d-4ec7I(androidx.compose.foundation.gestures.H h0, long v, d d0) {
                                            androidx.compose.foundation.text.TextFieldPressGestureFilterKt.tapPressTextFieldModifier.1.2.1.1 textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$10 = new androidx.compose.foundation.text.TextFieldPressGestureFilterKt.tapPressTextFieldModifier.1.2.1.1(this.$scope, this.$pressedInteraction, this.$interactionSource, d0);
                                            textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$10.L$0 = h0;
                                            textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$10.J$0 = v;
                                            return textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$10.invokeSuspend(L.INSTANCE);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object object0) {
                                            Object object1 = a.getCOROUTINE_SUSPENDED();
                                            switch(this.label) {
                                                case 0: {
                                                    r.throwOnFailure(object0);
                                                    androidx.compose.foundation.gestures.H h0 = (androidx.compose.foundation.gestures.H)this.L$0;
                                                    androidx.compose.foundation.text.TextFieldPressGestureFilterKt.tapPressTextFieldModifier.1.2.1.1.1 textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$10 = new p(this.J$0, this.$interactionSource, null) {
                                                        final o $interactionSource;
                                                        final long $it;
                                                        final D0 $pressedInteraction;
                                                        Object L$0;
                                                        int label;

                                                        {
                                                            this.$pressedInteraction = d00;
                                                            this.$it = v;
                                                            this.$interactionSource = o0;
                                                            super(2, d0);
                                                        }

                                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        public final d create(Object object0, d d0) {
                                                            return new androidx.compose.foundation.text.TextFieldPressGestureFilterKt.tapPressTextFieldModifier.1.2.1.1.1(this.$pressedInteraction, this.$it, this.$interactionSource, d0);
                                                        }

                                                        @Override  // U7.p
                                                        public Object invoke(Object object0, Object object1) {
                                                            return this.invoke(((V)object0), ((d)object1));
                                                        }

                                                        public final Object invoke(V v0, d d0) {
                                                            return ((androidx.compose.foundation.text.TextFieldPressGestureFilterKt.tapPressTextFieldModifier.1.2.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                                        }

                                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        public final Object invokeSuspend(Object object0) {
                                                            androidx.compose.foundation.interaction.r r1;
                                                            Object object1 = a.getCOROUTINE_SUSPENDED();
                                                            switch(this.label) {
                                                                case 0: {
                                                                    r.throwOnFailure(object0);
                                                                    androidx.compose.foundation.interaction.r r0 = (androidx.compose.foundation.interaction.r)this.$pressedInteraction.getValue();
                                                                    if(r0 != null) {
                                                                        o o0 = this.$interactionSource;
                                                                        D0 d00 = this.$pressedInteraction;
                                                                        androidx.compose.foundation.interaction.q q0 = new androidx.compose.foundation.interaction.q(r0);
                                                                        if(o0 != null) {
                                                                            this.L$0 = d00;
                                                                            this.label = 1;
                                                                            if(o0.emit(q0, this) == object1) {
                                                                                return object1;
                                                                            }
                                                                        }
                                                                        d00.setValue(null);
                                                                    }
                                                                    goto label_19;
                                                                }
                                                                case 1: {
                                                                    D0 d01 = (D0)this.L$0;
                                                                    r.throwOnFailure(object0);
                                                                    d01.setValue(null);
                                                                label_19:
                                                                    r1 = new androidx.compose.foundation.interaction.r(this.$it, null);
                                                                    o o1 = this.$interactionSource;
                                                                    if(o1 != null) {
                                                                        this.L$0 = r1;
                                                                        this.label = 2;
                                                                        if(o1.emit(r1, this) == object1) {
                                                                            return object1;
                                                                        }
                                                                    }
                                                                    break;
                                                                }
                                                                case 2: {
                                                                    androidx.compose.foundation.interaction.r r2 = (androidx.compose.foundation.interaction.r)this.L$0;
                                                                    r.throwOnFailure(object0);
                                                                    r1 = r2;
                                                                    break;
                                                                }
                                                                default: {
                                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                                }
                                                            }
                                                            this.$pressedInteraction.setValue(r1);
                                                            return L.INSTANCE;
                                                        }
                                                    };
                                                    kotlinx.coroutines.l.launch$default(this.$scope, null, null, textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$10, 3, null);
                                                    this.label = 1;
                                                    object0 = ((PressGestureScopeImpl)h0).tryAwaitRelease(this);
                                                    if(object0 == object1) {
                                                        return object1;
                                                    }
                                                    break;
                                                }
                                                case 1: {
                                                    r.throwOnFailure(object0);
                                                    break;
                                                }
                                                default: {
                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                }
                                            }
                                            androidx.compose.foundation.text.TextFieldPressGestureFilterKt.tapPressTextFieldModifier.1.2.1.1.2 textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$20 = new p(((Boolean)object0).booleanValue(), this.$interactionSource, null) {
                                                final o $interactionSource;
                                                final D0 $pressedInteraction;
                                                final boolean $success;
                                                Object L$0;
                                                int label;

                                                {
                                                    this.$pressedInteraction = d00;
                                                    this.$success = z;
                                                    this.$interactionSource = o0;
                                                    super(2, d0);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final d create(Object object0, d d0) {
                                                    return new androidx.compose.foundation.text.TextFieldPressGestureFilterKt.tapPressTextFieldModifier.1.2.1.1.2(this.$pressedInteraction, this.$success, this.$interactionSource, d0);
                                                }

                                                @Override  // U7.p
                                                public Object invoke(Object object0, Object object1) {
                                                    return this.invoke(((V)object0), ((d)object1));
                                                }

                                                public final Object invoke(V v0, d d0) {
                                                    return ((androidx.compose.foundation.text.TextFieldPressGestureFilterKt.tapPressTextFieldModifier.1.2.1.1.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object object0) {
                                                    Object object1 = a.getCOROUTINE_SUSPENDED();
                                                    switch(this.label) {
                                                        case 0: {
                                                            r.throwOnFailure(object0);
                                                            androidx.compose.foundation.interaction.r r0 = (androidx.compose.foundation.interaction.r)this.$pressedInteraction.getValue();
                                                            if(r0 != null) {
                                                                o o0 = this.$interactionSource;
                                                                D0 d00 = this.$pressedInteraction;
                                                                androidx.compose.foundation.interaction.s s0 = this.$success ? new androidx.compose.foundation.interaction.s(r0) : new androidx.compose.foundation.interaction.q(r0);
                                                                if(o0 != null) {
                                                                    this.L$0 = d00;
                                                                    this.label = 1;
                                                                    if(o0.emit(s0, this) == object1) {
                                                                        return object1;
                                                                    }
                                                                }
                                                                d00.setValue(null);
                                                                return L.INSTANCE;
                                                            }
                                                            break;
                                                        }
                                                        case 1: {
                                                            D0 d01 = (D0)this.L$0;
                                                            r.throwOnFailure(object0);
                                                            d01.setValue(null);
                                                            break;
                                                        }
                                                        default: {
                                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                        }
                                                    }
                                                    return L.INSTANCE;
                                                }
                                            };
                                            kotlinx.coroutines.l.launch$default(this.$scope, null, null, textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$20, 3, null);
                                            return L.INSTANCE;
                                        }
                                    };
                                    androidx.compose.foundation.text.TextFieldPressGestureFilterKt.tapPressTextFieldModifier.1.2.1.2 textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$20 = new l() {
                                        final a2 $onTapState;

                                        {
                                            this.$onTapState = a20;
                                            super(1);
                                        }

                                        @Override  // U7.l
                                        public Object invoke(Object object0) {
                                            this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                                            return L.INSTANCE;
                                        }

                                        public final void invoke-k-4lQ0M(long v) {
                                            ((l)this.$onTapState.getValue()).invoke(i.box-impl(v));
                                        }
                                    };
                                    this.label = 1;
                                    return TapGestureDetectorKt.detectTapAndPress(h0, textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$10, textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$20, this) == object1 ? object1 : L.INSTANCE;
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
                    ((s)o0).updateRememberedValue(textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$10);
                    object3 = textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$10;
                }
                w w1 = Q.pointerInput(t0, o3, ((p)object3));
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((androidx.compose.runtime.o)object1), ((Number)object2).intValue());
            }
        }, 1, null) : w0;
    }

    public static w tapPressTextFieldModifier$default(w w0, o o0, boolean z, l l0, int v, Object object0) {
        if((v & 2) != 0) {
            z = true;
        }
        return TextFieldPressGestureFilterKt.tapPressTextFieldModifier(w0, o0, z, l0);
    }
}


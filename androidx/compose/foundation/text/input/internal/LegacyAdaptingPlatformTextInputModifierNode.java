package androidx.compose.foundation.text.input.internal;

import U7.p;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.node.h;
import androidx.compose.ui.node.i;
import androidx.compose.ui.node.t;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.F1;
import androidx.compose.ui.platform.PlatformTextInputModifierNodeKt;
import androidx.compose.ui.platform.a1;
import androidx.compose.ui.platform.r1;
import androidx.compose.ui.v;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.l;

public final class LegacyAdaptingPlatformTextInputModifierNode extends v implements U, h, t, a1 {
    public static final int $stable = 8;
    public V o;
    public LegacyTextFieldState p;
    public TextFieldSelectionManager q;
    public final D0 r;

    public LegacyAdaptingPlatformTextInputModifierNode(V v0, LegacyTextFieldState legacyTextFieldState0, TextFieldSelectionManager textFieldSelectionManager0) {
        super();
        this.o = v0;
        this.p = legacyTextFieldState0;
        this.q = textFieldSelectionManager0;
        this.r = S1.mutableStateOf$default(null, null, 2, null);
    }

    @Override  // androidx.compose.foundation.text.input.internal.U
    public N getLayoutCoordinates() {
        return (N)this.r.getValue();
    }

    @Override  // androidx.compose.foundation.text.input.internal.U
    public LegacyTextFieldState getLegacyTextFieldState() {
        return this.p;
    }

    @Override  // androidx.compose.foundation.text.input.internal.U
    public r1 getSoftwareKeyboardController() {
        return (r1)i.currentValueOf(this, CompositionLocalsKt.getLocalSoftwareKeyboardController());
    }

    @Override  // androidx.compose.foundation.text.input.internal.U
    public TextFieldSelectionManager getTextFieldSelectionManager() {
        return this.q;
    }

    @Override  // androidx.compose.foundation.text.input.internal.U
    public F1 getViewConfiguration() {
        return (F1)i.currentValueOf(this, CompositionLocalsKt.getLocalViewConfiguration());
    }

    @Override  // androidx.compose.foundation.text.input.internal.U
    public N0 launchTextInputSession(p p0) {
        if(!this.isAttached()) {
            return null;
        }
        kotlinx.coroutines.V v0 = this.getCoroutineScope();
        androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode.launchTextInputSession.1 legacyAdaptingPlatformTextInputModifierNode$launchTextInputSession$10 = new p(p0, null) {
            final p $block;
            int label;

            {
                LegacyAdaptingPlatformTextInputModifierNode.this = legacyAdaptingPlatformTextInputModifierNode0;
                this.$block = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode.launchTextInputSession.1(LegacyAdaptingPlatformTextInputModifierNode.this, this.$block, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                return ((androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode.launchTextInputSession.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        if(PlatformTextInputModifierNodeKt.establishTextInputSession(LegacyAdaptingPlatformTextInputModifierNode.this, this.$block, this) == object1) {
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
                throw new KotlinNothingValueException();
            }
        };
        return l.launch$default(v0, null, CoroutineStart.UNDISPATCHED, legacyAdaptingPlatformTextInputModifierNode$launchTextInputSession$10, 1, null);
    }

    @Override  // androidx.compose.ui.v
    public void onAttach() {
        this.o.registerModifier(this);
    }

    @Override  // androidx.compose.ui.v
    public void onDetach() {
        this.o.unregisterModifier(this);
    }

    @Override  // androidx.compose.ui.node.t
    public void onGloballyPositioned(N n0) {
        this.r.setValue(n0);
    }

    public void setLegacyTextFieldState(LegacyTextFieldState legacyTextFieldState0) {
        this.p = legacyTextFieldState0;
    }

    public final void setServiceAdapter(V v0) {
        if(this.isAttached()) {
            this.o.stopInput();
            this.o.unregisterModifier(this);
        }
        this.o = v0;
        if(this.isAttached()) {
            this.o.registerModifier(this);
        }
    }

    public void setTextFieldSelectionManager(TextFieldSelectionManager textFieldSelectionManager0) {
        this.q = textFieldSelectionManager0;
    }
}


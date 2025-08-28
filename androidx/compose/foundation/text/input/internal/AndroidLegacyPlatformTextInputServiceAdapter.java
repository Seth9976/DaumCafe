package androidx.compose.foundation.text.input.internal;

import O.l;
import androidx.compose.foundation.text.handwriting.b;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.input.M;
import androidx.compose.ui.text.input.v;
import kotlin.L;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.O;
import kotlinx.coroutines.flow.Y;

public final class AndroidLegacyPlatformTextInputServiceAdapter extends V {
    public static final int $stable = 8;
    public N0 b;
    public LegacyTextInputMethodRequest c;
    public O d;

    public AndroidLegacyPlatformTextInputServiceAdapter() {
        super();
    }

    public final O a() {
        O o0 = this.d;
        if(o0 != null) {
            return o0;
        }
        if(!b.isStylusHandwritingSupported()) {
            return null;
        }
        O o1 = Y.MutableSharedFlow$default(1, 0, BufferOverflow.DROP_LATEST, 2, null);
        this.d = o1;
        return o1;
    }

    public static final O access$getStylusHandwritingTrigger(AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter0) {
        return androidLegacyPlatformTextInputServiceAdapter0.a();
    }

    public static final void access$setCurrentRequest$p(AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter0, LegacyTextInputMethodRequest legacyTextInputMethodRequest0) {
        androidLegacyPlatformTextInputServiceAdapter0.c = legacyTextInputMethodRequest0;
    }

    public static final void access$startInput$localToScreen(U u0, float[] arr_f) {
        N n0 = ((LegacyAdaptingPlatformTextInputModifierNode)u0).getLayoutCoordinates();
        if(n0 != null) {
            if(!n0.isAttached()) {
                n0 = null;
            }
            if(n0 != null) {
                n0.transformToScreen-58bKbWc(arr_f);
            }
        }
    }

    @Override  // androidx.compose.foundation.text.input.internal.V
    public void notifyFocusedRect(l l0) {
        LegacyTextInputMethodRequest legacyTextInputMethodRequest0 = this.c;
        if(legacyTextInputMethodRequest0 != null) {
            legacyTextInputMethodRequest0.notifyFocusedRect(l0);
        }
    }

    @Override  // androidx.compose.foundation.text.input.internal.V
    public void startInput() {
        U u0 = this.a;
        if(u0 != null) {
            this.b = ((LegacyAdaptingPlatformTextInputModifierNode)u0).launchTextInputSession(new AndroidLegacyPlatformTextInputServiceAdapter.startInput.2(null, this, u0, null));
        }
    }

    @Override  // androidx.compose.foundation.text.input.internal.V
    public void startInput(androidx.compose.ui.text.input.Y y0, v v0, U7.l l0, U7.l l1) {
        androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter.startInput.1 androidLegacyPlatformTextInputServiceAdapter$startInput$10 = new U7.l(this, v0, l0, l1) {
            final v $imeOptions;
            final U7.l $onEditCommand;
            final U7.l $onImeActionPerformed;
            final androidx.compose.ui.text.input.Y $value;

            {
                this.$value = y0;
                AndroidLegacyPlatformTextInputServiceAdapter.this = androidLegacyPlatformTextInputServiceAdapter0;
                this.$imeOptions = v0;
                this.$onEditCommand = l0;
                this.$onImeActionPerformed = l1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((LegacyTextInputMethodRequest)object0));
                return L.INSTANCE;
            }

            public final void invoke(LegacyTextInputMethodRequest legacyTextInputMethodRequest0) {
                legacyTextInputMethodRequest0.startInput(this.$value, AndroidLegacyPlatformTextInputServiceAdapter.this.a, this.$imeOptions, this.$onEditCommand, this.$onImeActionPerformed);
            }
        };
        U u0 = this.a;
        if(u0 != null) {
            this.b = ((LegacyAdaptingPlatformTextInputModifierNode)u0).launchTextInputSession(new AndroidLegacyPlatformTextInputServiceAdapter.startInput.2(androidLegacyPlatformTextInputServiceAdapter$startInput$10, this, u0, null));
        }
    }

    @Override  // androidx.compose.foundation.text.input.internal.V
    public void startStylusHandwriting() {
        O o0 = this.a();
        if(o0 != null) {
            o0.tryEmit(L.INSTANCE);
        }
    }

    @Override  // androidx.compose.foundation.text.input.internal.V
    public void stopInput() {
        N0 n00 = this.b;
        if(n00 != null) {
            L0.cancel$default(n00, null, 1, null);
        }
        this.b = null;
        O o0 = this.a();
        if(o0 != null) {
            o0.resetReplayCache();
        }
    }

    @Override  // androidx.compose.foundation.text.input.internal.V
    public void updateState(androidx.compose.ui.text.input.Y y0, androidx.compose.ui.text.input.Y y1) {
        LegacyTextInputMethodRequest legacyTextInputMethodRequest0 = this.c;
        if(legacyTextInputMethodRequest0 != null) {
            legacyTextInputMethodRequest0.updateState(y0, y1);
        }
    }

    @Override  // androidx.compose.foundation.text.input.internal.V
    public void updateTextLayoutResult(androidx.compose.ui.text.input.Y y0, M m0, a0 a00, U7.l l0, l l1, l l2) {
        LegacyTextInputMethodRequest legacyTextInputMethodRequest0 = this.c;
        if(legacyTextInputMethodRequest0 != null) {
            legacyTextInputMethodRequest0.updateTextLayoutResult(y0, m0, a00, l1, l2);
        }
    }
}


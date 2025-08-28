package androidx.compose.foundation.text;

import U7.l;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.focus.e;
import androidx.compose.ui.focus.m;
import androidx.compose.ui.platform.A0;
import androidx.compose.ui.platform.r1;
import androidx.compose.ui.text.input.s;
import androidx.compose.ui.text.input.t;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class y implements z {
    public static final int $stable = 8;
    public final r1 a;
    public m focusManager;
    public B keyboardActions;

    public y(r1 r10) {
        super();
        this.a = r10;
    }

    @Override  // androidx.compose.foundation.text.z
    public void defaultKeyboardAction-KlQnJC8(int v) {
        s s0 = t.Companion;
        if(t.equals-impl0(v, s0.getNext-eUduSuo())) {
            ((FocusOwnerImpl)this.getFocusManager()).moveFocus-3ESFkO8(e.Companion.getNext-dhqQ-8s());
            return;
        }
        if(t.equals-impl0(v, s0.getPrevious-eUduSuo())) {
            ((FocusOwnerImpl)this.getFocusManager()).moveFocus-3ESFkO8(e.Companion.getPrevious-dhqQ-8s());
            return;
        }
        if(t.equals-impl0(v, s0.getDone-eUduSuo())) {
            r1 r10 = this.a;
            if(r10 != null) {
                ((A0)r10).hide();
            }
        }
        else if(!((t.equals-impl0(v, s0.getGo-eUduSuo()) ? true : t.equals-impl0(v, s0.getSearch-eUduSuo())) ? true : t.equals-impl0(v, s0.getSend-eUduSuo()))) {
            t.equals-impl0(v, s0.getDefault-eUduSuo());
        }
    }

    public final m getFocusManager() {
        m m0 = this.focusManager;
        if(m0 != null) {
            return m0;
        }
        A.throwUninitializedPropertyAccessException("focusManager");
        return null;
    }

    public final B getKeyboardActions() {
        B b0 = this.keyboardActions;
        if(b0 != null) {
            return b0;
        }
        A.throwUninitializedPropertyAccessException("keyboardActions");
        return null;
    }

    public final void runAction-KlQnJC8(int v) {
        l l1;
        s s0 = t.Companion;
        L l0 = null;
        if(t.equals-impl0(v, s0.getDone-eUduSuo())) {
            l1 = this.getKeyboardActions().getOnDone();
        }
        else {
            if(t.equals-impl0(v, s0.getGo-eUduSuo())) {
                l1 = this.getKeyboardActions().getOnGo();
                goto label_22;
            }
            if(t.equals-impl0(v, s0.getNext-eUduSuo())) {
                l1 = this.getKeyboardActions().getOnNext();
                goto label_22;
            }
            if(t.equals-impl0(v, s0.getPrevious-eUduSuo())) {
                l1 = this.getKeyboardActions().getOnPrevious();
                goto label_22;
            }
            if(t.equals-impl0(v, s0.getSearch-eUduSuo())) {
                l1 = this.getKeyboardActions().getOnSearch();
                goto label_22;
            }
            if(t.equals-impl0(v, s0.getSend-eUduSuo())) {
                l1 = this.getKeyboardActions().getOnSend();
            }
            else if((t.equals-impl0(v, s0.getDefault-eUduSuo()) ? true : t.equals-impl0(v, s0.getNone-eUduSuo()))) {
                l1 = null;
            }
            else {
                throw new IllegalStateException("invalid ImeAction");
            }
        }
    label_22:
        if(l1 != null) {
            l1.invoke(this);
            l0 = L.INSTANCE;
        }
        if(l0 == null) {
            this.defaultKeyboardAction-KlQnJC8(v);
        }
    }

    public final void setFocusManager(m m0) {
        this.focusManager = m0;
    }

    public final void setKeyboardActions(B b0) {
        this.keyboardActions = b0;
    }
}


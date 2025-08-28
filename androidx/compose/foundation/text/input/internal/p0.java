package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.z;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.focus.e;
import androidx.compose.ui.focus.m;
import androidx.compose.ui.node.i;
import androidx.compose.ui.platform.A0;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.input.s;
import androidx.compose.ui.text.input.t;

public final class p0 implements z {
    public final TextFieldDecoratorModifierNode a;

    public p0(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode0) {
        super();
        this.a = textFieldDecoratorModifierNode0;
    }

    @Override  // androidx.compose.foundation.text.z
    public void defaultKeyboardAction-KlQnJC8(int v) {
        s s0 = t.Companion;
        TextFieldDecoratorModifierNode textFieldDecoratorModifierNode0 = this.a;
        if(t.equals-impl0(v, s0.getNext-eUduSuo())) {
            ((FocusOwnerImpl)(((m)i.currentValueOf(textFieldDecoratorModifierNode0, CompositionLocalsKt.getLocalFocusManager())))).moveFocus-3ESFkO8(e.Companion.getNext-dhqQ-8s());
            return;
        }
        if(t.equals-impl0(v, s0.getPrevious-eUduSuo())) {
            ((FocusOwnerImpl)(((m)i.currentValueOf(textFieldDecoratorModifierNode0, CompositionLocalsKt.getLocalFocusManager())))).moveFocus-3ESFkO8(e.Companion.getPrevious-dhqQ-8s());
            return;
        }
        if(t.equals-impl0(v, s0.getDone-eUduSuo())) {
            ((A0)TextFieldDecoratorModifierNode.access$requireKeyboardController(textFieldDecoratorModifierNode0)).hide();
        }
    }
}


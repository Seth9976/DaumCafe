package androidx.compose.foundation.text.input.internal;

import O.l;
import O.r;
import T.f;
import T.g;
import U7.a;
import android.view.KeyEvent;
import androidx.compose.foundation.text.K;
import androidx.compose.foundation.text.KeyCommand;
import androidx.compose.foundation.text.V;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text.input.internal.selection.j;
import androidx.compose.foundation.text.input.internal.selection.k;
import androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.foundation.text.input.u;
import androidx.compose.foundation.text.n;
import androidx.compose.foundation.text.s;
import androidx.compose.foundation.text.x;
import androidx.compose.ui.focus.m;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.platform.r1;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.i0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public abstract class TextFieldKeyEventHandler {
    public static final int $stable = 8;
    public final k a;
    public final n b;
    public final s c;

    public TextFieldKeyEventHandler() {
        super();
        this.a = new k();
        this.b = new n();
        this.c = x.getPlatformDefaultKeyMapping();
    }

    public boolean onKeyEvent-6ptp14s(KeyEvent keyEvent0, TransformedTextFieldState transformedTextFieldState0, TextLayoutState textLayoutState0, TextFieldSelectionState textFieldSelectionState0, boolean z, boolean z1, a a0) {
        float f1;
        l l0;
        boolean z2 = false;
        if(!f.equals-impl0(g.getType-ZmokQxo(keyEvent0), f.Companion.getKeyDown-CS__XNY())) {
            return false;
        }
        if(V.isTypedEvent-ZmokQxo(keyEvent0)) {
            Integer integer0 = this.b.consume-ZmokQxo(keyEvent0);
            if(integer0 != null) {
                String s = K.appendCodePointX(new StringBuilder(2), ((int)integer0)).toString();
                if(z) {
                    boolean z3 = s0.isFromSoftKeyboard-ZmokQxo(keyEvent0);
                    u u0 = TransformedTextFieldState.access$getTextFieldState$p(transformedTextFieldState0);
                    u0.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
                    F f0 = u0.getMainBuffer$foundation_release();
                    f0.commitComposition();
                    D.commitText(f0, s, 1);
                    u.access$commitEditAsUser(u0, TransformedTextFieldState.access$getInputTransformation$p(transformedTextFieldState0), !z3, TextFieldEditUndoBehavior.MergeIfPossible);
                    this.a.resetCachedX();
                    return true;
                }
                return false;
            }
        }
        KeyCommand keyCommand0 = this.c.map-ZmokQxo(keyEvent0);
        if(keyCommand0 != null && (!keyCommand0.getEditsText() || z)) {
            boolean z4 = s0.isFromSoftKeyboard-ZmokQxo(keyEvent0);
            a0 a00 = textLayoutState0.getLayoutResult();
            N n0 = textLayoutState0.getTextLayoutNodeCoordinates();
            h0 h00 = null;
            if(n0 == null) {
                f1 = NaNf;
            }
            else {
                if(!n0.isAttached()) {
                    n0 = null;
                }
                if(n0 == null) {
                    f1 = NaNf;
                }
                else {
                    N n1 = textLayoutState0.getDecoratorNodeCoordinates();
                    if(n1 == null) {
                        l0 = null;
                    }
                    else {
                        if(!n1.isAttached()) {
                            n1 = null;
                        }
                        l0 = n1 == null ? null : N.localBoundingBoxOf$default(n1, n0, false, 2, null);
                    }
                    f1 = l0 == null ? NaNf : r.getHeight-impl(l0.getSize-NH-jbRc());
                }
            }
            j j0 = new j(transformedTextFieldState0, a00, z4, f1, this.a);
            switch(r0.$EnumSwitchMapping$0[keyCommand0.ordinal()]) {
                case 1: {
                    textFieldSelectionState0.copy(false);
                    z2 = true;
                    break;
                }
                case 2: {
                    textFieldSelectionState0.paste();
                    z2 = true;
                    break;
                }
                case 3: {
                    textFieldSelectionState0.cut();
                    z2 = true;
                    break;
                }
                case 4: {
                    j0.collapseLeftOr(androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler.onKeyEvent.2.1.INSTANCE);
                    z2 = true;
                    break;
                }
                case 5: {
                    j0.collapseRightOr(androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler.onKeyEvent.2.2.INSTANCE);
                    z2 = true;
                    break;
                }
                case 6: {
                    j0.moveCursorLeftByWord();
                    z2 = true;
                    break;
                }
                case 7: {
                    j0.moveCursorRightByWord();
                    z2 = true;
                    break;
                }
                case 8: {
                    j0.moveCursorPrevByParagraph();
                    z2 = true;
                    break;
                }
                case 9: {
                    j0.moveCursorNextByParagraph();
                    z2 = true;
                    break;
                }
                case 10: {
                    j0.moveCursorUpByLine();
                    z2 = true;
                    break;
                }
                case 11: {
                    j0.moveCursorDownByLine();
                    z2 = true;
                    break;
                }
                case 12: {
                    j0.moveCursorUpByPage();
                    z2 = true;
                    break;
                }
                case 13: {
                    j0.moveCursorDownByPage();
                    z2 = true;
                    break;
                }
                case 14: {
                    j0.moveCursorToLineStart();
                    z2 = true;
                    break;
                }
                case 15: {
                    j0.moveCursorToLineEnd();
                    z2 = true;
                    break;
                }
                case 16: {
                    j0.moveCursorToLineLeftSide();
                    z2 = true;
                    break;
                }
                case 17: {
                    j0.moveCursorToLineRightSide();
                    z2 = true;
                    break;
                }
                case 18: {
                    j0.moveCursorToHome();
                    z2 = true;
                    break;
                }
                case 19: {
                    j0.moveCursorToEnd();
                    z2 = true;
                    break;
                }
                case 20: {
                    if(h0.getCollapsed-impl(j0.getSelection-d9O1mEE())) {
                        Integer integer1 = j0.getPrecedingCharacterIndex();
                        if(integer1.intValue() == -1) {
                            integer1 = null;
                        }
                        if(integer1 != null) {
                            h00 = h0.box-impl(i0.TextRange(integer1.intValue(), h0.getEnd-impl(j0.getSelection-d9O1mEE())));
                        }
                        if(h00 != null) {
                            TransformedTextFieldState.replaceText-M8tDOmk$default(j.access$getState$p(j0), "", h00.unbox-impl(), null, !j.access$isFromSoftKeyboard$p(j0), 4, null);
                        }
                    }
                    else {
                        TransformedTextFieldState.replaceText-M8tDOmk$default(j.access$getState$p(j0), "", j0.getSelection-d9O1mEE(), null, !j.access$isFromSoftKeyboard$p(j0), 4, null);
                    }
                    z2 = true;
                    break;
                }
                case 21: {
                    if(h0.getCollapsed-impl(j0.getSelection-d9O1mEE())) {
                        Integer integer2 = j0.getNextCharacterIndex();
                        if(integer2.intValue() == -1) {
                            integer2 = null;
                        }
                        if(integer2 != null) {
                            h00 = h0.box-impl(i0.TextRange(h0.getStart-impl(j0.getSelection-d9O1mEE()), integer2.intValue()));
                        }
                        if(h00 != null) {
                            TransformedTextFieldState.replaceText-M8tDOmk$default(j.access$getState$p(j0), "", h00.unbox-impl(), null, !j.access$isFromSoftKeyboard$p(j0), 4, null);
                        }
                    }
                    else {
                        TransformedTextFieldState.replaceText-M8tDOmk$default(j.access$getState$p(j0), "", j0.getSelection-d9O1mEE(), null, !j.access$isFromSoftKeyboard$p(j0), 4, null);
                    }
                    z2 = true;
                    break;
                }
                case 22: {
                    if(h0.getCollapsed-impl(j0.getSelection-d9O1mEE())) {
                        TransformedTextFieldState.replaceText-M8tDOmk$default(j.access$getState$p(j0), "", i0.TextRange(j0.getPreviousWordOffset(), h0.getEnd-impl(j0.getSelection-d9O1mEE())), null, !j.access$isFromSoftKeyboard$p(j0), 4, null);
                    }
                    else {
                        TransformedTextFieldState.replaceText-M8tDOmk$default(j.access$getState$p(j0), "", j0.getSelection-d9O1mEE(), null, !j.access$isFromSoftKeyboard$p(j0), 4, null);
                    }
                    z2 = true;
                    break;
                }
                case 23: {
                    if(h0.getCollapsed-impl(j0.getSelection-d9O1mEE())) {
                        TransformedTextFieldState.replaceText-M8tDOmk$default(j.access$getState$p(j0), "", i0.TextRange(h0.getStart-impl(j0.getSelection-d9O1mEE()), j0.getNextWordOffset()), null, !j.access$isFromSoftKeyboard$p(j0), 4, null);
                    }
                    else {
                        TransformedTextFieldState.replaceText-M8tDOmk$default(j.access$getState$p(j0), "", j0.getSelection-d9O1mEE(), null, !j.access$isFromSoftKeyboard$p(j0), 4, null);
                    }
                    z2 = true;
                    break;
                }
                case 24: {
                    if(h0.getCollapsed-impl(j0.getSelection-d9O1mEE())) {
                        TransformedTextFieldState.replaceText-M8tDOmk$default(j.access$getState$p(j0), "", i0.TextRange(j0.getLineStartByOffset(), h0.getEnd-impl(j0.getSelection-d9O1mEE())), null, !j.access$isFromSoftKeyboard$p(j0), 4, null);
                    }
                    else {
                        TransformedTextFieldState.replaceText-M8tDOmk$default(j.access$getState$p(j0), "", j0.getSelection-d9O1mEE(), null, !j.access$isFromSoftKeyboard$p(j0), 4, null);
                    }
                    z2 = true;
                    break;
                }
                case 25: {
                    if(h0.getCollapsed-impl(j0.getSelection-d9O1mEE())) {
                        TransformedTextFieldState.replaceText-M8tDOmk$default(j.access$getState$p(j0), "", i0.TextRange(h0.getStart-impl(j0.getSelection-d9O1mEE()), j0.getLineEndByOffset()), null, !j.access$isFromSoftKeyboard$p(j0), 4, null);
                    }
                    else {
                        TransformedTextFieldState.replaceText-M8tDOmk$default(j.access$getState$p(j0), "", j0.getSelection-d9O1mEE(), null, !j.access$isFromSoftKeyboard$p(j0), 4, null);
                    }
                    z2 = true;
                    break;
                }
                case 26: {
                    if(z1) {
                        a0.invoke();
                    }
                    else {
                        u u1 = TransformedTextFieldState.access$getTextFieldState$p(transformedTextFieldState0);
                        u1.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
                        F f2 = u1.getMainBuffer$foundation_release();
                        f2.commitComposition();
                        D.commitText(f2, "\n", 1);
                        u.access$commitEditAsUser(u1, TransformedTextFieldState.access$getInputTransformation$p(transformedTextFieldState0), true, TextFieldEditUndoBehavior.MergeIfPossible);
                    }
                    z2 = true;
                    break;
                }
                case 27: {
                    if(!z1) {
                        u u2 = TransformedTextFieldState.access$getTextFieldState$p(transformedTextFieldState0);
                        u2.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
                        F f3 = u2.getMainBuffer$foundation_release();
                        f3.commitComposition();
                        D.commitText(f3, "\t", 1);
                        u.access$commitEditAsUser(u2, TransformedTextFieldState.access$getInputTransformation$p(transformedTextFieldState0), true, TextFieldEditUndoBehavior.MergeIfPossible);
                        z2 = true;
                        break;
                    }
                    break;
                }
                case 28: {
                    j0.selectAll();
                    z2 = true;
                    break;
                }
                case 29: {
                    j0.moveCursorLeft().selectMovement();
                    z2 = true;
                    break;
                }
                case 30: {
                    j0.moveCursorRight().selectMovement();
                    z2 = true;
                    break;
                }
                case 0x1F: {
                    j0.moveCursorLeftByWord().selectMovement();
                    z2 = true;
                    break;
                }
                case 0x20: {
                    j0.moveCursorRightByWord().selectMovement();
                    z2 = true;
                    break;
                }
                case 33: {
                    j0.moveCursorPrevByParagraph().selectMovement();
                    z2 = true;
                    break;
                }
                case 34: {
                    j0.moveCursorNextByParagraph().selectMovement();
                    z2 = true;
                    break;
                }
                case 35: {
                    j0.moveCursorToLineStart().selectMovement();
                    z2 = true;
                    break;
                }
                case 36: {
                    j0.moveCursorToLineEnd().selectMovement();
                    z2 = true;
                    break;
                }
                case 37: {
                    j0.moveCursorToLineLeftSide().selectMovement();
                    z2 = true;
                    break;
                }
                case 38: {
                    j0.moveCursorToLineRightSide().selectMovement();
                    z2 = true;
                    break;
                }
                case 39: {
                    j0.moveCursorUpByLine().selectMovement();
                    z2 = true;
                    break;
                }
                case 40: {
                    j0.moveCursorDownByLine().selectMovement();
                    z2 = true;
                    break;
                }
                case 41: {
                    j0.moveCursorUpByPage().selectMovement();
                    z2 = true;
                    break;
                }
                case 42: {
                    j0.moveCursorDownByPage().selectMovement();
                    z2 = true;
                    break;
                }
                case 43: {
                    j0.moveCursorToHome().selectMovement();
                    z2 = true;
                    break;
                }
                case 44: {
                    j0.moveCursorToEnd().selectMovement();
                    z2 = true;
                    break;
                }
                case 45: {
                    j0.deselect();
                    z2 = true;
                    break;
                }
                case 46: {
                    transformedTextFieldState0.undo();
                    z2 = true;
                    break;
                }
                case 0x2F: {
                    transformedTextFieldState0.redo();
                    z2 = true;
                    break;
                }
                default: {
                    z2 = true;
                    break;
                }
            }
            if(!h0.equals-impl0(j0.getSelection-d9O1mEE(), j0.getInitialValue().getSelection-d9O1mEE())) {
                transformedTextFieldState0.selectCharsIn-5zc-tL8(j0.getSelection-d9O1mEE());
            }
        }
        return z2;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/text/input/internal/selection/j;", "Lkotlin/L;", "invoke", "(Landroidx/compose/foundation/text/input/internal/selection/j;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler.onKeyEvent.2.1 extends Lambda implements U7.l {
            public static final androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler.onKeyEvent.2.1 INSTANCE;

            static {
                androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler.onKeyEvent.2.1.INSTANCE = new androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler.onKeyEvent.2.1();
            }

            public androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler.onKeyEvent.2.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((j)object0));
                return L.INSTANCE;
            }

            public final void invoke(j j0) {
                j0.moveCursorLeft();
            }
        }


        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/text/input/internal/selection/j;", "Lkotlin/L;", "invoke", "(Landroidx/compose/foundation/text/input/internal/selection/j;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler.onKeyEvent.2.2 extends Lambda implements U7.l {
            public static final androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler.onKeyEvent.2.2 INSTANCE;

            static {
                androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler.onKeyEvent.2.2.INSTANCE = new androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler.onKeyEvent.2.2();
            }

            public androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler.onKeyEvent.2.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((j)object0));
                return L.INSTANCE;
            }

            public final void invoke(j j0) {
                j0.moveCursorRight();
            }
        }

    }

    public boolean onPreKeyEvent-MyFupTE(KeyEvent keyEvent0, TransformedTextFieldState transformedTextFieldState0, TextFieldSelectionState textFieldSelectionState0, m m0, r1 r10) {
        if(!h0.getCollapsed-impl(transformedTextFieldState0.getVisualText().getSelection-d9O1mEE()) && androidx.compose.foundation.text.r.cancelsTextSelection-ZmokQxo(keyEvent0)) {
            textFieldSelectionState0.deselect();
            return true;
        }
        return false;
    }
}


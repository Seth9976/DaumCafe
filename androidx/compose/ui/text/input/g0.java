package androidx.compose.ui.text.input;

import K0.b;
import V0.u;
import android.view.Choreographer;
import android.view.inputmethod.EditorInfo;
import androidx.compose.ui.text.h0;
import java.util.concurrent.Executor;

public abstract class g0 {
    public static final void access$updateWithEmojiCompat(EditorInfo editorInfo0) {
        if(u.isConfigured()) {
            u.get().updateEditorInfo(editorInfo0);
        }
    }

    public static final Executor asExecutor(Choreographer choreographer0) {
        return new e0(choreographer0);
    }

    public static final void update(EditorInfo editorInfo0, v v0, Y y0) {
        int v1 = v0.getImeAction-eUduSuo();
        s s0 = t.Companion;
        int v2 = 6;
        if(t.equals-impl0(v1, s0.getDefault-eUduSuo())) {
            if(v0.getSingleLine()) {
                goto label_26;
            }
            v2 = 0;
        }
        else {
            if(t.equals-impl0(v1, s0.getNone-eUduSuo())) {
                v2 = 1;
                goto label_26;
            }
            if(t.equals-impl0(v1, s0.getGo-eUduSuo())) {
                v2 = 2;
                goto label_26;
            }
            if(t.equals-impl0(v1, s0.getNext-eUduSuo())) {
                v2 = 5;
                goto label_26;
            }
            if(t.equals-impl0(v1, s0.getPrevious-eUduSuo())) {
                v2 = 7;
                goto label_26;
            }
            if(t.equals-impl0(v1, s0.getSearch-eUduSuo())) {
                v2 = 3;
                goto label_26;
            }
            if(t.equals-impl0(v1, s0.getSend-eUduSuo())) {
                v2 = 4;
            }
            else if(t.equals-impl0(v1, s0.getDone-eUduSuo())) {
            }
            else {
                throw new IllegalStateException("invalid ImeAction");
            }
        }
    label_26:
        editorInfo0.imeOptions = v2;
        Q q0 = v0.getPlatformImeOptions();
        if(q0 != null) {
            String s1 = q0.getPrivateImeOptions();
            if(s1 != null) {
                editorInfo0.privateImeOptions = s1;
            }
        }
        int v3 = v0.getKeyboardType-PjHm6EE();
        B b0 = C.Companion;
        if(C.equals-impl0(v3, b0.getText-PjHm6EE())) {
            editorInfo0.inputType = 1;
        }
        else {
            if(C.equals-impl0(v3, b0.getAscii-PjHm6EE())) {
                editorInfo0.inputType = 1;
                editorInfo0.imeOptions |= 0x80000000;
                goto label_61;
            }
            if(C.equals-impl0(v3, b0.getNumber-PjHm6EE())) {
                editorInfo0.inputType = 2;
                goto label_61;
            }
            if(C.equals-impl0(v3, b0.getPhone-PjHm6EE())) {
                editorInfo0.inputType = 3;
                goto label_61;
            }
            if(C.equals-impl0(v3, b0.getUri-PjHm6EE())) {
                editorInfo0.inputType = 17;
                goto label_61;
            }
            if(C.equals-impl0(v3, b0.getEmail-PjHm6EE())) {
                editorInfo0.inputType = 33;
                goto label_61;
            }
            if(C.equals-impl0(v3, b0.getPassword-PjHm6EE())) {
                editorInfo0.inputType = 0x81;
                goto label_61;
            }
            if(C.equals-impl0(v3, b0.getNumberPassword-PjHm6EE())) {
                editorInfo0.inputType = 18;
            }
            else if(C.equals-impl0(v3, b0.getDecimal-PjHm6EE())) {
                editorInfo0.inputType = 0x2002;
            }
            else {
                throw new IllegalStateException("Invalid Keyboard Type");
            }
        }
    label_61:
        if(!v0.getSingleLine()) {
            int v4 = editorInfo0.inputType;
            if((v4 & 1) == 1) {
                editorInfo0.inputType = v4 | 0x20000;
                if(t.equals-impl0(v0.getImeAction-eUduSuo(), s0.getDefault-eUduSuo())) {
                    editorInfo0.imeOptions |= 0x40000000;
                }
            }
        }
        if((editorInfo0.inputType & 1) == 1) {
            int v5 = v0.getCapitalization-IUNYP9k();
            z z0 = A.Companion;
            if(A.equals-impl0(v5, z0.getCharacters-IUNYP9k())) {
                editorInfo0.inputType |= 0x1000;
            }
            else if(A.equals-impl0(v5, z0.getWords-IUNYP9k())) {
                editorInfo0.inputType |= 0x2000;
            }
            else if(A.equals-impl0(v5, z0.getSentences-IUNYP9k())) {
                editorInfo0.inputType |= 0x4000;
            }
            if(v0.getAutoCorrect()) {
                editorInfo0.inputType |= 0x8000;
            }
        }
        editorInfo0.initialSelStart = h0.getStart-impl(y0.getSelection-d9O1mEE());
        editorInfo0.initialSelEnd = h0.getEnd-impl(y0.getSelection-d9O1mEE());
        b.setInitialSurroundingText(editorInfo0, y0.getText());
        editorInfo0.imeOptions |= 0x2000000;
    }
}


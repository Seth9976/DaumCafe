package androidx.compose.foundation.text.input.internal;

import U7.l;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.PreviewableHandwritingGesture;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.platform.F1;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.input.U;
import androidx.compose.ui.text.input.V;
import androidx.compose.ui.text.input.W;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.text.input.Z;
import androidx.compose.ui.text.input.b;
import androidx.compose.ui.text.input.g;
import androidx.compose.ui.text.input.h;
import androidx.compose.ui.text.input.i;
import androidx.compose.ui.text.input.o;
import androidx.compose.ui.text.input.t;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.jvm.internal.s;

public final class RecordingInputConnection implements InputConnection {
    public static final int $stable = 8;
    public final O a;
    public final boolean b;
    public final LegacyTextFieldState c;
    public final TextFieldSelectionManager d;
    public final F1 e;
    public int f;
    public Y g;
    public int h;
    public boolean i;
    public final ArrayList j;
    public boolean k;

    public RecordingInputConnection(Y y0, O o0, boolean z, LegacyTextFieldState legacyTextFieldState0, TextFieldSelectionManager textFieldSelectionManager0, F1 f10) {
        super();
        this.a = o0;
        this.b = z;
        this.c = legacyTextFieldState0;
        this.d = textFieldSelectionManager0;
        this.e = f10;
        this.g = y0;
        this.j = new ArrayList();
        this.k = true;
    }

    public RecordingInputConnection(Y y0, O o0, boolean z, LegacyTextFieldState legacyTextFieldState0, TextFieldSelectionManager textFieldSelectionManager0, F1 f10, int v, s s0) {
        this(y0, o0, z, ((v & 8) == 0 ? legacyTextFieldState0 : null), ((v & 16) == 0 ? textFieldSelectionManager0 : null), ((v & 0x20) == 0 ? f10 : null));
    }

    public final void a(i i0) {
        try {
            ++this.f;
            this.j.add(i0);
        }
        catch(Throwable throwable0) {
            this.b();
            throw throwable0;
        }
        this.b();
    }

    public final boolean b() {
        int v = this.f - 1;
        this.f = v;
        if(v == 0) {
            ArrayList arrayList0 = this.j;
            if(!arrayList0.isEmpty()) {
                List list0 = s0.toMutableList(arrayList0);
                ((X)this.a).onEditCommands(list0);
                arrayList0.clear();
            }
        }
        return this.f > 0;
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean beginBatchEdit() {
        if(this.k) {
            ++this.f;
            return true;
        }
        return false;
    }

    public final void c(int v) {
        this.sendKeyEvent(new KeyEvent(0, v));
        this.sendKeyEvent(new KeyEvent(1, v));
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean clearMetaKeyStates(int v) {
        return false;
    }

    @Override  // android.view.inputmethod.InputConnection
    public void closeConnection() {
        this.j.clear();
        this.f = 0;
        this.k = false;
        ((X)this.a).onConnectionClosed(this);
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean commitCompletion(CompletionInfo completionInfo0) {
        return false;
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean commitContent(InputContentInfo inputContentInfo0, int v, Bundle bundle0) {
        return false;
    }

    // 去混淆评级： 低(20)
    @Override  // android.view.inputmethod.InputConnection
    public boolean commitCorrection(CorrectionInfo correctionInfo0) {
        return this.k ? this.b : false;
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence charSequence0, int v) {
        boolean z = this.k;
        if(z) {
            this.a(new b(String.valueOf(charSequence0), v));
        }
        return z;
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int v, int v1) {
        if(this.k) {
            this.a(new g(v, v1));
            return true;
        }
        return false;
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int v, int v1) {
        if(this.k) {
            this.a(new h(v, v1));
            return true;
        }
        return false;
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
        return this.b();
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean finishComposingText() {
        if(this.k) {
            this.a(new o());
            return true;
        }
        return false;
    }

    public final boolean getAutoCorrect() {
        return this.b;
    }

    @Override  // android.view.inputmethod.InputConnection
    public int getCursorCapsMode(int v) {
        return TextUtils.getCapsMode(this.g.getText(), h0.getMin-impl(this.g.getSelection-d9O1mEE()), v);
    }

    public final O getEventCallback() {
        return this.a;
    }

    @Override  // android.view.inputmethod.InputConnection
    public ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest0, int v) {
        boolean z = true;
        int v1 = 0;
        if((v & 1) == 0) {
            z = false;
        }
        this.i = z;
        if(z) {
            if(extractedTextRequest0 != null) {
                v1 = extractedTextRequest0.token;
            }
            this.h = v1;
        }
        return g0.access$toExtractedText(this.g);
    }

    @Override  // android.view.inputmethod.InputConnection
    public Handler getHandler() {
        return null;
    }

    public final LegacyTextFieldState getLegacyTextFieldState() {
        return this.c;
    }

    @Override  // android.view.inputmethod.InputConnection
    public CharSequence getSelectedText(int v) {
        return h0.getCollapsed-impl(this.g.getSelection-d9O1mEE()) ? null : Z.getSelectedText(this.g).toString();
    }

    @Override  // android.view.inputmethod.InputConnection
    public CharSequence getTextAfterCursor(int v, int v1) {
        return Z.getTextAfterSelection(this.g, v).toString();
    }

    @Override  // android.view.inputmethod.InputConnection
    public CharSequence getTextBeforeCursor(int v, int v1) {
        return Z.getTextBeforeSelection(this.g, v).toString();
    }

    public final TextFieldSelectionManager getTextFieldSelectionManager() {
        return this.d;
    }

    public final Y getTextFieldValue$foundation_release() {
        return this.g;
    }

    public final F1 getViewConfiguration() {
        return this.e;
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean performContextMenuAction(int v) {
        if(this.k) {
            switch(v) {
                case 0x102001F: {
                    this.a(new W(0, this.g.getText().length()));
                    break;
                }
                case 0x1020020: {
                    this.c(277);
                    return false;
                }
                case 0x1020021: {
                    this.c(278);
                    return false;
                }
                case 0x1020022: {
                    this.c(279);
                    return false;
                }
                default: {
                    return false;
                }
            }
        }
        return false;
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean performEditorAction(int v) {
        int v1;
        if(this.k) {
            if(v == 0) {
                v1 = t.Companion.getDefault-eUduSuo();
            }
            else {
                switch(v) {
                    case 2: {
                        v1 = t.Companion.getGo-eUduSuo();
                        break;
                    }
                    case 3: {
                        v1 = t.Companion.getSearch-eUduSuo();
                        break;
                    }
                    case 4: {
                        v1 = t.Companion.getSend-eUduSuo();
                        break;
                    }
                    case 5: {
                        v1 = t.Companion.getNext-eUduSuo();
                        break;
                    }
                    case 6: {
                        v1 = t.Companion.getDone-eUduSuo();
                        break;
                    }
                    case 7: {
                        v1 = t.Companion.getPrevious-eUduSuo();
                        break;
                    }
                    default: {
                        Log.w("RecordingIC", "IME sends unsupported Editor Action: " + v);
                        v1 = t.Companion.getDefault-eUduSuo();
                    }
                }
            }
            ((X)this.a).onImeAction-KlQnJC8(v1);
            return true;
        }
        return false;
    }

    @Override  // android.view.inputmethod.InputConnection
    public void performHandwritingGesture(HandwritingGesture handwritingGesture0, Executor executor0, IntConsumer intConsumer0) {
        if(Build.VERSION.SDK_INT >= 34) {
            androidx.compose.foundation.text.input.internal.RecordingInputConnection.performHandwritingGesture.1 recordingInputConnection$performHandwritingGesture$10 = new l() {
                {
                    RecordingInputConnection.this = recordingInputConnection0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((i)object0));
                    return L.INSTANCE;
                }

                public final void invoke(i i0) {
                    RecordingInputConnection.this.a(i0);
                }
            };
            androidx.compose.foundation.text.input.internal.i.INSTANCE.performHandwritingGesture(this.c, this.d, handwritingGesture0, this.e, executor0, intConsumer0, recordingInputConnection$performHandwritingGesture$10);
        }
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(String s, Bundle bundle0) {
        return this.k;
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture0, CancellationSignal cancellationSignal0) {
        return Build.VERSION.SDK_INT < 34 ? false : androidx.compose.foundation.text.input.internal.i.INSTANCE.previewHandwritingGesture(this.c, this.d, previewableHandwritingGesture0, cancellationSignal0);
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean reportFullscreenMode(boolean z) {
        return false;
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean requestCursorUpdates(int v) {
        boolean z7;
        boolean z6;
        boolean z5;
        boolean z4;
        boolean z = false;
        if(this.k) {
            int v1 = Build.VERSION.SDK_INT;
            if(v1 >= 33) {
                boolean z1 = (v & 16) != 0;
                boolean z2 = (v & 8) != 0;
                boolean z3 = (v & 4) != 0;
                if(v1 >= 34 && (v & 0x20) != 0) {
                    z = true;
                }
                if(z1 || z2 || z3 || z) {
                    z7 = z;
                    z6 = z3;
                    z5 = z2;
                    z4 = z1;
                }
                else {
                    z4 = true;
                    z5 = true;
                    if(v1 >= 34) {
                        z6 = true;
                        z7 = true;
                    }
                    else {
                        z6 = true;
                        z7 = false;
                    }
                }
            }
            else {
                z4 = true;
                z5 = true;
                z6 = false;
                z7 = false;
            }
            ((X)this.a).onRequestCursorAnchorInfo((v & 1) != 0, (v & 2) != 0, z4, z5, z6, z7);
            return true;
        }
        return false;
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent keyEvent0) {
        if(this.k) {
            ((X)this.a).onKeyEvent(keyEvent0);
            return true;
        }
        return false;
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean setComposingRegion(int v, int v1) {
        boolean z = this.k;
        if(z) {
            this.a(new U(v, v1));
        }
        return z;
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean setComposingText(CharSequence charSequence0, int v) {
        boolean z = this.k;
        if(z) {
            this.a(new V(String.valueOf(charSequence0), v));
        }
        return z;
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean setSelection(int v, int v1) {
        if(this.k) {
            this.a(new W(v, v1));
            return true;
        }
        return false;
    }

    public final void setTextFieldValue$foundation_release(Y y0) {
        this.g = y0;
    }

    public final void updateInputState(Y y0, P p0) {
        if(!this.k) {
            return;
        }
        this.setTextFieldValue$foundation_release(y0);
        if(this.i) {
            ((InputMethodManagerImpl)p0).updateExtractedText(this.h, g0.access$toExtractedText(y0));
        }
        h0 h00 = y0.getComposition-MzsxiRA();
        int v = -1;
        int v1 = h00 == null ? -1 : h0.getMin-impl(h00.unbox-impl());
        h0 h01 = y0.getComposition-MzsxiRA();
        if(h01 != null) {
            v = h0.getMax-impl(h01.unbox-impl());
        }
        ((InputMethodManagerImpl)p0).updateSelection(h0.getMin-impl(y0.getSelection-d9O1mEE()), h0.getMax-impl(y0.getSelection-d9O1mEE()), v1, v);
    }
}


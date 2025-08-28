package androidx.compose.foundation.text.input.internal;

import U7.a;
import U7.l;
import W7.d;
import android.graphics.Rect;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.platform.F1;
import androidx.compose.ui.platform.Z0;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.input.M;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.text.input.t;
import androidx.compose.ui.text.input.v;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.n;

public final class LegacyTextInputMethodRequest implements Z0 {
    public static final int $stable = 8;
    public final View a;
    public final P b;
    public l c;
    public l d;
    public LegacyTextFieldState e;
    public TextFieldSelectionManager f;
    public F1 g;
    public Y h;
    public v i;
    public final ArrayList j;
    public final kotlin.l k;
    public Rect l;
    public final T m;

    public LegacyTextInputMethodRequest(View view0, l l0, P p0) {
        super();
        this.a = view0;
        this.b = p0;
        this.c = androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest.onEditCommand.1.INSTANCE;
        this.d = androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest.onImeActionPerformed.1.INSTANCE;
        this.h = new Y("", h0.Companion.getZero-d9O1mEE(), null, 4, null);
        this.i = v.Companion.getDefault();
        this.j = new ArrayList();
        androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest.baseInputConnection.2 legacyTextInputMethodRequest$baseInputConnection$20 = new a() {
            {
                LegacyTextInputMethodRequest.this = legacyTextInputMethodRequest0;
                super(0);
            }

            public final BaseInputConnection invoke() {
                return new BaseInputConnection(LegacyTextInputMethodRequest.this.getView(), false);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        this.k = n.lazy(LazyThreadSafetyMode.NONE, legacyTextInputMethodRequest$baseInputConnection$20);
        this.m = new T(l0, p0);

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u00032\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Landroidx/compose/ui/text/input/i;", "it", "Lkotlin/L;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest.onEditCommand.1 extends Lambda implements l {
            public static final androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest.onEditCommand.1 INSTANCE;

            static {
                androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest.onEditCommand.1.INSTANCE = new androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest.onEditCommand.1();
            }

            public androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest.onEditCommand.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((List)object0));
                return L.INSTANCE;
            }

            public final void invoke(List list0) {
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/text/input/t;", "it", "Lkotlin/L;", "invoke-KlQnJC8", "(I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest.onImeActionPerformed.1 extends Lambda implements l {
            public static final androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest.onImeActionPerformed.1 INSTANCE;

            static {
                androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest.onImeActionPerformed.1.INSTANCE = new androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest.onImeActionPerformed.1();
            }

            public androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest.onImeActionPerformed.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke-KlQnJC8(((t)object0).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-KlQnJC8(int v) {
            }
        }

    }

    public static final BaseInputConnection access$getBaseInputConnection(LegacyTextInputMethodRequest legacyTextInputMethodRequest0) {
        return (BaseInputConnection)legacyTextInputMethodRequest0.k.getValue();
    }

    @Override  // androidx.compose.ui.platform.Z0
    public InputConnection createInputConnection(EditorInfo editorInfo0) {
        return this.createInputConnection(editorInfo0);
    }

    public RecordingInputConnection createInputConnection(EditorInfo editorInfo0) {
        I.update-pLxbY9I$default(editorInfo0, this.h.getText(), this.h.getSelection-d9O1mEE(), this.i, null, 8, null);
        W.access$updateWithEmojiCompat(editorInfo0);
        Y y0 = this.h;
        boolean z = this.i.getAutoCorrect();
        RecordingInputConnection recordingInputConnection0 = new RecordingInputConnection(y0, new X(this), z, this.e, this.f, this.g);
        WeakReference weakReference0 = new WeakReference(recordingInputConnection0);
        this.j.add(weakReference0);
        return recordingInputConnection0;
    }

    public final Rect getFocusedRect$foundation_release() {
        return this.l;
    }

    public final Y getState() {
        return this.h;
    }

    public final View getView() {
        return this.a;
    }

    public final void notifyFocusedRect(O.l l0) {
        this.l = new Rect(d.roundToInt(l0.getLeft()), d.roundToInt(l0.getTop()), d.roundToInt(l0.getRight()), d.roundToInt(l0.getBottom()));
        if(this.j.isEmpty()) {
            Rect rect0 = this.l;
            if(rect0 != null) {
                Rect rect1 = new Rect(rect0);
                this.a.requestRectangleOnScreen(rect1);
            }
        }
    }

    public final void setFocusedRect$foundation_release(Rect rect0) {
        this.l = rect0;
    }

    public final void startInput(Y y0, U u0, v v0, l l0, l l1) {
        this.h = y0;
        this.i = v0;
        this.c = l0;
        this.d = l1;
        F1 f10 = null;
        this.e = u0 == null ? null : ((LegacyAdaptingPlatformTextInputModifierNode)u0).getLegacyTextFieldState();
        this.f = u0 == null ? null : ((LegacyAdaptingPlatformTextInputModifierNode)u0).getTextFieldSelectionManager();
        if(u0 != null) {
            f10 = ((LegacyAdaptingPlatformTextInputModifierNode)u0).getViewConfiguration();
        }
        this.g = f10;
    }

    public final void updateState(Y y0, Y y1) {
        boolean z = !h0.equals-impl0(this.h.getSelection-d9O1mEE(), y1.getSelection-d9O1mEE()) || !A.areEqual(this.h.getComposition-MzsxiRA(), y1.getComposition-MzsxiRA());
        this.h = y1;
        ArrayList arrayList0 = this.j;
        int v1 = arrayList0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            RecordingInputConnection recordingInputConnection0 = (RecordingInputConnection)((WeakReference)arrayList0.get(v2)).get();
            if(recordingInputConnection0 != null) {
                recordingInputConnection0.setTextFieldValue$foundation_release(y1);
            }
        }
        this.m.invalidate();
        boolean z1 = A.areEqual(y0, y1);
        P p0 = this.b;
        if(z1) {
            if(z) {
                int v3 = h0.getMin-impl(y1.getSelection-d9O1mEE());
                int v4 = h0.getMax-impl(y1.getSelection-d9O1mEE());
                h0 h00 = this.h.getComposition-MzsxiRA();
                int v5 = -1;
                int v6 = h00 == null ? -1 : h0.getMin-impl(h00.unbox-impl());
                h0 h01 = this.h.getComposition-MzsxiRA();
                if(h01 != null) {
                    v5 = h0.getMax-impl(h01.unbox-impl());
                }
                ((InputMethodManagerImpl)p0).updateSelection(v3, v4, v6, v5);
            }
            return;
        }
        if(y0 != null && (!A.areEqual(y0.getText(), y1.getText()) || h0.equals-impl0(y0.getSelection-d9O1mEE(), y1.getSelection-d9O1mEE()) && !A.areEqual(y0.getComposition-MzsxiRA(), y1.getComposition-MzsxiRA()))) {
            ((InputMethodManagerImpl)p0).restartInput();
            return;
        }
        int v7 = arrayList0.size();
        for(int v = 0; v < v7; ++v) {
            RecordingInputConnection recordingInputConnection1 = (RecordingInputConnection)((WeakReference)arrayList0.get(v)).get();
            if(recordingInputConnection1 != null) {
                recordingInputConnection1.updateInputState(this.h, p0);
            }
        }
    }

    public final void updateTextLayoutResult(Y y0, M m0, a0 a00, O.l l0, O.l l1) {
        this.m.updateTextLayoutResult(y0, m0, a00, l0, l1);
    }
}


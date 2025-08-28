package androidx.compose.ui.text.input;

import U7.a;
import U7.l;
import W7.d;
import android.graphics.Rect;
import android.view.Choreographer;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.runtime.collection.e;
import androidx.compose.ui.input.pointer.N;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.h0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.L;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.n;

public final class TextInputServiceAndroid implements S {
    public static final int $stable = 8;
    public final View a;
    public final x b;
    public final Executor c;
    public boolean d;
    public l e;
    public l f;
    public Y g;
    public v h;
    public final ArrayList i;
    public final kotlin.l j;
    public Rect k;
    public final CursorAnchorInfoController l;
    public final e m;
    public b0 n;

    public TextInputServiceAndroid(View view0, N n0) {
        this(view0, n0, new InputMethodManagerImpl(view0), null, 8, null);
    }

    public TextInputServiceAndroid(View view0, N n0, x x0, Executor executor0) {
        super();
        this.a = view0;
        this.b = x0;
        this.c = executor0;
        this.e = androidx.compose.ui.text.input.TextInputServiceAndroid.onEditCommand.1.INSTANCE;
        this.f = androidx.compose.ui.text.input.TextInputServiceAndroid.onImeActionPerformed.1.INSTANCE;
        this.g = new Y("", h0.Companion.getZero-d9O1mEE(), null, 4, null);
        this.h = v.Companion.getDefault();
        this.i = new ArrayList();
        androidx.compose.ui.text.input.TextInputServiceAndroid.baseInputConnection.2 textInputServiceAndroid$baseInputConnection$20 = new a() {
            {
                TextInputServiceAndroid.this = textInputServiceAndroid0;
                super(0);
            }

            public final BaseInputConnection invoke() {
                return new BaseInputConnection(TextInputServiceAndroid.this.getView(), false);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        this.j = n.lazy(LazyThreadSafetyMode.NONE, textInputServiceAndroid$baseInputConnection$20);
        this.l = new CursorAnchorInfoController(n0, x0);
        this.m = new e(new TextInputServiceAndroid.TextInputCommand[16], 0);

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u00032\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Landroidx/compose/ui/text/input/i;", "it", "Lkotlin/L;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.text.input.TextInputServiceAndroid.onEditCommand.1 extends Lambda implements l {
            public static final androidx.compose.ui.text.input.TextInputServiceAndroid.onEditCommand.1 INSTANCE;

            static {
                androidx.compose.ui.text.input.TextInputServiceAndroid.onEditCommand.1.INSTANCE = new androidx.compose.ui.text.input.TextInputServiceAndroid.onEditCommand.1();
            }

            public androidx.compose.ui.text.input.TextInputServiceAndroid.onEditCommand.1() {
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
        final class androidx.compose.ui.text.input.TextInputServiceAndroid.onImeActionPerformed.1 extends Lambda implements l {
            public static final androidx.compose.ui.text.input.TextInputServiceAndroid.onImeActionPerformed.1 INSTANCE;

            static {
                androidx.compose.ui.text.input.TextInputServiceAndroid.onImeActionPerformed.1.INSTANCE = new androidx.compose.ui.text.input.TextInputServiceAndroid.onImeActionPerformed.1();
            }

            public androidx.compose.ui.text.input.TextInputServiceAndroid.onImeActionPerformed.1() {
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

    public TextInputServiceAndroid(View view0, N n0, x x0, Executor executor0, int v, s s0) {
        if((v & 8) != 0) {
            executor0 = g0.asExecutor(Choreographer.getInstance());
        }
        this(view0, n0, x0, executor0);
    }

    public final void a(TextInputServiceAndroid.TextInputCommand textInputServiceAndroid$TextInputCommand0) {
        this.m.add(textInputServiceAndroid$TextInputCommand0);
        if(this.n == null) {
            b0 b00 = new b0(this);
            this.c.execute(b00);
            this.n = b00;
        }
    }

    public static final BaseInputConnection access$getBaseInputConnection(TextInputServiceAndroid textInputServiceAndroid0) {
        return (BaseInputConnection)textInputServiceAndroid0.j.getValue();
    }

    public final InputConnection createInputConnection(EditorInfo editorInfo0) {
        if(!this.d) {
            return null;
        }
        g0.update(editorInfo0, this.h, this.g);
        g0.access$updateWithEmojiCompat(editorInfo0);
        Y y0 = this.g;
        boolean z = this.h.getAutoCorrect();
        InputConnection inputConnection0 = new T(y0, new d0(this), z);
        WeakReference weakReference0 = new WeakReference(inputConnection0);
        this.i.add(weakReference0);
        return inputConnection0;
    }

    public final Y getState$ui_release() {
        return this.g;
    }

    public final View getView() {
        return this.a;
    }

    @Override  // androidx.compose.ui.text.input.S
    public void hideSoftwareKeyboard() {
        this.a(TextInputServiceAndroid.TextInputCommand.HideKeyboard);
    }

    public final boolean isEditorFocused() {
        return this.d;
    }

    @Override  // androidx.compose.ui.text.input.S
    @f
    public void notifyFocusedRect(O.l l0) {
        this.k = new Rect(d.roundToInt(l0.getLeft()), d.roundToInt(l0.getTop()), d.roundToInt(l0.getRight()), d.roundToInt(l0.getBottom()));
        if(this.i.isEmpty()) {
            Rect rect0 = this.k;
            if(rect0 != null) {
                Rect rect1 = new Rect(rect0);
                this.a.requestRectangleOnScreen(rect1);
            }
        }
    }

    @Override  // androidx.compose.ui.text.input.S
    public void showSoftwareKeyboard() {
        this.a(TextInputServiceAndroid.TextInputCommand.ShowKeyboard);
    }

    @Override  // androidx.compose.ui.text.input.S
    public void startInput() {
        this.a(TextInputServiceAndroid.TextInputCommand.StartInput);
    }

    @Override  // androidx.compose.ui.text.input.S
    public void startInput(Y y0, v v0, l l0, l l1) {
        this.d = true;
        this.g = y0;
        this.h = v0;
        this.e = l0;
        this.f = l1;
        this.a(TextInputServiceAndroid.TextInputCommand.StartInput);
    }

    @Override  // androidx.compose.ui.text.input.S
    public void stopInput() {
        this.d = false;
        this.e = androidx.compose.ui.text.input.TextInputServiceAndroid.stopInput.1.INSTANCE;
        this.f = androidx.compose.ui.text.input.TextInputServiceAndroid.stopInput.2.INSTANCE;
        this.k = null;
        this.a(TextInputServiceAndroid.TextInputCommand.StopInput);

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u00032\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Landroidx/compose/ui/text/input/i;", "it", "Lkotlin/L;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.text.input.TextInputServiceAndroid.stopInput.1 extends Lambda implements l {
            public static final androidx.compose.ui.text.input.TextInputServiceAndroid.stopInput.1 INSTANCE;

            static {
                androidx.compose.ui.text.input.TextInputServiceAndroid.stopInput.1.INSTANCE = new androidx.compose.ui.text.input.TextInputServiceAndroid.stopInput.1();
            }

            public androidx.compose.ui.text.input.TextInputServiceAndroid.stopInput.1() {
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
        final class androidx.compose.ui.text.input.TextInputServiceAndroid.stopInput.2 extends Lambda implements l {
            public static final androidx.compose.ui.text.input.TextInputServiceAndroid.stopInput.2 INSTANCE;

            static {
                androidx.compose.ui.text.input.TextInputServiceAndroid.stopInput.2.INSTANCE = new androidx.compose.ui.text.input.TextInputServiceAndroid.stopInput.2();
            }

            public androidx.compose.ui.text.input.TextInputServiceAndroid.stopInput.2() {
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

    @Override  // androidx.compose.ui.text.input.S
    public void updateState(Y y0, Y y1) {
        boolean z = !h0.equals-impl0(this.g.getSelection-d9O1mEE(), y1.getSelection-d9O1mEE()) || !A.areEqual(this.g.getComposition-MzsxiRA(), y1.getComposition-MzsxiRA());
        this.g = y1;
        ArrayList arrayList0 = this.i;
        int v1 = arrayList0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            T t0 = (T)((WeakReference)arrayList0.get(v2)).get();
            if(t0 != null) {
                t0.setMTextFieldValue$ui_release(y1);
            }
        }
        this.l.invalidate();
        boolean z1 = A.areEqual(y0, y1);
        x x0 = this.b;
        if(z1) {
            if(z) {
                int v3 = h0.getMin-impl(y1.getSelection-d9O1mEE());
                int v4 = h0.getMax-impl(y1.getSelection-d9O1mEE());
                h0 h00 = this.g.getComposition-MzsxiRA();
                int v5 = -1;
                int v6 = h00 == null ? -1 : h0.getMin-impl(h00.unbox-impl());
                h0 h01 = this.g.getComposition-MzsxiRA();
                if(h01 != null) {
                    v5 = h0.getMax-impl(h01.unbox-impl());
                }
                ((InputMethodManagerImpl)x0).updateSelection(v3, v4, v6, v5);
            }
            return;
        }
        if(y0 != null && (!A.areEqual(y0.getText(), y1.getText()) || h0.equals-impl0(y0.getSelection-d9O1mEE(), y1.getSelection-d9O1mEE()) && !A.areEqual(y0.getComposition-MzsxiRA(), y1.getComposition-MzsxiRA()))) {
            ((InputMethodManagerImpl)x0).restartInput();
            return;
        }
        int v7 = arrayList0.size();
        for(int v = 0; v < v7; ++v) {
            T t1 = (T)((WeakReference)arrayList0.get(v)).get();
            if(t1 != null) {
                t1.updateInputState(this.g, x0);
            }
        }
    }

    @Override  // androidx.compose.ui.text.input.S
    public void updateTextLayoutResult(Y y0, M m0, a0 a00, l l0, O.l l1, O.l l2) {
        this.l.updateTextLayoutResult(y0, m0, a00, l0, l1, l2);
    }
}


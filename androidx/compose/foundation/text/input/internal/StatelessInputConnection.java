package androidx.compose.foundation.text.input.internal;

import K0.f;
import U7.l;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.PreviewableHandwritingGesture;
import androidx.compose.foundation.text.input.m;
import androidx.compose.runtime.collection.e;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.input.t;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public final class StatelessInputConnection implements InputConnection {
    public static final int $stable = 8;
    public final B0 a;
    public int b;
    public final e c;
    public final InputConnection d;

    public StatelessInputConnection(B0 b00, EditorInfo editorInfo0) {
        super();
        this.a = b00;
        this.c = new e(new l[16], 0);
        this.d = f.createWrapper(new k0(this, false), editorInfo0, new j0(this));  // 初始化器: Landroid/view/inputmethod/InputConnectionWrapper;-><init>(Landroid/view/inputmethod/InputConnection;Z)V
    }

    public final void a(l l0) {
        try {
            ++this.b;
            this.c.add(l0);
        }
        catch(Throwable throwable0) {
            this.b();
            throw throwable0;
        }
        this.b();
    }

    public static final e access$getEditCommands$p(StatelessInputConnection statelessInputConnection0) {
        return statelessInputConnection0.c;
    }

    public static final void access$logDebug(StatelessInputConnection statelessInputConnection0, String s) {
        statelessInputConnection0.getClass();
    }

    public final boolean b() {
        int v = this.b - 1;
        this.b = v;
        if(v == 0) {
            e e0 = this.c;
            if(e0.isNotEmpty()) {
                StatelessInputConnection.endBatchEditInternal.1 statelessInputConnection$endBatchEditInternal$10 = new StatelessInputConnection.endBatchEditInternal.1(this);
                ((androidx.compose.foundation.text.input.internal.f)this.a).requestEdit(statelessInputConnection$endBatchEditInternal$10);
                e0.clear();
            }
        }
        return this.b > 0;
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean beginBatchEdit() {
        ++this.b;
        return true;
    }

    public final androidx.compose.foundation.text.input.l c() {
        return ((androidx.compose.foundation.text.input.internal.f)this.a).getText();
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean clearMetaKeyStates(int v) {
        return false;
    }

    @Override  // android.view.inputmethod.InputConnection
    public void closeConnection() {
        this.c.clear();
        this.b = 0;
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean commitCompletion(CompletionInfo completionInfo0) {
        Objects.toString((completionInfo0 == null ? null : completionInfo0.getText()));
        return false;
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean commitContent(InputContentInfo inputContentInfo0, int v, Bundle bundle0) {
        Objects.toString(inputContentInfo0);
        Objects.toString(bundle0);
        return g.INSTANCE.commitContent(this.d, inputContentInfo0, v, bundle0);
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean commitCorrection(CorrectionInfo correctionInfo0) {
        return true;
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence charSequence0, int v) {
        Objects.toString(charSequence0);
        this.a(new l(v) {
            final int $newCursorPosition;
            final CharSequence $text;

            {
                this.$text = charSequence0;
                this.$newCursorPosition = v;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((F)object0));
                return L.INSTANCE;
            }

            public final void invoke(F f0) {
                D.commitText(f0, String.valueOf(this.$text), this.$newCursorPosition);
            }
        });
        return true;
    }

    public final void d(int v) {
        this.sendKeyEvent(new KeyEvent(0, v));
        this.sendKeyEvent(new KeyEvent(1, v));
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int v, int v1) {
        this.a(new l(v1) {
            final int $afterLength;
            final int $beforeLength;

            {
                this.$beforeLength = v;
                this.$afterLength = v1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((F)object0));
                return L.INSTANCE;
            }

            public final void invoke(F f0) {
                D.deleteSurroundingText(f0, this.$beforeLength, this.$afterLength);
            }
        });
        return true;
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int v, int v1) {
        this.a(new l(v1) {
            final int $afterLength;
            final int $beforeLength;

            {
                this.$beforeLength = v;
                this.$afterLength = v1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((F)object0));
                return L.INSTANCE;
            }

            public final void invoke(F f0) {
                D.deleteSurroundingTextInCodePoints(f0, this.$beforeLength, this.$afterLength);
            }
        });
        return true;
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
        return this.b();
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean finishComposingText() {
        this.a(androidx.compose.foundation.text.input.internal.StatelessInputConnection.finishComposingText.1.INSTANCE);
        return true;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/text/input/internal/F;", "Lkotlin/L;", "invoke", "(Landroidx/compose/foundation/text/input/internal/F;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.text.input.internal.StatelessInputConnection.finishComposingText.1 extends Lambda implements l {
            public static final androidx.compose.foundation.text.input.internal.StatelessInputConnection.finishComposingText.1 INSTANCE;

            static {
                androidx.compose.foundation.text.input.internal.StatelessInputConnection.finishComposingText.1.INSTANCE = new androidx.compose.foundation.text.input.internal.StatelessInputConnection.finishComposingText.1();
            }

            public androidx.compose.foundation.text.input.internal.StatelessInputConnection.finishComposingText.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((F)object0));
                return L.INSTANCE;
            }

            public final void invoke(F f0) {
                D.finishComposingText(f0);
            }
        }

    }

    @Override  // android.view.inputmethod.InputConnection
    public int getCursorCapsMode(int v) {
        return TextUtils.getCapsMode(this.c(), h0.getMin-impl(this.c().getSelection-d9O1mEE()), v);
    }

    @Override  // android.view.inputmethod.InputConnection
    public ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest0, int v) {
        Objects.toString(extractedTextRequest0);
        return l0.access$toExtractedText(this.c());
    }

    @Override  // android.view.inputmethod.InputConnection
    public Handler getHandler() {
        return null;
    }

    @Override  // android.view.inputmethod.InputConnection
    public CharSequence getSelectedText(int v) {
        return h0.getCollapsed-impl(this.c().getSelection-d9O1mEE()) ? null : m.getSelectedText(this.c()).toString();
    }

    @Override  // android.view.inputmethod.InputConnection
    public CharSequence getTextAfterCursor(int v, int v1) {
        return m.getTextAfterSelection(this.c(), v).toString();
    }

    @Override  // android.view.inputmethod.InputConnection
    public CharSequence getTextBeforeCursor(int v, int v1) {
        return m.getTextBeforeSelection(this.c(), v).toString();
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean performContextMenuAction(int v) {
        switch(v) {
            case 0x102001F: {
                this.a(new l() {
                    {
                        StatelessInputConnection.this = statelessInputConnection0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((F)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(F f0) {
                        f0.setSelection(0, StatelessInputConnection.this.c().length());
                    }
                });
                return false;
            }
            case 0x1020020: {
                this.d(277);
                return false;
            }
            case 0x1020021: {
                this.d(278);
                return false;
            }
            case 0x1020022: {
                this.d(279);
                return false;
            }
            default: {
                return false;
            }
        }
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean performEditorAction(int v) {
        int v1;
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
                    v1 = t.Companion.getDefault-eUduSuo();
                }
            }
        }
        ((androidx.compose.foundation.text.input.internal.f)this.a).onImeAction-KlQnJC8(v1);
        return true;
    }

    @Override  // android.view.inputmethod.InputConnection
    public void performHandwritingGesture(HandwritingGesture handwritingGesture0, Executor executor0, IntConsumer intConsumer0) {
        Objects.toString(handwritingGesture0);
        Objects.toString(executor0);
        Objects.toString(intConsumer0);
        if(Build.VERSION.SDK_INT < 34) {
            return;
        }
        j.INSTANCE.performHandwritingGesture(this.a, handwritingGesture0, executor0, intConsumer0);
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(String s, Bundle bundle0) {
        Objects.toString(bundle0);
        return this.d.performPrivateCommand(s, bundle0);
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture0, CancellationSignal cancellationSignal0) {
        Objects.toString(previewableHandwritingGesture0);
        Objects.toString(cancellationSignal0);
        return Build.VERSION.SDK_INT >= 34 ? j.INSTANCE.previewHandwritingGesture(this.a, previewableHandwritingGesture0, cancellationSignal0) : false;
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean reportFullscreenMode(boolean z) {
        return false;
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean requestCursorUpdates(int v) {
        ((androidx.compose.foundation.text.input.internal.f)this.a).requestCursorUpdates(v);
        return true;
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent keyEvent0) {
        Objects.toString(keyEvent0);
        ((androidx.compose.foundation.text.input.internal.f)this.a).sendKeyEvent(keyEvent0);
        return true;
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean setComposingRegion(int v, int v1) {
        this.a(new l(v1) {
            final int $end;
            final int $start;

            {
                this.$start = v;
                this.$end = v1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((F)object0));
                return L.INSTANCE;
            }

            public final void invoke(F f0) {
                D.setComposingRegion(f0, this.$start, this.$end);
            }
        });
        return true;
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean setComposingText(CharSequence charSequence0, int v) {
        Objects.toString(charSequence0);
        this.a(new l(v) {
            final int $newCursorPosition;
            final CharSequence $text;

            {
                this.$text = charSequence0;
                this.$newCursorPosition = v;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((F)object0));
                return L.INSTANCE;
            }

            public final void invoke(F f0) {
                D.setComposingText(f0, String.valueOf(this.$text), this.$newCursorPosition);
            }
        });
        return true;
    }

    @Override  // android.view.inputmethod.InputConnection
    public boolean setSelection(int v, int v1) {
        this.a(new l(v1) {
            final int $end;
            final int $start;

            {
                this.$start = v;
                this.$end = v1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((F)object0));
                return L.INSTANCE;
            }

            public final void invoke(F f0) {
                f0.setSelection(this.$start, this.$end);
            }
        });
        return true;
    }
}


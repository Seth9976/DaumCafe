package androidx.compose.foundation.text.input.internal;

import U7.a;
import android.os.Build.VERSION;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.k0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;

public final class InputMethodManagerImpl implements P {
    public static final int $stable = 8;
    public final View a;
    public final l b;
    public final k0 c;

    public InputMethodManagerImpl(View view0) {
        super();
        this.a = view0;
        androidx.compose.foundation.text.input.internal.InputMethodManagerImpl.imm.2 inputMethodManagerImpl$imm$20 = new a() {
            {
                InputMethodManagerImpl.this = inputMethodManagerImpl0;
                super(0);
            }

            public final InputMethodManager invoke() {
                Object object0 = InputMethodManagerImpl.access$getView$p(InputMethodManagerImpl.this).getContext().getSystemService("input_method");
                A.checkNotNull(object0, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                return (InputMethodManager)object0;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        this.b = n.lazy(LazyThreadSafetyMode.NONE, inputMethodManagerImpl$imm$20);
        this.c = new k0(view0);
    }

    public final InputMethodManager a() {
        return (InputMethodManager)this.b.getValue();
    }

    public static final View access$getView$p(InputMethodManagerImpl inputMethodManagerImpl0) {
        return inputMethodManagerImpl0.a;
    }

    @Override  // androidx.compose.foundation.text.input.internal.P
    public void hideSoftInput() {
        this.c.hide();
    }

    @Override  // androidx.compose.foundation.text.input.internal.P
    public boolean isActive() {
        return this.a().isActive(this.a);
    }

    @Override  // androidx.compose.foundation.text.input.internal.P
    public void restartInput() {
        this.a().restartInput(this.a);
    }

    @Override  // androidx.compose.foundation.text.input.internal.P
    public void showSoftInput() {
        this.c.show();
    }

    @Override  // androidx.compose.foundation.text.input.internal.P
    public void startStylusHandwriting() {
        if(Build.VERSION.SDK_INT >= 34) {
            InputMethodManager inputMethodManager0 = this.a();
            k.INSTANCE.startStylusHandwriting(inputMethodManager0, this.a);
        }
    }

    @Override  // androidx.compose.foundation.text.input.internal.P
    public void updateCursorAnchorInfo(CursorAnchorInfo cursorAnchorInfo0) {
        this.a().updateCursorAnchorInfo(this.a, cursorAnchorInfo0);
    }

    @Override  // androidx.compose.foundation.text.input.internal.P
    public void updateExtractedText(int v, ExtractedText extractedText0) {
        this.a().updateExtractedText(this.a, v, extractedText0);
    }

    @Override  // androidx.compose.foundation.text.input.internal.P
    public void updateSelection(int v, int v1, int v2, int v3) {
        this.a().updateSelection(this.a, v, v1, v2, v3);
    }
}


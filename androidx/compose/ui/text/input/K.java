package androidx.compose.ui.text.input;

import androidx.compose.ui.text.AnnotatedStringKt;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.i0;
import java.util.List;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;

public final class k {
    public static final int $stable = 8;
    public Y a;
    public m b;

    public k() {
        super();
        this.a = new Y(AnnotatedStringKt.emptyAnnotatedString(), h0.Companion.getZero-d9O1mEE(), null, null);
        this.b = new m(this.a.getAnnotatedString(), this.a.getSelection-d9O1mEE(), null);
    }

    public static final String access$toStringForLog(k k0, i i0) {
        k0.getClass();
        if(i0 instanceof b) {
            return "CommitTextCommand(text.length=" + ((b)i0).getText().length() + ", newCursorPosition=" + ((b)i0).getNewCursorPosition() + ')';
        }
        if(i0 instanceof V) {
            return "SetComposingTextCommand(text.length=" + ((V)i0).getText().length() + ", newCursorPosition=" + ((V)i0).getNewCursorPosition() + ')';
        }
        if(i0 instanceof U) {
            return i0.toString();
        }
        if(i0 instanceof g) {
            return i0.toString();
        }
        if(i0 instanceof h) {
            return i0.toString();
        }
        if(i0 instanceof W) {
            return i0.toString();
        }
        if(i0 instanceof o) {
            return i0.toString();
        }
        if(i0 instanceof a) {
            return i0.toString();
        }
        if(i0 instanceof D) {
            return i0.toString();
        }
        if(i0 instanceof f) {
            return i0.toString();
        }
        String s = G.getOrCreateKotlinClass(i0.getClass()).getSimpleName();
        if(s == null) {
            s = "{anonymous EditCommand}";
        }
        return "Unknown EditCommand: " + s;
    }

    public final Y apply(List list0) {
        Exception exception1;
        int v1;
        i i0;
        h0 h00 = null;
        try {
            i0 = null;
            int v = list0.size();
            v1 = 0;
        }
        catch(Exception exception0) {
            exception1 = exception0;
            goto label_16;
        }
        while(v1 < v) {
            try {
                i i1 = (i)list0.get(v1);
                i0 = i1;
                i1.applyTo(this.b);
                ++v1;
                i0 = i1;
                continue;
            }
            catch(Exception exception1) {
            }
        label_16:
            StringBuilder stringBuilder0 = new StringBuilder();
            stringBuilder0.append("Error while applying EditCommand batch to buffer (length=" + this.b.getLength$ui_text_release() + ", composition=" + this.b.getComposition-MzsxiRA$ui_text_release() + ", selection=" + h0.toString-impl(this.b.getSelection-d9O1mEE$ui_text_release()) + "):");
            A.checkNotNullExpressionValue(stringBuilder0, "append(value)");
            stringBuilder0.append('\n');
            A.checkNotNullExpressionValue(stringBuilder0, "append(\'\\n\')");
            s0.joinTo$default(list0, stringBuilder0, "\n", null, null, 0, null, new EditProcessor.generateBatchErrorMessage.1.1(i0, this), 60, null);
            String s = stringBuilder0.toString();
            A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
            throw new RuntimeException(s, exception1);
        }
        androidx.compose.ui.text.i i2 = this.b.toAnnotatedString$ui_text_release();
        long v2 = this.b.getSelection-d9O1mEE$ui_text_release();
        h0 h01 = h0.box-impl(v2);
        h01.unbox-impl();
        if(!h0.getReversed-impl(this.a.getSelection-d9O1mEE())) {
            h00 = h01;
        }
        Y y0 = new Y(i2, (h00 == null ? i0.TextRange(h0.getMax-impl(v2), h0.getMin-impl(v2)) : h00.unbox-impl()), this.b.getComposition-MzsxiRA$ui_text_release(), null);
        this.a = y0;
        return y0;
    }

    public final m getMBuffer$ui_text_release() {
        return this.b;
    }

    public final Y getMBufferState$ui_text_release() {
        return this.a;
    }

    public final void reset(Y y0, androidx.compose.ui.text.input.h0 h00) {
        boolean z = A.areEqual(y0.getComposition-MzsxiRA(), this.b.getComposition-MzsxiRA$ui_text_release());
        boolean z1 = true;
        boolean z2 = false;
        if(A.areEqual(this.a.getAnnotatedString(), y0.getAnnotatedString())) {
            if(!h0.equals-impl0(this.a.getSelection-d9O1mEE(), y0.getSelection-d9O1mEE())) {
                this.b.setSelection$ui_text_release(h0.getMin-impl(y0.getSelection-d9O1mEE()), h0.getMax-impl(y0.getSelection-d9O1mEE()));
                z2 = true;
            }
            z1 = false;
        }
        else {
            this.b = new m(y0.getAnnotatedString(), y0.getSelection-d9O1mEE(), null);
        }
        if(y0.getComposition-MzsxiRA() == null) {
            this.b.commitComposition$ui_text_release();
        }
        else if(!h0.getCollapsed-impl(y0.getComposition-MzsxiRA().unbox-impl())) {
            this.b.setComposition$ui_text_release(h0.getMin-impl(y0.getComposition-MzsxiRA().unbox-impl()), h0.getMax-impl(y0.getComposition-MzsxiRA().unbox-impl()));
        }
        if(z1 || !z2 && !z) {
            this.b.commitComposition$ui_text_release();
            y0 = Y.copy-3r_uNRQ$default(y0, null, 0L, null, 3, null);
        }
        Y y1 = this.a;
        this.a = y0;
        if(h00 != null) {
            h00.updateState(y1, y0);
        }
    }

    public final Y toTextFieldValue() {
        return this.a;
    }
}


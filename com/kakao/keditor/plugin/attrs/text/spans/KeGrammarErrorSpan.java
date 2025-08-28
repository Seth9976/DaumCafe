package com.kakao.keditor.plugin.attrs.text.spans;

import U7.l;
import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.kakao.keditor.R.color;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import u0.h;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000F\u0018\u00002\u00020\u00012\u00020\u0002B-\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0005\u0012\u0012\u0010\n\u001A\u000E\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u000B\u0010\fJ\u0017\u0010\u000F\u001A\u00020\t2\u0006\u0010\u000E\u001A\u00020\rH\u0016¢\u0006\u0004\b\u000F\u0010\u0010J\u0017\u0010\u0012\u001A\u00020\t2\u0006\u0010\u0011\u001A\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001A\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001A\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001A\u0004\b\u0006\u0010\u0018R#\u0010\n\u001A\u000E\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010\u0019\u001A\u0004\b\u001A\u0010\u001B¨\u0006\u001C"}, d2 = {"Lcom/kakao/keditor/plugin/attrs/text/spans/KeGrammarErrorSpan;", "Landroid/text/style/ClickableSpan;", "Lcom/kakao/keditor/plugin/attrs/text/spans/KeSpan;", "Landroid/content/Context;", "context", "", "isFocused", "Lkotlin/Function1;", "Landroid/view/View;", "Lkotlin/L;", "onCLickAction", "<init>", "(Landroid/content/Context;ZLU7/l;)V", "Landroid/text/TextPaint;", "textPaint", "updateDrawState", "(Landroid/text/TextPaint;)V", "widget", "onClick", "(Landroid/view/View;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Z", "()Z", "LU7/l;", "getOnCLickAction", "()LU7/l;", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class KeGrammarErrorSpan extends ClickableSpan implements KeSpan {
    private final Context context;
    private final boolean isFocused;
    private final l onCLickAction;

    public KeGrammarErrorSpan(Context context0, boolean z, l l0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(l0, "onCLickAction");
        super();
        this.context = context0;
        this.isFocused = z;
        this.onCLickAction = l0;
    }

    public KeGrammarErrorSpan(Context context0, boolean z, l l0, int v, s s0) {
        if((v & 2) != 0) {
            z = false;
        }
        this(context0, z, l0);
    }

    public final Context getContext() {
        return this.context;
    }

    public final l getOnCLickAction() {
        return this.onCLickAction;
    }

    public final boolean isFocused() {
        return this.isFocused;
    }

    @Override  // android.text.style.ClickableSpan
    public void onClick(View view0) {
        A.checkNotNullParameter(view0, "widget");
        this.onCLickAction.invoke(view0);
    }

    @Override  // android.text.style.ClickableSpan
    public void updateDrawState(TextPaint textPaint0) {
        int v1;
        int v;
        A.checkNotNullParameter(textPaint0, "textPaint");
        if(this.isFocused) {
            try {
                v = -1;
                v = h.getColor(this.context, color.ke_color_text_invert);
            }
            catch(Exception unused_ex) {
            }
            textPaint0.setColor(v);
        }
        try {
            v1 = 0xFF888888;
            v1 = h.getColor(this.context, (this.isFocused ? color.ke_grammar_span_color_focused : color.ke_grammar_span_color_not_focused));
        }
        catch(Exception unused_ex) {
        }
        textPaint0.bgColor = v1;
    }
}


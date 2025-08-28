package com.kakao.keditor.plugin.pluginspec.grammarcheck;

import U7.a;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.kakao.keditor.plugin.databinding.KeViewGrammarEditBottomAreaBinding;
import com.kakao.keditor.plugin.itemspec.grammarcheck.SingleGrammarCheck;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001A\u00020\f2\u0006\u0010\u000B\u001A\u00020\n¢\u0006\u0004\b\r\u0010\u000EJ\u001B\u0010\u0011\u001A\u00020\f2\f\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\f0\u000F¢\u0006\u0004\b\u0011\u0010\u0012J\u001B\u0010\u0014\u001A\u00020\f2\f\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\f0\u000F¢\u0006\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0016\u001A\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001E\u0010\u0010\u001A\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018R\u001E\u0010\u0013\u001A\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018R\u0011\u0010\u001C\u001A\u00020\u00198F¢\u0006\u0006\u001A\u0004\b\u001A\u0010\u001B¨\u0006\u001D"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/grammarcheck/GrammarEditBottomView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/kakao/keditor/plugin/itemspec/grammarcheck/SingleGrammarCheck;", "error", "Lkotlin/L;", "setGrammarError", "(Lcom/kakao/keditor/plugin/itemspec/grammarcheck/SingleGrammarCheck;)V", "Lkotlin/Function0;", "onEditClick", "setOnEditClickListener", "(LU7/a;)V", "onPassClick", "setOnPassClickListener", "Lcom/kakao/keditor/plugin/databinding/KeViewGrammarEditBottomAreaBinding;", "binding", "Lcom/kakao/keditor/plugin/databinding/KeViewGrammarEditBottomAreaBinding;", "LU7/a;", "", "getEditTextString", "()Ljava/lang/String;", "editTextString", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class GrammarEditBottomView extends FrameLayout {
    private final KeViewGrammarEditBottomAreaBinding binding;
    private a onEditClick;
    private a onPassClick;

    public GrammarEditBottomView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public GrammarEditBottomView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public GrammarEditBottomView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        KeViewGrammarEditBottomAreaBinding keViewGrammarEditBottomAreaBinding0 = KeViewGrammarEditBottomAreaBinding.inflate(LayoutInflater.from(context0), this, true);
        A.checkNotNullExpressionValue(keViewGrammarEditBottomAreaBinding0, "inflate(...)");
        this.binding = keViewGrammarEditBottomAreaBinding0;
        b b0 = new b(this, 0);
        keViewGrammarEditBottomAreaBinding0.keGrammarBtnPass.setOnClickListener(b0);
        b b1 = new b(this, 1);
        keViewGrammarEditBottomAreaBinding0.keGrammarBtnEdit.setOnClickListener(b1);
    }

    public GrammarEditBottomView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    private static final void _init_$lambda$0(GrammarEditBottomView grammarEditBottomView0, View view0) {
        A.checkNotNullParameter(grammarEditBottomView0, "this$0");
        a a0 = grammarEditBottomView0.onPassClick;
        if(a0 != null) {
            a0.invoke();
        }
    }

    private static final void _init_$lambda$1(GrammarEditBottomView grammarEditBottomView0, View view0) {
        A.checkNotNullParameter(grammarEditBottomView0, "this$0");
        a a0 = grammarEditBottomView0.onEditClick;
        if(a0 != null) {
            a0.invoke();
        }
    }

    public final String getEditTextString() {
        return this.binding.keGrammarEditText.getText().toString();
    }

    public final void setGrammarError(SingleGrammarCheck singleGrammarCheck0) {
        A.checkNotNullParameter(singleGrammarCheck0, "error");
        this.binding.setCurrentGrammarError(singleGrammarCheck0);
    }

    public final void setOnEditClickListener(a a0) {
        A.checkNotNullParameter(a0, "onEditClick");
        this.onEditClick = a0;
    }

    public final void setOnPassClickListener(a a0) {
        A.checkNotNullParameter(a0, "onPassClick");
        this.onPassClick = a0;
    }
}


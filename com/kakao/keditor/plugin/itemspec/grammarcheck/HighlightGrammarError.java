package com.kakao.keditor.plugin.itemspec.grammarcheck;

import U7.l;
import android.content.Context;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000B\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0012\u0010\u000B\u001A\u000E\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000E\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000E\u0010\u000FJ\u0010\u0010\u0010\u001A\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001A\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u001C\u0010\u0014\u001A\u000E\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JD\u0010\u0016\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00062\u0014\b\u0002\u0010\u000B\u001A\u000E\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001A\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001AJ\u0010\u0010\u001C\u001A\u00020\u001BHÖ\u0001¢\u0006\u0004\b\u001C\u0010\u001DJ\u001A\u0010 \u001A\u00020\u00042\b\u0010\u001F\u001A\u0004\u0018\u00010\u001EHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001A\u0004\b#\u0010\u000FR\u0017\u0010\u0005\u001A\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010$\u001A\u0004\b\u0005\u0010\u0011R\u0017\u0010\u0007\u001A\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001A\u0004\b&\u0010\u0013R#\u0010\u000B\u001A\u000E\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0006¢\u0006\f\n\u0004\b\u000B\u0010\'\u001A\u0004\b(\u0010\u0015¨\u0006)"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/grammarcheck/HighlightGrammarError;", "Lcom/kakao/keditor/plugin/itemspec/grammarcheck/GrammarViewRequest;", "Lcom/kakao/keditor/plugin/itemspec/grammarcheck/KeditorGrammarError;", "grammarError", "", "isFocused", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "Landroid/view/View;", "Lkotlin/L;", "onClickAction", "<init>", "(Lcom/kakao/keditor/plugin/itemspec/grammarcheck/KeditorGrammarError;ZLandroid/content/Context;LU7/l;)V", "component1", "()Lcom/kakao/keditor/plugin/itemspec/grammarcheck/KeditorGrammarError;", "component2", "()Z", "component3", "()Landroid/content/Context;", "component4", "()LU7/l;", "copy", "(Lcom/kakao/keditor/plugin/itemspec/grammarcheck/KeditorGrammarError;ZLandroid/content/Context;LU7/l;)Lcom/kakao/keditor/plugin/itemspec/grammarcheck/HighlightGrammarError;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/kakao/keditor/plugin/itemspec/grammarcheck/KeditorGrammarError;", "getGrammarError", "Z", "Landroid/content/Context;", "getContext", "LU7/l;", "getOnClickAction", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class HighlightGrammarError extends GrammarViewRequest {
    private final Context context;
    private final KeditorGrammarError grammarError;
    private final boolean isFocused;
    private final l onClickAction;

    public HighlightGrammarError(KeditorGrammarError keditorGrammarError0, boolean z, Context context0, l l0) {
        A.checkNotNullParameter(keditorGrammarError0, "grammarError");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(l0, "onClickAction");
        super(keditorGrammarError0.getItem());
        this.grammarError = keditorGrammarError0;
        this.isFocused = z;
        this.context = context0;
        this.onClickAction = l0;
    }

    public HighlightGrammarError(KeditorGrammarError keditorGrammarError0, boolean z, Context context0, l l0, int v, s s0) {
        if((v & 2) != 0) {
            z = false;
        }
        this(keditorGrammarError0, z, context0, l0);
    }

    public final KeditorGrammarError component1() {
        return this.grammarError;
    }

    public final boolean component2() {
        return this.isFocused;
    }

    public final Context component3() {
        return this.context;
    }

    public final l component4() {
        return this.onClickAction;
    }

    public final HighlightGrammarError copy(KeditorGrammarError keditorGrammarError0, boolean z, Context context0, l l0) {
        A.checkNotNullParameter(keditorGrammarError0, "grammarError");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(l0, "onClickAction");
        return new HighlightGrammarError(keditorGrammarError0, z, context0, l0);
    }

    public static HighlightGrammarError copy$default(HighlightGrammarError highlightGrammarError0, KeditorGrammarError keditorGrammarError0, boolean z, Context context0, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            keditorGrammarError0 = highlightGrammarError0.grammarError;
        }
        if((v & 2) != 0) {
            z = highlightGrammarError0.isFocused;
        }
        if((v & 4) != 0) {
            context0 = highlightGrammarError0.context;
        }
        if((v & 8) != 0) {
            l0 = highlightGrammarError0.onClickAction;
        }
        return highlightGrammarError0.copy(keditorGrammarError0, z, context0, l0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HighlightGrammarError)) {
            return false;
        }
        if(!A.areEqual(this.grammarError, ((HighlightGrammarError)object0).grammarError)) {
            return false;
        }
        if(this.isFocused != ((HighlightGrammarError)object0).isFocused) {
            return false;
        }
        return A.areEqual(this.context, ((HighlightGrammarError)object0).context) ? A.areEqual(this.onClickAction, ((HighlightGrammarError)object0).onClickAction) : false;
    }

    public final Context getContext() {
        return this.context;
    }

    public final KeditorGrammarError getGrammarError() {
        return this.grammarError;
    }

    public final l getOnClickAction() {
        return this.onClickAction;
    }

    @Override
    public int hashCode() {
        return this.onClickAction.hashCode() + (this.context.hashCode() + j0.f(this.grammarError.hashCode() * 0x1F, 0x1F, this.isFocused)) * 0x1F;
    }

    public final boolean isFocused() {
        return this.isFocused;
    }

    @Override
    public String toString() {
        return "HighlightGrammarError(grammarError=" + this.grammarError + ", isFocused=" + this.isFocused + ", context=" + this.context + ", onClickAction=" + this.onClickAction + ")";
    }
}


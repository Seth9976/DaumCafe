package com.kakao.keditor.plugin.itemspec.paragraph;

import U7.l;
import android.content.Context;
import android.text.Spannable;
import android.view.View;
import com.kakao.keditor.plugin.attrs.text.spans.KeGrammarErrorSpan;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\b\u0010\tJI\u0010\u0016\u001A\u00020\u00122\u0006\u0010\u000B\u001A\u00020\n2\u0006\u0010\r\u001A\u00020\f2\u0006\u0010\u000E\u001A\u00020\f2\u0006\u0010\u000F\u001A\u00020\u00022\u0012\u0010\u0013\u001A\u000E\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\u0006\u0010\u0015\u001A\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0018\u001A\u00020\u00122\u0006\u0010\u000B\u001A\u00020\n2\u0006\u0010\r\u001A\u00020\f2\u0006\u0010\u000E\u001A\u00020\f¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001A\u00020\u00028\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b\u0003\u0010\u001A\u001A\u0004\b\u001B\u0010\u001C\"\u0004\b\u001D\u0010\u0005¨\u0006\u001E"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/paragraph/GrammarCheckTextItem;", "Lcom/kakao/keditor/plugin/itemspec/paragraph/TextItem;", "", "hasPendingFocus", "<init>", "(Z)V", "", "", "parseGrammarCheckTexts", "()Ljava/util/List;", "Landroid/text/Spannable;", "spannable", "", "start", "length", "isFocused", "Lkotlin/Function1;", "Landroid/view/View;", "Lkotlin/L;", "onClickAction", "Landroid/content/Context;", "context", "setKeGrammarSpan", "(Landroid/text/Spannable;IIZLU7/l;Landroid/content/Context;)V", "clearKeGrammarSpansIn", "(Landroid/text/Spannable;II)V", "Z", "getHasPendingFocus", "()Z", "setHasPendingFocus", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public abstract class GrammarCheckTextItem extends TextItem {
    private boolean hasPendingFocus;

    public GrammarCheckTextItem(boolean z) {
        super(false, 1, null);
        this.hasPendingFocus = z;
    }

    public final void clearKeGrammarSpansIn(Spannable spannable0, int v, int v1) {
        A.checkNotNullParameter(spannable0, "spannable");
        Object[] arr_object = spannable0.getSpans(v, v1 + v, KeGrammarErrorSpan.class);
        A.checkNotNullExpressionValue(arr_object, "getSpans(...)");
        for(int v2 = 0; v2 < arr_object.length; ++v2) {
            spannable0.removeSpan(((KeGrammarErrorSpan)arr_object[v2]));
        }
    }

    @Override  // com.kakao.keditor.plugin.itemspec.paragraph.TextItem
    public boolean getHasPendingFocus() {
        return this.hasPendingFocus;
    }

    public abstract List parseGrammarCheckTexts();

    @Override  // com.kakao.keditor.plugin.itemspec.paragraph.TextItem
    public void setHasPendingFocus(boolean z) {
        this.hasPendingFocus = z;
    }

    public final void setKeGrammarSpan(Spannable spannable0, int v, int v1, boolean z, l l0, Context context0) {
        A.checkNotNullParameter(spannable0, "spannable");
        A.checkNotNullParameter(l0, "onClickAction");
        A.checkNotNullParameter(context0, "context");
        this.clearKeGrammarSpansIn(spannable0, v, v1);
        spannable0.setSpan(new KeGrammarErrorSpan(context0, z, new l() {
            final l $onClickAction;

            {
                this.$onClickAction = l0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "view");
                this.$onClickAction.invoke(view0);
            }
        }), v, v1 + v, 33);
    }
}


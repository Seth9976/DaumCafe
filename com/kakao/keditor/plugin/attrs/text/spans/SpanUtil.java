package com.kakao.keditor.plugin.attrs.text.spans;

import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.text.style.StyleSpan;
import android.text.style.URLSpan;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001F\u0010\b\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00060\u000E2\u0006\u0010\u000B\u001A\u00020\n2\u0006\u0010\r\u001A\u00020\f¢\u0006\u0004\b\u000F\u0010\u0010J1\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00060\u000E2\u0006\u0010\u000B\u001A\u00020\n2\u0006\u0010\r\u001A\u00020\f2\f\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00060\u0011¢\u0006\u0004\b\u000F\u0010\u0013J\u0015\u0010\u0015\u001A\u00020\u00062\u0006\u0010\u0014\u001A\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\'\u0010\u001B\u001A\u00020\u00172\u0006\u0010\u0018\u001A\u00020\u00172\u0006\u0010\u0019\u001A\u00020\u00042\b\b\u0002\u0010\u001A\u001A\u00020\u0004¢\u0006\u0004\b\u001B\u0010\u001CJ\u0015\u0010\u001E\u001A\u00020\u001D2\u0006\u0010\u000B\u001A\u00020\n¢\u0006\u0004\b\u001E\u0010\u001FJ\u0015\u0010 \u001A\u00020\u001D2\u0006\u0010\u000B\u001A\u00020\n¢\u0006\u0004\b \u0010\u001FJ\u0015\u0010\"\u001A\u00020!2\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\"\u0010#J\u001D\u0010&\u001A\u00020!2\u0006\u0010$\u001A\u00020\u00062\u0006\u0010%\u001A\u00020\u0006¢\u0006\u0004\b&\u0010\'J\u001D\u0010)\u001A\u00020\u00042\u0006\u0010(\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/kakao/keditor/plugin/attrs/text/spans/SpanUtil;", "", "<init>", "()V", "", "start", "Landroid/text/style/CharacterStyle;", "style", "getFlag", "(ILandroid/text/style/CharacterStyle;)I", "Landroid/text/Spannable;", "spannable", "Lcom/kakao/keditor/plugin/attrs/text/spans/Selection;", "selection", "", "getSpans", "(Landroid/text/Spannable;Lcom/kakao/keditor/plugin/attrs/text/spans/Selection;)Ljava/util/List;", "Ljava/lang/Class;", "clazz", "(Landroid/text/Spannable;Lcom/kakao/keditor/plugin/attrs/text/spans/Selection;Ljava/lang/Class;)Ljava/util/List;", "org", "newSpan", "(Landroid/text/style/CharacterStyle;)Landroid/text/style/CharacterStyle;", "Landroid/text/SpannableStringBuilder;", "stringBuilder", "cursorPosition", "clearOffset", "clearSpan", "(Landroid/text/SpannableStringBuilder;II)Landroid/text/SpannableStringBuilder;", "Lkotlin/L;", "updateFirstCharacterFlags", "(Landroid/text/Spannable;)V", "updateRangeFlag", "", "isKEStyle", "(Landroid/text/style/CharacterStyle;)Z", "it", "requestSpan", "isSameSpan", "(Landroid/text/style/CharacterStyle;Landroid/text/style/CharacterStyle;)Z", "span", "getInEx", "(Landroid/text/style/CharacterStyle;I)I", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class SpanUtil {
    public static final SpanUtil INSTANCE;

    static {
        SpanUtil.INSTANCE = new SpanUtil();
    }

    private SpanUtil() {
        super();
    }

    public final SpannableStringBuilder clearSpan(SpannableStringBuilder spannableStringBuilder0, int v, int v1) {
        A.checkNotNullParameter(spannableStringBuilder0, "stringBuilder");
        for(Object object0: this.getSpans(spannableStringBuilder0, new Selection(v, v))) {
            CharacterStyle characterStyle0 = SpanUtil.INSTANCE.newSpan(((CharacterStyle)object0));
            int v2 = spannableStringBuilder0.getSpanStart(((CharacterStyle)object0));
            int v3 = spannableStringBuilder0.getSpanEnd(((CharacterStyle)object0));
            spannableStringBuilder0.removeSpan(((CharacterStyle)object0));
            spannableStringBuilder0.setSpan(characterStyle0, v2, v3 - v1, SpanUtil.INSTANCE.getFlag(v2, ((CharacterStyle)object0)));
        }
        return spannableStringBuilder0;
    }

    public static SpannableStringBuilder clearSpan$default(SpanUtil spanUtil0, SpannableStringBuilder spannableStringBuilder0, int v, int v1, int v2, Object object0) {
        if((v2 & 4) != 0) {
            v1 = 0;
        }
        return spanUtil0.clearSpan(spannableStringBuilder0, v, v1);
    }

    private final int getFlag(int v, CharacterStyle characterStyle0) {
        if(!(characterStyle0 instanceof KeURLSpan) && !(characterStyle0 instanceof KeImageSpan)) {
            return v == 0 ? 18 : 34;
        }
        return 33;
    }

    public final int getInEx(CharacterStyle characterStyle0, int v) {
        A.checkNotNullParameter(characterStyle0, "span");
        if(!(characterStyle0 instanceof URLSpan) && !(characterStyle0 instanceof KeImageSpan)) {
            return v == 0 ? 18 : 34;
        }
        return 33;
    }

    public final List getSpans(Spannable spannable0, Selection selection0) {
        A.checkNotNullParameter(spannable0, "spannable");
        A.checkNotNullParameter(selection0, "selection");
        List list0 = new ArrayList();
        KeSpan[] arr_keSpan = (KeSpan[])spannable0.getSpans(selection0.getStart(), selection0.getEnd(), KeSpan.class);
        A.checkNotNull(arr_keSpan);
        List list1 = b0.toMutableList(arr_keSpan);
        A.checkNotNull(list1, "null cannot be cast to non-null type kotlin.collections.Collection<android.text.style.CharacterStyle>");
        list0.addAll(list1);
        return list0;
    }

    public final List getSpans(Spannable spannable0, Selection selection0, Class class0) {
        A.checkNotNullParameter(spannable0, "spannable");
        A.checkNotNullParameter(selection0, "selection");
        A.checkNotNullParameter(class0, "clazz");
        Object[] arr_object = spannable0.getSpans(selection0.getStart(), selection0.getEnd(), class0);
        A.checkNotNullExpressionValue(arr_object, "getSpans(...)");
        return b0.toMutableList(arr_object);
    }

    public final boolean isKEStyle(CharacterStyle characterStyle0) {
        A.checkNotNullParameter(characterStyle0, "style");
        return characterStyle0 instanceof KeSpan;
    }

    public final boolean isSameSpan(CharacterStyle characterStyle0, CharacterStyle characterStyle1) {
        A.checkNotNullParameter(characterStyle0, "it");
        A.checkNotNullParameter(characterStyle1, "requestSpan");
        return A.areEqual(characterStyle0.getClass(), characterStyle1.getClass()) && (!(characterStyle0 instanceof StyleSpan) || !(characterStyle1 instanceof StyleSpan) || ((StyleSpan)characterStyle0).getStyle() == ((StyleSpan)characterStyle1).getStyle());
    }

    public final CharacterStyle newSpan(CharacterStyle characterStyle0) {
        A.checkNotNullParameter(characterStyle0, "org");
        if(characterStyle0 instanceof KeUnderlineSpan) {
            return new KeUnderlineSpan();
        }
        if(characterStyle0 instanceof KeBoldSpan) {
            return new KeBoldSpan();
        }
        if(characterStyle0 instanceof KeItalicSpan) {
            return new KeItalicSpan();
        }
        if(characterStyle0 instanceof KeBackgroundColorSpan) {
            return new KeBackgroundColorSpan(((KeBackgroundColorSpan)characterStyle0).getContext(), ((KeBackgroundColorSpan)characterStyle0).getBackgroundColor());
        }
        if(characterStyle0 instanceof KeForegroundColorSpan) {
            return new KeForegroundColorSpan(((KeForegroundColorSpan)characterStyle0).getContext(), ((KeForegroundColorSpan)characterStyle0).getForegroundColor());
        }
        if(characterStyle0 instanceof KeStrikethroughSpan) {
            return new KeStrikethroughSpan();
        }
        if(characterStyle0 instanceof KeURLSpan) {
            return new KeURLSpan(((KeURLSpan)characterStyle0).getUrl(), ((KeURLSpan)characterStyle0).isLinkNewWindow(), ((KeURLSpan)characterStyle0).getLinkTitle());
        }
        if(characterStyle0 instanceof KeTypefaceSpan) {
            return new KeTypefaceSpan(((KeTypefaceSpan)characterStyle0).getFamily(), ((KeTypefaceSpan)characterStyle0).getType());
        }
        if(characterStyle0 instanceof KeFontSizeSpan) {
            return new KeFontSizeSpan(((KeFontSizeSpan)characterStyle0).getSize());
        }
        if(characterStyle0 instanceof KeImageSpan) {
            Drawable drawable0 = ((KeImageSpan)characterStyle0).getDrawable();
            A.checkNotNullExpressionValue(drawable0, "getDrawable(...)");
            return new KeImageSpan(drawable0, ((KeImageSpan)characterStyle0).getImageAttr());
        }
        return characterStyle0 instanceof KeGrammarErrorSpan ? new KeGrammarErrorSpan(((KeGrammarErrorSpan)characterStyle0).getContext(), ((KeGrammarErrorSpan)characterStyle0).isFocused(), ((KeGrammarErrorSpan)characterStyle0).getOnCLickAction()) : new StyleSpan(0);
    }

    public final void updateFirstCharacterFlags(Spannable spannable0) {
        A.checkNotNullParameter(spannable0, "spannable");
        for(Object object0: this.getSpans(spannable0, new Selection(0, 1))) {
            int v = spannable0.getSpanStart(((CharacterStyle)object0));
            int v1 = spannable0.getSpanEnd(((CharacterStyle)object0));
            spannable0.removeSpan(((CharacterStyle)object0));
            spannable0.setSpan(((CharacterStyle)object0), v, v1, SpanUtil.INSTANCE.getFlag(v, ((CharacterStyle)object0)));
        }
    }

    public final void updateRangeFlag(Spannable spannable0) {
        A.checkNotNullParameter(spannable0, "spannable");
        if(spannable0.length() == 0) {
            return;
        }
        for(Object object0: this.getSpans(spannable0, new Selection(0, spannable0.length()))) {
            int v = spannable0.getSpanStart(((CharacterStyle)object0));
            int v1 = spannable0.getSpanEnd(((CharacterStyle)object0));
            spannable0.removeSpan(((CharacterStyle)object0));
            spannable0.setSpan(((CharacterStyle)object0), v, v1, SpanUtil.INSTANCE.getFlag(v, ((CharacterStyle)object0)));
        }
    }
}


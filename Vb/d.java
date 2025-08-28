package vb;

import android.content.Context;
import android.graphics.Color;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import android.text.style.StyleSpan;
import android.widget.EditText;
import com.kakao.keditor.plugin.attrs.text.ColorType;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.text.T;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.activity.write.article.span.CafeSubjectBoldStyleSpan;
import net.daum.android.cafe.activity.write.article.span.CafeSubjectTextColorSpan;
import net.daum.android.cafe.model.Article;

public final class d {
    public static final int $stable;
    public static final d INSTANCE;

    static {
        d.INSTANCE = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
        ArrayList arrayList0 = new ArrayList();
        arrayList0.add(CafeSubjectBoldStyleSpan.class);
        arrayList0.add(CafeSubjectTextColorSpan.class);
        d.$stable = 8;
    }

    public static int a(Context context0, boolean z) {
        if(context0 == null) {
            return 0xFF000000;
        }
        return z ? context0.getColor(Q0.type_1) : context0.getColor(Q0.type_2);
    }

    public final Spanned getSpannedArticleTitle(Context context0, Article article0) {
        A.checkNotNullParameter(article0, "item");
        return d.getSpannedTitle$default(this, context0, article0.getHeadContent(), article0.getPlainTextOfName(), article0.getNameBold(), article0.getNameColor(), false, 0x20, null);
    }

    public final Spanned getSpannedNoticeArticleTitle(Context context0, String s, boolean z, String s1) {
        A.checkNotNullParameter(s, "plainText");
        A.checkNotNullParameter(s1, "color");
        return this.getSpannedTitle(context0, "", s, z, s1, false);
    }

    public final SpannableStringBuilder getSpannedTitle(Context context0, String s, String s1, boolean z, String s2, boolean z1) {
        int v;
        A.checkNotNullParameter(s, "head");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "color");
        SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder();
        if(s.length() > 0) {
            spannableStringBuilder0.append("[ " + s + " ] ");
            v = spannableStringBuilder0.length();
        }
        else {
            v = 0;
        }
        spannableStringBuilder0.append(s1);
        if(!T.isBlank(s2)) {
            spannableStringBuilder0.setSpan(new CafeSubjectTextColorSpan(this.parseArticleTitleColor(context0, s2, z1)), v, spannableStringBuilder0.length(), 33);
        }
        if(z) {
            spannableStringBuilder0.setSpan(new CafeSubjectBoldStyleSpan(), v, spannableStringBuilder0.length(), 33);
        }
        return spannableStringBuilder0;
    }

    public static SpannableStringBuilder getSpannedTitle$default(d d0, Context context0, String s, String s1, boolean z, String s2, boolean z1, int v, Object object0) {
        if((v & 0x20) != 0) {
            z1 = true;
        }
        return d0.getSpannedTitle(context0, s, s1, z, s2, z1);
    }

    public final int parseArticleTitleColor(Context context0, String s, boolean z) {
        A.checkNotNullParameter(s, "colorCode");
        if(A.areEqual(s, "#000000")) {
            return d.a(context0, z);
        }
        try {
            ColorType colorType0 = ColorType.Companion.getTypeByString(s);
            if(colorType0 != null) {
                return context0 == null ? 0xFF000000 : context0.getColor((colorType0 == ColorType.CLEAR ? Q0.type_1 : colorType0.getColorRes()));
            }
            if(A.areEqual(s, "#000000")) {
                return d.a(context0, z);
            }
            try {
                return Color.parseColor(s);
            }
            catch(IllegalArgumentException unused_ex) {
                return d.a(context0, z);
            }
        }
        catch(IllegalArgumentException unused_ex) {
            return d.a(context0, z);
        }
    }

    public final void removeStyleSpan(EditText editText0, CharacterStyle characterStyle0) {
        A.checkNotNullParameter(editText0, "edit");
        A.checkNotNullParameter(characterStyle0, "requestSpan");
        Editable editable0 = editText0.getText();
        int v = editable0.length();
        A.checkNotNull(editable0);
        Object[] arr_object = editable0.getSpans(0, v, characterStyle0.getClass());
        A.checkNotNullExpressionValue(arr_object, "getSpans(...)");
        List list0 = b0.toMutableList(arr_object);
        if(!list0.isEmpty()) {
            for(Object object0: list0) {
                CharacterStyle characterStyle1 = (CharacterStyle)object0;
                d.INSTANCE.getClass();
                if(A.areEqual(characterStyle1.getClass(), characterStyle0.getClass()) && (!(characterStyle1 instanceof StyleSpan) || !(characterStyle0 instanceof StyleSpan) || ((StyleSpan)characterStyle1).getStyle() == ((StyleSpan)characterStyle0).getStyle())) {
                    editable0.removeSpan(characterStyle1);
                }
            }
        }
    }

    public final void setStyleSpan(EditText editText0, CharacterStyle characterStyle0) {
        A.checkNotNullParameter(editText0, "edit");
        A.checkNotNullParameter(characterStyle0, "requestSpan");
        Editable editable0 = editText0.getText();
        int v = editable0.length();
        this.removeStyleSpan(editText0, characterStyle0);
        A.checkNotNull(editable0);
        if(!(characterStyle0 instanceof CafeSubjectTextColorSpan) || ((CafeSubjectTextColorSpan)characterStyle0).getForegroundColor() != 0) {
            editable0.setSpan(characterStyle0, 0, v, 18);
        }
    }
}


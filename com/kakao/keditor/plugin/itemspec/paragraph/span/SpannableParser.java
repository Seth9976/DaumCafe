package com.kakao.keditor.plugin.itemspec.paragraph.span;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.text.style.StyleSpan;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.R.color;
import com.kakao.keditor.cdm.CDM.Item;
import com.kakao.keditor.cdm.ImageAttribute;
import com.kakao.keditor.cdm.TextAttribute;
import com.kakao.keditor.plugin.attrs.text.CharacterSize;
import com.kakao.keditor.plugin.attrs.text.FontStyle;
import com.kakao.keditor.plugin.attrs.text.spans.KeBackgroundColorSpan;
import com.kakao.keditor.plugin.attrs.text.spans.KeBoldSpan;
import com.kakao.keditor.plugin.attrs.text.spans.KeFontSizeSpan;
import com.kakao.keditor.plugin.attrs.text.spans.KeForegroundColorSpan;
import com.kakao.keditor.plugin.attrs.text.spans.KeImageSpan;
import com.kakao.keditor.plugin.attrs.text.spans.KeItalicSpan;
import com.kakao.keditor.plugin.attrs.text.spans.KeStrikethroughSpan;
import com.kakao.keditor.plugin.attrs.text.spans.KeTypefaceSpan;
import com.kakao.keditor.plugin.attrs.text.spans.KeURLSpan;
import com.kakao.keditor.plugin.attrs.text.spans.KeUnderlineSpan;
import com.kakao.keditor.plugin.attrs.text.spans.Selection;
import com.kakao.keditor.plugin.attrs.text.spans.SpanUtil;
import com.kakao.keditor.standard.KeditorStandardKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;
import u0.h;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00C6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00A2\u0006\u0004\b\u0002\u0010\u0003J\'\u0010\u000B\u001A\u00020\n2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\bH\u0002\u00A2\u0006\u0004\b\u000B\u0010\fJ\u0017\u0010\u000E\u001A\u00020\b2\u0006\u0010\r\u001A\u00020\bH\u0002\u00A2\u0006\u0004\b\u000E\u0010\u000FJ%\u0010\u0014\u001A\u00020\u00132\u0014\u0010\u0012\u001A\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010H\u0002\u00A2\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0017\u001A\u00020\u00162\u0014\u0010\u0012\u001A\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010H\u0002\u00A2\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001B\u001A\u0004\u0018\u00010\u001A2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0012\u001A\u00020\u00132\u0006\u0010\u0019\u001A\u00020\u0011H\u0002\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u0017\u0010\u001E\u001A\u00020\u001D2\u0006\u0010\u0019\u001A\u00020\u0011H\u0002\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u0017\u0010!\u001A\u00020\u001A2\u0006\u0010 \u001A\u00020\u0011H\u0002\u00A2\u0006\u0004\b!\u0010\"J\u001F\u0010$\u001A\u00020\u001A2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010#\u001A\u00020\u0011H\u0002\u00A2\u0006\u0004\b$\u0010%J\u001F\u0010\'\u001A\u00020\u001A2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010&\u001A\u00020\u0011H\u0002\u00A2\u0006\u0004\b\'\u0010%J+\u0010+\u001A\u00020\u001A2\u0006\u0010(\u001A\u00020\u00112\b\u0010)\u001A\u0004\u0018\u00010\u001D2\b\u0010*\u001A\u0004\u0018\u00010\u0011H\u0002\u00A2\u0006\u0004\b+\u0010,J\u0017\u0010.\u001A\u00020\u001A2\u0006\u0010-\u001A\u00020\nH\u0002\u00A2\u0006\u0004\b.\u0010/J\u0019\u00101\u001A\u0004\u0018\u00010\u001A2\u0006\u00100\u001A\u00020\u0011H\u0002\u00A2\u0006\u0004\b1\u0010\"J\u000F\u00103\u001A\u000202H\u0002\u00A2\u0006\u0004\b3\u00104J+\u00109\u001A\u000208*\u00020\b2\u0006\u00105\u001A\u00020\u001A2\u0006\u00106\u001A\u00020\n2\u0006\u00107\u001A\u00020\nH\u0002\u00A2\u0006\u0004\b9\u0010:J\u001D\u0010;\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b;\u0010<\u00A8\u0006="}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/paragraph/span/SpannableParser;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/kakao/keditor/cdm/CDM$Item;", "item", "Landroid/text/SpannableStringBuilder;", "spannableStringBuilder", "", "parseChildItem", "(Landroid/content/Context;Lcom/kakao/keditor/cdm/CDM$Item;Landroid/text/SpannableStringBuilder;)I", "originalSsb", "revertSpans", "(Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;", "", "", "attribute", "Lcom/kakao/keditor/cdm/TextAttribute;", "getTextAttribute", "(Ljava/util/Map;)Lcom/kakao/keditor/cdm/TextAttribute;", "Lcom/kakao/keditor/cdm/ImageAttribute;", "getImageAttribute", "(Ljava/util/Map;)Lcom/kakao/keditor/cdm/ImageAttribute;", "type", "Landroid/text/style/CharacterStyle;", "getCharacterStyle", "(Landroid/content/Context;Lcom/kakao/keditor/cdm/TextAttribute;Ljava/lang/String;)Landroid/text/style/CharacterStyle;", "", "isNotParagraph", "(Ljava/lang/String;)Z", "textStyle", "textStyleSpan", "(Ljava/lang/String;)Landroid/text/style/CharacterStyle;", "textColor", "textColorSpan", "(Landroid/content/Context;Ljava/lang/String;)Landroid/text/style/CharacterStyle;", "backgroundColor", "backgroundColorSpan", "url", "isLinkNewWindow", "linkTitle", "urlSpan", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Landroid/text/style/CharacterStyle;", "size", "textSizeSpan", "(I)Landroid/text/style/CharacterStyle;", "fontFamily", "typefaceSpan", "Landroid/graphics/drawable/ColorDrawable;", "getLoadFailureDrawable", "()Landroid/graphics/drawable/ColorDrawable;", "requestSpan", "startIndex", "endIndex", "Lkotlin/L;", "setStyleSpan", "(Landroid/text/SpannableStringBuilder;Landroid/text/style/CharacterStyle;II)V", "parseTextModel", "(Landroid/content/Context;Lcom/kakao/keditor/cdm/CDM$Item;)Landroid/text/SpannableStringBuilder;", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class SpannableParser {
    public static final SpannableParser INSTANCE;

    static {
        SpannableParser.INSTANCE = new SpannableParser();
    }

    private SpannableParser() {
        super();
    }

    private final CharacterStyle backgroundColorSpan(Context context0, String s) {
        return new KeBackgroundColorSpan(context0, KeditorStandardKt.toColorInt$default(s, null, 1, null));
    }

    private final CharacterStyle getCharacterStyle(Context context0, TextAttribute textAttribute0, String s) {
        if(textAttribute0.getTextStyle() != null) {
            return this.textStyleSpan(textAttribute0.getTextStyle());
        }
        if(textAttribute0.getTextColor() != null) {
            return this.textColorSpan(context0, textAttribute0.getTextColor());
        }
        if(textAttribute0.getBackgroundColor() != null) {
            return this.backgroundColorSpan(context0, textAttribute0.getBackgroundColor());
        }
        if(textAttribute0.getLink() != null) {
            return this.urlSpan(textAttribute0.getLink(), textAttribute0.isLinkNewWindow(), textAttribute0.getLinkTitle());
        }
        if(this.isNotParagraph(s) && textAttribute0.getSize() != null) {
            return this.textSizeSpan(CharacterSize.Companion.getByName(textAttribute0.getSize()).sp());
        }
        return textAttribute0.getFontFamily() == null ? null : this.typefaceSpan(textAttribute0.getFontFamily());
    }

    private final ImageAttribute getImageAttribute(Map map0) {
        Boolean boolean0;
        int v1;
        Integer integer1;
        Integer integer0;
        String s = null;
        String s1 = (map0 == null ? null : map0.get("src")) == null ? null : String.valueOf(map0.get("src"));
        if((map0 == null ? null : map0.get("width")) == null) {
            integer0 = null;
        }
        else {
            Object object0 = map0.get("width");
            Double double0 = object0 instanceof Double ? ((Double)object0) : null;
            integer0 = double0 == null ? null : ((int)(((double)double0)));
        }
        if((map0 == null ? null : map0.get("height")) == null) {
            integer1 = null;
        }
        else {
            Object object1 = map0.get("height");
            Double double1 = object1 instanceof Double ? ((Double)object1) : null;
            integer1 = double1 == null ? null : ((int)(((double)double1)));
        }
        int v = 0;
        if((map0 == null ? null : map0.get("originWidth")) == null) {
            v1 = 0;
        }
        else {
            Object object2 = map0.get("originWidth");
            Double double2 = object2 instanceof Double ? ((Double)object2) : null;
            v1 = double2 == null ? 0 : ((int)(((double)double2)));
        }
        if((map0 == null ? null : map0.get("originHeight")) != null) {
            Object object3 = map0.get("originHeight");
            Double double3 = object3 instanceof Double ? ((Double)object3) : null;
            if(double3 != null) {
                v = (int)(((double)double3));
            }
        }
        String s2 = (map0 == null ? null : map0.get("style")) == null ? null : String.valueOf(map0.get("style"));
        String s3 = (map0 == null ? null : map0.get("mobileStyle")) == null ? null : String.valueOf(map0.get("mobileStyle"));
        String s4 = (map0 == null ? null : map0.get("link")) == null ? null : String.valueOf(map0.get("link"));
        if((map0 == null ? null : map0.get("isLinkNewWindow")) == null) {
            boolean0 = null;
        }
        else {
            Object object4 = map0.get("isLinkNewWindow");
            boolean0 = object4 instanceof Boolean ? ((Boolean)object4) : null;
        }
        String s5 = (map0 == null ? null : map0.get("title")) == null ? null : String.valueOf(map0.get("title"));
        String s6 = (map0 == null ? null : map0.get("alt")) == null ? null : String.valueOf(map0.get("alt"));
        String s7 = (map0 == null ? null : map0.get("caption")) == null ? null : String.valueOf(map0.get("caption"));
        if((map0 == null ? null : map0.get("mimeType")) != null) {
            s = String.valueOf(map0.get("mimeType"));
        }
        return new ImageAttribute(s1, integer0, integer1, v1, v, s2, s3, s4, boolean0, s5, s6, s7, s);
    }

    private final ColorDrawable getLoadFailureDrawable() {
        return new ColorDrawable(h.getColor(Keditor.INSTANCE.getContext(), color.ke_gray_box_bg));
    }

    private final TextAttribute getTextAttribute(Map map0) {
        String s = null;
        String s1 = (map0 == null ? null : map0.get("text")) == null ? null : String.valueOf(map0.get("text"));
        String s2 = (map0 == null ? null : map0.get("size")) == null ? null : String.valueOf(map0.get("size"));
        String s3 = (map0 == null ? null : map0.get("textColor")) == null ? null : String.valueOf(map0.get("textColor"));
        String s4 = (map0 == null ? null : map0.get("textStyle")) == null ? null : String.valueOf(map0.get("textStyle"));
        String s5 = (map0 == null ? null : map0.get("backgroundColor")) == null ? null : String.valueOf(map0.get("backgroundColor"));
        String s6 = (map0 == null ? null : map0.get("link")) == null ? null : String.valueOf(map0.get("link"));
        Boolean boolean0 = (map0 == null ? null : map0.get("isLinkNewWindow")) == null ? null : Boolean.valueOf(A.areEqual(String.valueOf(map0.get("isLinkNewWindow")), "true"));
        String s7 = (map0 == null ? null : map0.get("title")) == null ? null : String.valueOf(map0.get("title"));
        if((map0 == null ? null : map0.get("fontFamily")) != null) {
            s = String.valueOf(map0.get("fontFamily"));
        }
        return new TextAttribute(s1, s2, s3, s4, s5, s6, boolean0, s7, s);
    }

    // 去混淆评级： 低(20)
    private final boolean isNotParagraph(String s) {
        return !A.areEqual(s, "paragraph") && !A.areEqual(s, "heading");
    }

    private final int parseChildItem(Context context0, Item cDM$Item0, SpannableStringBuilder spannableStringBuilder0) {
        int v1;
        if(A.areEqual(cDM$Item0.getType(), "break")) {
            spannableStringBuilder0.insert(0, "\n");
            return 1;
        }
        if(A.areEqual(cDM$Item0.getType(), "image")) {
            ImageAttribute imageAttribute0 = this.getImageAttribute(cDM$Item0.getAttribute());
            if(imageAttribute0.getSrc() != null) {
                String s = "<img attribute:" + imageAttribute0 + "/>";
                spannableStringBuilder0.insert(0, s);
                int v = s.length();
                spannableStringBuilder0.setSpan(new KeImageSpan(this.getLoadFailureDrawable(), imageAttribute0), 0, v, 33);
                return v;
            }
            return 0;
        }
        TextAttribute textAttribute0 = this.getTextAttribute(cDM$Item0.getAttribute());
        CharacterStyle characterStyle0 = this.getCharacterStyle(context0, textAttribute0, cDM$Item0.getType());
        if(textAttribute0.getText() == null) {
            v1 = 0;
        }
        else {
            spannableStringBuilder0.insert(0, textAttribute0.getText());
            v1 = textAttribute0.getText().length();
        }
        List list0 = cDM$Item0.getChildren();
        if(list0 != null) {
            for(Object object0: s0.reversed(list0)) {
                v1 += SpannableParser.INSTANCE.parseChildItem(context0, ((Item)object0), spannableStringBuilder0);
            }
        }
        if(characterStyle0 != null && v1 != 0) {
            if(characterStyle0 instanceof KeURLSpan) {
                spannableStringBuilder0.setSpan(characterStyle0, 0, v1, 33);
                return v1;
            }
            spannableStringBuilder0.setSpan(characterStyle0, 0, v1, 34);
        }
        return v1;
    }

    public final SpannableStringBuilder parseTextModel(Context context0, Item cDM$Item0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(cDM$Item0, "item");
        SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder();
        this.parseChildItem(context0, cDM$Item0, spannableStringBuilder0);
        SpanUtil.INSTANCE.updateFirstCharacterFlags(spannableStringBuilder0);
        return this.revertSpans(spannableStringBuilder0);
    }

    private final SpannableStringBuilder revertSpans(SpannableStringBuilder spannableStringBuilder0) {
        SpannableStringBuilder spannableStringBuilder1 = new SpannableStringBuilder(spannableStringBuilder0.toString());
        CharacterStyle[] arr_characterStyle = (CharacterStyle[])spannableStringBuilder0.getSpans(0, spannableStringBuilder0.length(), CharacterStyle.class);
        if(arr_characterStyle != null && arr_characterStyle.length != 0) {
            List list0 = b0.reversed(arr_characterStyle);
            int v1 = list0.size();
            for(int v = 0; v < v1; ++v) {
                CharacterStyle characterStyle0 = (CharacterStyle)list0.get(v);
                int v2 = spannableStringBuilder0.getSpanStart(characterStyle0);
                int v3 = spannableStringBuilder0.getSpanEnd(characterStyle0);
                A.checkNotNull(characterStyle0);
                this.setStyleSpan(spannableStringBuilder1, characterStyle0, v2, v3);
            }
        }
        return spannableStringBuilder1;
    }

    private final void setStyleSpan(SpannableStringBuilder spannableStringBuilder0, CharacterStyle characterStyle0, int v, int v1) {
        if(v >= 0 && v1 >= 0 && v <= spannableStringBuilder0.length() && v1 <= spannableStringBuilder0.length()) {
            Selection selection0 = new Selection(v, v1);
            Class class0 = characterStyle0.getClass();
            List list0 = SpanUtil.INSTANCE.getSpans(spannableStringBuilder0, selection0, class0);
            if(characterStyle0 instanceof StyleSpan) {
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: list0) {
                    A.checkNotNull(((CharacterStyle)object0), "null cannot be cast to non-null type android.text.style.StyleSpan");
                    if(((StyleSpan)(((CharacterStyle)object0))).getStyle() == ((StyleSpan)characterStyle0).getStyle()) {
                        arrayList0.add(object0);
                    }
                }
                list0 = M.asMutableList(arrayList0);
            }
            if(!list0.isEmpty()) {
                ArrayList arrayList1 = new ArrayList();
                for(Object object1: list0) {
                    if(SpanUtil.INSTANCE.isSameSpan(((CharacterStyle)object1), characterStyle0)) {
                        arrayList1.add(object1);
                    }
                }
                for(Object object2: arrayList1) {
                    CharacterStyle characterStyle1 = (CharacterStyle)object2;
                    int v2 = spannableStringBuilder0.getSpanStart(characterStyle1);
                    int v3 = spannableStringBuilder0.getSpanEnd(characterStyle1);
                    spannableStringBuilder0.removeSpan(characterStyle1);
                    if(v2 != v3) {
                        if(v2 < selection0.getStart()) {
                            spannableStringBuilder0.setSpan(SpanUtil.INSTANCE.newSpan(characterStyle1), v2, selection0.getStart(), SpanUtil.INSTANCE.getInEx(characterStyle1, v2));
                        }
                        if(v3 > selection0.getEnd()) {
                            spannableStringBuilder0.setSpan(SpanUtil.INSTANCE.newSpan(characterStyle1), selection0.getEnd(), v3, SpanUtil.INSTANCE.getInEx(characterStyle1, v2));
                        }
                    }
                }
            }
            spannableStringBuilder0.setSpan(characterStyle0, selection0.getStart(), selection0.getEnd(), SpanUtil.INSTANCE.getInEx(characterStyle0, selection0.getStart()));
        }
    }

    private final CharacterStyle textColorSpan(Context context0, String s) {
        return new KeForegroundColorSpan(context0, KeditorStandardKt.toColorInt$default(s, null, 1, null));
    }

    private final CharacterStyle textSizeSpan(int v) {
        return new KeFontSizeSpan(v);
    }

    private final CharacterStyle textStyleSpan(String s) {
        switch(s) {
            case "bold": {
                return new KeBoldSpan();
            }
            case "italic": {
                return new KeItalicSpan();
            }
            case "lineThrough": {
                return new KeStrikethroughSpan();
            }
            case "underline": {
                return new KeUnderlineSpan();
            }
            default: {
                return new StyleSpan(0);
            }
        }
    }

    private final CharacterStyle typefaceSpan(String s) {
        FontStyle fontStyle0 = FontStyle.Companion.getResIdByName(s);
        Typeface typeface0 = fontStyle0.getTypeface(Keditor.INSTANCE.getContext());
        return fontStyle0 != FontStyle.SYSTEM ? new KeTypefaceSpan(fontStyle0.getFamilyName(), typeface0) : null;
    }

    private final CharacterStyle urlSpan(String s, Boolean boolean0, String s1) {
        return new KeURLSpan(s, boolean0, s1);
    }
}


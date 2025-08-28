package com.kakao.keditor.plugin.attrs.text;

import android.content.Context;
import android.graphics.Typeface;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.R.drawable;
import com.kakao.keditor.R.font;
import com.kakao.keditor.R.string;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import w0.t;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u001D2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u001DB/\b\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\b\u001A\u00020\u0006\u0012\u0006\u0010\t\u001A\u00020\u0006¢\u0006\u0002\u0010\nJ\u0010\u0010\u0011\u001A\u00020\u00042\u0006\u0010\u0012\u001A\u00020\u0013H\u0016J\u0010\u0010\u0014\u001A\u00020\u00042\u0006\u0010\u0012\u001A\u00020\u0013H\u0016J\b\u0010\u0015\u001A\u00020\u0006H\u0016J\u000E\u0010\u0016\u001A\u00020\u00172\u0006\u0010\u0012\u001A\u00020\u0013R\u000E\u0010\u0005\u001A\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0007\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\t\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u000ER\u0011\u0010\b\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000Ej\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001Aj\u0002\b\u001Bj\u0002\b\u001C¨\u0006\u001E"}, d2 = {"Lcom/kakao/keditor/plugin/attrs/text/FontStyle;", "", "Lcom/kakao/keditor/plugin/attrs/text/SelectableItem;", "familyName", "", "descFamilyNameRes", "", "fontResId", "toolbarResId", "selectorResId", "(Ljava/lang/String;ILjava/lang/String;IIII)V", "getFamilyName", "()Ljava/lang/String;", "getFontResId", "()I", "getSelectorResId", "getToolbarResId", "getDescription", "context", "Landroid/content/Context;", "getHintText", "getImage", "getTypeface", "Landroid/graphics/Typeface;", "SYSTEM", "BON_GOTHIC_R", "BON_GOTHIC_L", "BARUN_GOTHIC", "BON_MYUNGJO", "Companion", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class FontStyle extends Enum implements SelectableItem {
    @Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004J\u000E\u0010\u0006\u001A\u00020\u00052\u0006\u0010\u0007\u001A\u00020\b¨\u0006\t"}, d2 = {"Lcom/kakao/keditor/plugin/attrs/text/FontStyle$Companion;", "", "()V", "getAllList", "", "Lcom/kakao/keditor/plugin/attrs/text/FontStyle;", "getResIdByName", "name", "", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final List getAllList() {
            return h0.mutableListOf(new FontStyle[]{FontStyle.SYSTEM, FontStyle.BON_GOTHIC_R, FontStyle.BON_GOTHIC_L, FontStyle.BARUN_GOTHIC, FontStyle.BON_MYUNGJO});
        }

        public final FontStyle getResIdByName(String s) {
            A.checkNotNullParameter(s, "name");
            FontStyle[] arr_fontStyle = FontStyle.values();
            for(int v = 0; v < arr_fontStyle.length; ++v) {
                FontStyle fontStyle0 = arr_fontStyle[v];
                if(A.areEqual(fontStyle0.getFamilyName(), s)) {
                    return fontStyle0;
                }
            }
            return FontStyle.SYSTEM;
        }
    }

    private static final a $ENTRIES;
    private static final FontStyle[] $VALUES;
    public static final enum FontStyle BARUN_GOTHIC;
    public static final enum FontStyle BON_GOTHIC_L;
    public static final enum FontStyle BON_GOTHIC_R;
    public static final enum FontStyle BON_MYUNGJO;
    public static final Companion Companion;
    public static final enum FontStyle SYSTEM;
    private final int descFamilyNameRes;
    private final String familyName;
    private final int fontResId;
    private final int selectorResId;
    private final int toolbarResId;

    private static final FontStyle[] $values() [...] // Inlined contents

    static {
        FontStyle.SYSTEM = new FontStyle("SYSTEM", 0, "default", string.cd_font_system, 0, drawable.ke_btn_toolbar_font_style_1, drawable.ke_ic_font_style_1);
        FontStyle.BON_GOTHIC_R = new FontStyle("BON_GOTHIC_R", 1, "notoSans", string.cd_font_bon_gothic_r, font.bon_gothic_r, drawable.ke_btn_toolbar_font_style_2, drawable.ke_ic_font_style_2);
        FontStyle.BON_GOTHIC_L = new FontStyle("BON_GOTHIC_L", 2, "notoSansLight", string.cd_font_bon_gothic_l, font.bon_gothic_l, drawable.ke_btn_toolbar_font_style_3, drawable.ke_ic_font_style_3);
        FontStyle.BARUN_GOTHIC = new FontStyle("BARUN_GOTHIC", 3, "nanumGothic", string.cd_font_nanum_gothic, font.nanum_gothic, drawable.ke_btn_toolbar_font_style_4, drawable.ke_ic_font_style_4);
        FontStyle.BON_MYUNGJO = new FontStyle("BON_MYUNGJO", 4, "notoSerif", string.cd_font_bon_myungjo, font.bon_myungjo, drawable.ke_btn_toolbar_font_style_5, drawable.ke_ic_font_style_5);
        FontStyle[] arr_fontStyle = {FontStyle.SYSTEM, FontStyle.BON_GOTHIC_R, FontStyle.BON_GOTHIC_L, FontStyle.BARUN_GOTHIC, FontStyle.BON_MYUNGJO};
        FontStyle.$VALUES = arr_fontStyle;
        A.checkNotNullParameter(arr_fontStyle, "entries");
        FontStyle.$ENTRIES = new EnumEntriesList(arr_fontStyle);
        FontStyle.Companion = new Companion(null);
    }

    private FontStyle(String s, int v, String s1, int v1, int v2, int v3, int v4) {
        super(s, v);
        this.familyName = s1;
        this.descFamilyNameRes = v1;
        this.fontResId = v2;
        this.toolbarResId = v3;
        this.selectorResId = v4;
    }

    @Override  // com.kakao.keditor.plugin.attrs.text.SelectableItem
    public String getDescription(Context context0) {
        A.checkNotNullParameter(context0, "context");
        String s = context0.getString(this.descFamilyNameRes);
        A.checkNotNullExpressionValue(s, "getString(...)");
        return s;
    }

    public static a getEntries() {
        return FontStyle.$ENTRIES;
    }

    public final String getFamilyName() {
        return this.familyName;
    }

    public final int getFontResId() {
        return this.fontResId;
    }

    @Override  // com.kakao.keditor.plugin.attrs.text.SelectableItem
    public String getHintText(Context context0) {
        A.checkNotNullParameter(context0, "context");
        String s = context0.getString(string.cd_text_style_select_font_hint);
        A.checkNotNullExpressionValue(s, "getString(...)");
        return s;
    }

    @Override  // com.kakao.keditor.plugin.attrs.text.SelectableItem
    public int getImage() {
        return this.selectorResId;
    }

    public final int getSelectorResId() {
        return this.selectorResId;
    }

    public final int getToolbarResId() {
        return this.toolbarResId;
    }

    public final Typeface getTypeface(Context context0) {
        Typeface typeface0;
        A.checkNotNullParameter(context0, "context");
        if(context0.isRestricted()) {
            typeface0 = Typeface.DEFAULT;
            A.checkNotNull(typeface0);
            return typeface0;
        }
        if(FontStyle.SYSTEM == this) {
            typeface0 = Keditor.INSTANCE.getCustomFont();
            A.checkNotNull(typeface0);
            return typeface0;
        }
        typeface0 = t.getFont(context0, this.fontResId);
        A.checkNotNull(typeface0);
        A.checkNotNull(typeface0);
        return typeface0;
    }

    public static FontStyle valueOf(String s) {
        return (FontStyle)Enum.valueOf(FontStyle.class, s);
    }

    public static FontStyle[] values() {
        return (FontStyle[])FontStyle.$VALUES.clone();
    }
}


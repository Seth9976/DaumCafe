package com.kakao.keditor.plugin.attrs.text;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import com.kakao.keditor.R.color;
import com.kakao.keditor.R.drawable;
import com.kakao.keditor.R.string;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;
import u0.h;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b%\b\u0086\u0081\u0002\u0018\u0000 A2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001AB/\b\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\b\u001A\u00020\u0006\u0012\u0006\u0010\t\u001A\u00020\u0006¢\u0006\u0002\u0010\nJ\b\u0010\u0012\u001A\u00020\u0013H\u0002J\u0010\u0010\u0014\u001A\u00020\u00152\u0006\u0010\u0016\u001A\u00020\u0017H\u0002J\u0010\u0010\u0018\u001A\u00020\u00042\u0006\u0010\u0016\u001A\u00020\u0017H\u0016J\u000E\u0010\u0019\u001A\u00020\u00152\u0006\u0010\u0016\u001A\u00020\u0017J\b\u0010\u001A\u001A\u00020\u0006H\u0016J\u0010\u0010\u001B\u001A\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001A\u00020\u0017J\b\u0010\u001C\u001A\u00020\u001DH\u0002R\u0011\u0010\b\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\fR\u0011\u0010\u0007\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\fR\u0011\u0010\t\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\fj\u0002\b\u001Ej\u0002\b\u001Fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b\'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@¨\u0006B"}, d2 = {"Lcom/kakao/keditor/plugin/attrs/text/ColorType;", "", "Lcom/kakao/keditor/plugin/attrs/text/SelectableItem;", "colorCode", "", "colorNameRes", "", "colorRes", "colorBorder", "selectImage", "(Ljava/lang/String;ILjava/lang/String;IIII)V", "getColorBorder", "()I", "getColorCode", "()Ljava/lang/String;", "getColorNameRes", "getColorRes", "getSelectImage", "getBorderWidth", "", "getClearDrawable", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "getDescription", "getDrawable", "getImage", "getSelectorDrawable", "isClearType", "", "CLEAR", "BLACK", "LIGHT_BLACK", "DARK_GRAY", "GRAY", "LIGHT_GRAY", "WHITE", "RED", "ORANGE", "YELLOW", "GREEN", "BLUE", "PURPLE", "SLATE_GRAY", "PASTEL_RED", "PASTEL_ORANGE", "PASTEL_YELLOW", "PASTEL_GREEN", "PASTEL_BLUE", "PASTEL_PURPLE", "PASTEL_SLATE_GRAY", "LIGHT_RED", "LIGHT_ORANGE", "LIGHT_YELLOW", "LIGHT_GREEN", "LIGHT_BLUE", "LIGHT_PURPLE", "LIGHT_SLATE_GRAY", "DARK_RED", "DARK_ORANGE", "DARK_YELLOW", "DARK_GREEN", "DARK_BLUE", "DARK_PURPLE", "DARK_SLATE_GRAY", "Companion", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ColorType extends Enum implements SelectableItem {
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001A\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001A\u00020\u0006J\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00040\bJ\u0018\u0010\t\u001A\u0004\u0018\u00010\u00042\u0006\u0010\n\u001A\u00020\u000B2\u0006\u0010\u0005\u001A\u00020\u0006J\u0010\u0010\f\u001A\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001A\u00020\r¨\u0006\u000E"}, d2 = {"Lcom/kakao/keditor/plugin/attrs/text/ColorType$Companion;", "", "()V", "byLightModeColor", "Lcom/kakao/keditor/plugin/attrs/text/ColorType;", "color", "", "getAllList", "", "getTypeByDisplayColor", "context", "Landroid/content/Context;", "getTypeByString", "", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final ColorType byLightModeColor(int v) {
            ColorType[] arr_colorType = ColorType.values();
            ArrayList arrayList0 = new ArrayList();
            for(int v1 = 0; v1 < arr_colorType.length; ++v1) {
                ColorType colorType0 = arr_colorType[v1];
                if(colorType0 != ColorType.CLEAR) {
                    arrayList0.add(colorType0);
                }
            }
            for(Object object0: arrayList0) {
                if(Color.parseColor(((ColorType)object0).getColorCode()) == v) {
                    return (ColorType)object0;
                }
                if(false) {
                    break;
                }
            }
            return null;
        }

        public final List getAllList() {
            return h0.mutableListOf(new ColorType[]{ColorType.CLEAR, ColorType.BLACK, ColorType.LIGHT_BLACK, ColorType.DARK_GRAY, ColorType.GRAY, ColorType.LIGHT_GRAY, ColorType.WHITE, ColorType.RED, ColorType.ORANGE, ColorType.YELLOW, ColorType.GREEN, ColorType.BLUE, ColorType.PURPLE, ColorType.SLATE_GRAY, ColorType.PASTEL_RED, ColorType.PASTEL_ORANGE, ColorType.PASTEL_YELLOW, ColorType.PASTEL_GREEN, ColorType.PASTEL_BLUE, ColorType.PASTEL_PURPLE, ColorType.PASTEL_SLATE_GRAY, ColorType.LIGHT_RED, ColorType.LIGHT_ORANGE, ColorType.LIGHT_YELLOW, ColorType.LIGHT_GREEN, ColorType.LIGHT_BLUE, ColorType.LIGHT_PURPLE, ColorType.LIGHT_SLATE_GRAY, ColorType.DARK_RED, ColorType.DARK_ORANGE, ColorType.DARK_YELLOW, ColorType.DARK_GREEN, ColorType.DARK_BLUE, ColorType.DARK_PURPLE, ColorType.DARK_SLATE_GRAY});
        }

        public final ColorType getTypeByDisplayColor(Context context0, int v) {
            A.checkNotNullParameter(context0, "context");
            ColorType[] arr_colorType = ColorType.values();
            for(int v1 = 0; v1 < arr_colorType.length; ++v1) {
                ColorType colorType0 = arr_colorType[v1];
                if(context0.getColor(colorType0.getColorRes()) == v) {
                    return colorType0;
                }
            }
            return null;
        }

        public final ColorType getTypeByString(String s) {
            A.checkNotNullParameter(s, "color");
            ColorType[] arr_colorType = ColorType.values();
            for(int v = 0; v < arr_colorType.length; ++v) {
                ColorType colorType0 = arr_colorType[v];
                if(N.equals(colorType0.getColorCode(), s, true)) {
                    return colorType0;
                }
            }
            return null;
        }
    }

    private static final a $ENTRIES;
    private static final ColorType[] $VALUES;
    public static final enum ColorType BLACK;
    public static final enum ColorType BLUE;
    public static final enum ColorType CLEAR;
    public static final Companion Companion;
    public static final enum ColorType DARK_BLUE;
    public static final enum ColorType DARK_GRAY;
    public static final enum ColorType DARK_GREEN;
    public static final enum ColorType DARK_ORANGE;
    public static final enum ColorType DARK_PURPLE;
    public static final enum ColorType DARK_RED;
    public static final enum ColorType DARK_SLATE_GRAY;
    public static final enum ColorType DARK_YELLOW;
    public static final enum ColorType GRAY;
    public static final enum ColorType GREEN;
    public static final enum ColorType LIGHT_BLACK;
    public static final enum ColorType LIGHT_BLUE;
    public static final enum ColorType LIGHT_GRAY;
    public static final enum ColorType LIGHT_GREEN;
    public static final enum ColorType LIGHT_ORANGE;
    public static final enum ColorType LIGHT_PURPLE;
    public static final enum ColorType LIGHT_RED;
    public static final enum ColorType LIGHT_SLATE_GRAY;
    public static final enum ColorType LIGHT_YELLOW;
    public static final enum ColorType ORANGE;
    public static final enum ColorType PASTEL_BLUE;
    public static final enum ColorType PASTEL_GREEN;
    public static final enum ColorType PASTEL_ORANGE;
    public static final enum ColorType PASTEL_PURPLE;
    public static final enum ColorType PASTEL_RED;
    public static final enum ColorType PASTEL_SLATE_GRAY;
    public static final enum ColorType PASTEL_YELLOW;
    public static final enum ColorType PURPLE;
    public static final enum ColorType RED;
    public static final enum ColorType SLATE_GRAY;
    public static final enum ColorType WHITE;
    public static final enum ColorType YELLOW;
    private final int colorBorder;
    private final String colorCode;
    private final int colorNameRes;
    private final int colorRes;
    private final int selectImage;

    private static final ColorType[] $values() [...] // Inlined contents

    static {
        ColorType.CLEAR = new ColorType("CLEAR", 0, "#00000000", string.cd_color_clear, color.ke_zeplin_transparent, color.ke_picker_color_11_border, drawable.ke_ic_selected_check_b_invertable);
        ColorType.BLACK = new ColorType("BLACK", 1, "#000000", string.cd_color_black, color.ke_zeplin_palette_12, color.ke_picker_color_12_border, drawable.ke_ic_selected_check_w_invertable);
        ColorType.LIGHT_BLACK = new ColorType("LIGHT_BLACK", 2, "#333333", string.cd_color_dark_gray, color.ke_zeplin_palette_13, color.ke_picker_default_border, drawable.ke_ic_selected_check_w_invertable);
        ColorType.DARK_GRAY = new ColorType("DARK_GRAY", 3, "#666666", string.cd_color_gray, color.ke_zeplin_palette_14, color.ke_picker_default_border, drawable.ke_ic_selected_check_w_invertable);
        ColorType.GRAY = new ColorType("GRAY", 4, "#9D9D9D", string.cd_color_light_gray, color.ke_zeplin_palette_15, color.ke_picker_default_border, drawable.ke_ic_selected_check_b_invertable);
        ColorType.LIGHT_GRAY = new ColorType("LIGHT_GRAY", 5, "#DDDDDD", string.cd_color_pastel_gray, color.ke_zeplin_palette_16, color.ke_picker_default_border, drawable.ke_ic_selected_check_b_invertable);
        ColorType.WHITE = new ColorType("WHITE", 6, "#FFFFFF", string.cd_color_white, color.ke_zeplin_palette_17, color.ke_picker_color_17_border, drawable.ke_ic_selected_check_b_invertable);
        ColorType.RED = new ColorType("RED", 7, "#EE2323", string.cd_color_red, color.ke_zeplin_palette_21, color.ke_picker_default_border, drawable.ke_ic_selected_check_w);
        ColorType.ORANGE = new ColorType("ORANGE", 8, "#F89009", string.cd_color_orange, color.ke_zeplin_palette_22, color.ke_picker_default_border, drawable.ke_ic_selected_check_w);
        ColorType.YELLOW = new ColorType("YELLOW", 9, "#F3C000", string.cd_color_yellow, color.ke_zeplin_palette_23, color.ke_picker_default_border, drawable.ke_ic_selected_check_w);
        ColorType.GREEN = new ColorType("GREEN", 10, "#0DB4A0", string.cd_color_green, color.ke_zeplin_palette_24, color.ke_picker_default_border, drawable.ke_ic_selected_check_w);
        ColorType.BLUE = new ColorType("BLUE", 11, "#006DD7", string.cd_color_blue, color.ke_zeplin_palette_25, color.ke_picker_default_border, drawable.ke_ic_selected_check_w);
        ColorType.PURPLE = new ColorType("PURPLE", 12, "#8A3DB6", string.cd_color_purple, color.ke_zeplin_palette_26, color.ke_picker_default_border, drawable.ke_ic_selected_check_w);
        ColorType.SLATE_GRAY = new ColorType("SLATE_GRAY", 13, "#7E98B1", string.cd_color_slate_gray, color.ke_zeplin_palette_27, color.ke_picker_default_border, drawable.ke_ic_selected_check_w);
        ColorType.PASTEL_RED = new ColorType("PASTEL_RED", 14, "#FFC1C8", string.cd_color_pastel_red, color.ke_zeplin_palette_31, color.ke_picker_default_border, drawable.ke_ic_selected_check_b);
        ColorType.PASTEL_ORANGE = new ColorType("PASTEL_ORANGE", 15, "#FFC9AF", string.cd_color_pastel_orange, color.ke_zeplin_palette_31, color.ke_picker_default_border, drawable.ke_ic_selected_check_b);
        ColorType.PASTEL_YELLOW = new ColorType("PASTEL_YELLOW", 16, "#F6E199", string.cd_color_pastel_yellow, color.ke_zeplin_palette_33, color.ke_picker_default_border, drawable.ke_ic_selected_check_b);
        ColorType.PASTEL_GREEN = new ColorType("PASTEL_GREEN", 17, "#9FEEC3", string.cd_color_pastel_green, color.ke_zeplin_palette_34, color.ke_picker_default_border, drawable.ke_ic_selected_check_b);
        ColorType.PASTEL_BLUE = new ColorType("PASTEL_BLUE", 18, "#99CEFA", string.cd_color_pastel_blue, color.ke_zeplin_palette_35, color.ke_picker_default_border, drawable.ke_ic_selected_check_b);
        ColorType.PASTEL_PURPLE = new ColorType("PASTEL_PURPLE", 19, "#C1BEF9", string.cd_color_pastel_purple, color.ke_zeplin_palette_36, color.ke_picker_default_border, drawable.ke_ic_selected_check_b);
        ColorType.PASTEL_SLATE_GRAY = new ColorType("PASTEL_SLATE_GRAY", 20, "#C0D1E7", string.cd_color_pastel_slate_gray, color.ke_zeplin_palette_37, color.ke_picker_default_border, drawable.ke_ic_selected_check_b);
        ColorType.LIGHT_RED = new ColorType("LIGHT_RED", 21, "#EF5369", string.cd_color_light_red, color.ke_zeplin_palette_41, color.ke_picker_default_border, drawable.ke_ic_selected_check_w);
        ColorType.LIGHT_ORANGE = new ColorType("LIGHT_ORANGE", 22, "#EF6F53", string.cd_color_light_orange, color.ke_zeplin_palette_42, color.ke_picker_default_border, drawable.ke_ic_selected_check_w);
        ColorType.LIGHT_YELLOW = new ColorType("LIGHT_YELLOW", 23, "#A6BC00", string.cd_color_light_yellow, color.ke_zeplin_palette_43, color.ke_picker_default_border, drawable.ke_ic_selected_check_w);
        ColorType.LIGHT_GREEN = new ColorType("LIGHT_GREEN", 24, "#409D00", string.cd_color_light_green, color.ke_zeplin_palette_44, color.ke_picker_default_border, drawable.ke_ic_selected_check_w);
        ColorType.LIGHT_BLUE = new ColorType("LIGHT_BLUE", 25, "#0593D3", string.cd_color_light_blue, color.ke_zeplin_palette_45, color.ke_picker_default_border, drawable.ke_ic_selected_check_w);
        ColorType.LIGHT_PURPLE = new ColorType("LIGHT_PURPLE", 26, "#6164C6", string.cd_color_light_purple, color.ke_zeplin_palette_46, color.ke_picker_default_border, drawable.ke_ic_selected_check_w);
        ColorType.LIGHT_SLATE_GRAY = new ColorType("LIGHT_SLATE_GRAY", 27, "#8CB3BE", string.cd_color_light_slate_gray, color.ke_zeplin_palette_47, color.ke_picker_default_border, drawable.ke_ic_selected_check_w);
        ColorType.DARK_RED = new ColorType("DARK_RED", 28, "#781B33", string.cd_color_dark_red, color.ke_zeplin_palette_51, color.ke_picker_default_border, drawable.ke_ic_selected_check_w);
        ColorType.DARK_ORANGE = new ColorType("DARK_ORANGE", 29, "#953B34", string.cd_color_dark_orange, color.ke_zeplin_palette_52, color.ke_picker_default_border, drawable.ke_ic_selected_check_w);
        ColorType.DARK_YELLOW = new ColorType("DARK_YELLOW", 30, "#5F6D2B", string.cd_color_dark_yellow, color.ke_zeplin_palette_53, color.ke_picker_default_border, drawable.ke_ic_selected_check_w);
        ColorType.DARK_GREEN = new ColorType("DARK_GREEN", 0x1F, "#1B711D", string.cd_color_dark_green, color.ke_zeplin_palette_54, color.ke_picker_default_border, drawable.ke_ic_selected_check_w);
        ColorType.DARK_BLUE = new ColorType("DARK_BLUE", 0x20, "#1A5490", string.cd_color_dark_blue, color.ke_zeplin_palette_55, color.ke_picker_default_border, drawable.ke_ic_selected_check_w);
        ColorType.DARK_PURPLE = new ColorType("DARK_PURPLE", 33, "#5733B1", string.cd_color_dark_purple, color.ke_zeplin_palette_56, color.ke_picker_default_border, drawable.ke_ic_selected_check_w);
        ColorType.DARK_SLATE_GRAY = new ColorType("DARK_SLATE_GRAY", 34, "#456771", string.cd_color_light_slate_gray, color.ke_zeplin_palette_57, color.ke_picker_default_border, drawable.ke_ic_selected_check_w);
        ColorType[] arr_colorType = {ColorType.CLEAR, ColorType.BLACK, ColorType.LIGHT_BLACK, ColorType.DARK_GRAY, ColorType.GRAY, ColorType.LIGHT_GRAY, ColorType.WHITE, ColorType.RED, ColorType.ORANGE, ColorType.YELLOW, ColorType.GREEN, ColorType.BLUE, ColorType.PURPLE, ColorType.SLATE_GRAY, ColorType.PASTEL_RED, ColorType.PASTEL_ORANGE, ColorType.PASTEL_YELLOW, ColorType.PASTEL_GREEN, ColorType.PASTEL_BLUE, ColorType.PASTEL_PURPLE, ColorType.PASTEL_SLATE_GRAY, ColorType.LIGHT_RED, ColorType.LIGHT_ORANGE, ColorType.LIGHT_YELLOW, ColorType.LIGHT_GREEN, ColorType.LIGHT_BLUE, ColorType.LIGHT_PURPLE, ColorType.LIGHT_SLATE_GRAY, ColorType.DARK_RED, ColorType.DARK_ORANGE, ColorType.DARK_YELLOW, ColorType.DARK_GREEN, ColorType.DARK_BLUE, ColorType.DARK_PURPLE, ColorType.DARK_SLATE_GRAY};
        ColorType.$VALUES = arr_colorType;
        A.checkNotNullParameter(arr_colorType, "entries");
        ColorType.$ENTRIES = new EnumEntriesList(arr_colorType);
        ColorType.Companion = new Companion(null);
    }

    private ColorType(String s, int v, String s1, int v1, int v2, int v3, int v4) {
        super(s, v);
        this.colorCode = s1;
        this.colorNameRes = v1;
        this.colorRes = v2;
        this.colorBorder = v3;
        this.selectImage = v4;
    }

    private final float getBorderWidth() {
        return this == ColorType.CLEAR || this == ColorType.WHITE || this == ColorType.BLACK ? 1.0f : 0.5f;
    }

    private final Drawable getClearDrawable(Context context0) {
        Drawable drawable0 = h.getDrawable(context0, drawable.ke_btn_color_clear);
        A.checkNotNull(drawable0);
        return drawable0;
    }

    public final int getColorBorder() {
        return this.colorBorder;
    }

    public final String getColorCode() {
        return this.colorCode;
    }

    public final int getColorNameRes() {
        return this.colorNameRes;
    }

    public final int getColorRes() {
        return this.colorRes;
    }

    @Override  // com.kakao.keditor.plugin.attrs.text.SelectableItem
    public String getDescription(Context context0) {
        A.checkNotNullParameter(context0, "context");
        String s = context0.getString(this.colorNameRes);
        A.checkNotNullExpressionValue(s, "getString(...)");
        return s;
    }

    public final Drawable getDrawable(Context context0) {
        A.checkNotNullParameter(context0, "context");
        if(this.isClearType()) {
            return this.getClearDrawable(context0);
        }
        Resources resources0 = context0.getResources();
        GradientDrawable gradientDrawable0 = new GradientDrawable();
        if(resources0 != null) {
            gradientDrawable0.setColor(resources0.getColor(this.colorRes));
            gradientDrawable0.setShape(1);
            gradientDrawable0.setStroke(((int)TypedValue.applyDimension(1, this.getBorderWidth(), resources0.getDisplayMetrics())), resources0.getColor(this.colorBorder));
        }
        return gradientDrawable0;
    }

    public static a getEntries() {
        return ColorType.$ENTRIES;
    }

    @Override  // com.kakao.keditor.plugin.attrs.text.SelectableItem
    public String getHintText(Context context0) {
        return DefaultImpls.getHintText(this, context0);
    }

    @Override  // com.kakao.keditor.plugin.attrs.text.SelectableItem
    public int getImage() {
        return this.ordinal();
    }

    public final int getSelectImage() {
        return this.selectImage;
    }

    public final Drawable getSelectorDrawable(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return h.getDrawable(context0, this.selectImage);
    }

    private final boolean isClearType() {
        return this == ColorType.CLEAR;
    }

    public static ColorType valueOf(String s) {
        return (ColorType)Enum.valueOf(ColorType.class, s);
    }

    public static ColorType[] values() {
        return (ColorType[])ColorType.$VALUES.clone();
    }
}


package com.kakao.kandinsky.filter.contract;

import Z7.g;
import Z7.h;
import com.kakao.kandinsky.filter.R.drawable;
import com.kakao.kandinsky.filter.R.string;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0010\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B-\b\u0002\u0012\b\b\u0001\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001A\u00020\u0002\u0012\u000E\b\u0002\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001A\u0004\b\u000B\u0010\fR\u0017\u0010\u0004\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\n\u001A\u0004\b\r\u0010\fR\u001D\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000E\u001A\u0004\b\u000F\u0010\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/kakao/kandinsky/filter/contract/EffectMenu;", "", "", "title", "icon", "LZ7/h;", "", "range", "<init>", "(Ljava/lang/String;IIILZ7/h;)V", "I", "getTitle", "()I", "getIcon", "LZ7/h;", "getRange", "()LZ7/h;", "Brightness", "Contrast", "Saturation", "Temperature", "Vignette", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class EffectMenu extends Enum {
    private static final a $ENTRIES;
    private static final EffectMenu[] $VALUES;
    public static final enum EffectMenu Brightness;
    public static final enum EffectMenu Contrast;
    public static final enum EffectMenu Saturation;
    public static final enum EffectMenu Temperature;
    public static final enum EffectMenu Vignette;
    private final int icon;
    private final h range;
    private final int title;

    private static final EffectMenu[] $values() [...] // Inlined contents

    static {
        h h0 = new g(-150.0f, 150.0f);
        EffectMenu.Brightness = new EffectMenu("Brightness", 0, string.brightness, drawable.icon_retouch_brightness, h0);
        EffectMenu.Contrast = new EffectMenu("Contrast", 1, string.contrast, drawable.icon_retouch_contrast, null, 4, null);
        EffectMenu.Saturation = new EffectMenu("Saturation", 2, string.saturation, drawable.icon_retouch_saturation, null, 4, null);
        EffectMenu.Temperature = new EffectMenu("Temperature", 3, string.temperature, drawable.icon_retouch_color_temperature, null, 4, null);
        EffectMenu.Vignette = new EffectMenu("Vignette", 4, string.vignette, drawable.icon_retouch_vignettes, null, 4, null);
        EffectMenu[] arr_effectMenu = {EffectMenu.Brightness, EffectMenu.Contrast, EffectMenu.Saturation, EffectMenu.Temperature, EffectMenu.Vignette};
        EffectMenu.$VALUES = arr_effectMenu;
        A.checkNotNullParameter(arr_effectMenu, "entries");
        EffectMenu.$ENTRIES = new EnumEntriesList(arr_effectMenu);
    }

    private EffectMenu(String s, int v, int v1, int v2, h h0) {
        super(s, v);
        this.title = v1;
        this.icon = v2;
        this.range = h0;
    }

    public EffectMenu(String s, int v, int v1, int v2, h h0, int v3, s s1) {
        if((v3 & 4) != 0) {
            h0 = Z7.A.rangeTo(-100.0f, 100.0f);
        }
        this(s, v, v1, v2, h0);
    }

    public static a getEntries() {
        return EffectMenu.$ENTRIES;
    }

    public final int getIcon() {
        return this.icon;
    }

    public final h getRange() {
        return this.range;
    }

    public final int getTitle() {
        return this.title;
    }

    public static EffectMenu valueOf(String s) {
        return (EffectMenu)Enum.valueOf(EffectMenu.class, s);
    }

    public static EffectMenu[] values() {
        return (EffectMenu[])EffectMenu.$VALUES.clone();
    }
}


package c4;

import android.text.Layout.Alignment;
import j4.a;

public final class g {
    public static final int FONT_SIZE_UNIT_EM = 2;
    public static final int FONT_SIZE_UNIT_PERCENT = 3;
    public static final int FONT_SIZE_UNIT_PIXEL = 1;
    public static final int STYLE_BOLD = 1;
    public static final int STYLE_BOLD_ITALIC = 3;
    public static final int STYLE_ITALIC = 2;
    public static final int STYLE_NORMAL = 0;
    public static final int UNSPECIFIED = -1;
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public float k;
    public String l;
    public Layout.Alignment m;

    public g() {
        super();
        this.f = -1;
        this.g = -1;
        this.h = -1;
        this.i = -1;
        this.j = -1;
    }

    public final void a(g g0, boolean z) {
        if(g0 != null) {
            if(!this.c && g0.c) {
                this.setFontColor(g0.b);
            }
            if(this.h == -1) {
                this.h = g0.h;
            }
            if(this.i == -1) {
                this.i = g0.i;
            }
            if(this.a == null) {
                this.a = g0.a;
            }
            if(this.f == -1) {
                this.f = g0.f;
            }
            if(this.g == -1) {
                this.g = g0.g;
            }
            if(this.m == null) {
                this.m = g0.m;
            }
            if(this.j == -1) {
                this.j = g0.j;
                this.k = g0.k;
            }
            if(z && !this.e && g0.e) {
                this.setBackgroundColor(g0.d);
            }
        }
    }

    public g chain(g g0) {
        this.a(g0, true);
        return this;
    }

    public int getBackgroundColor() {
        if(!this.e) {
            throw new IllegalStateException("Background color has not been defined.");
        }
        return this.d;
    }

    public int getFontColor() {
        if(!this.c) {
            throw new IllegalStateException("Font color has not been defined.");
        }
        return this.b;
    }

    public String getFontFamily() {
        return this.a;
    }

    public float getFontSize() {
        return this.k;
    }

    public int getFontSizeUnit() {
        return this.j;
    }

    public String getId() {
        return this.l;
    }

    public int getStyle() {
        int v = 0;
        int v1 = this.h;
        if(v1 == -1 && this.i == -1) {
            return -1;
        }
        if(this.i == 1) {
            v = 2;
        }
        return (v1 == 1 ? 1 : 0) | v;
    }

    public Layout.Alignment getTextAlign() {
        return this.m;
    }

    public boolean hasBackgroundColor() {
        return this.e;
    }

    public boolean hasFontColor() {
        return this.c;
    }

    public g inherit(g g0) {
        this.a(g0, false);
        return this;
    }

    public boolean isLinethrough() {
        return this.f == 1;
    }

    public boolean isUnderline() {
        return this.g == 1;
    }

    public g setBackgroundColor(int v) {
        this.d = v;
        this.e = true;
        return this;
    }

    public g setBold(boolean z) {
        a.checkState(true);
        this.h = z;
        return this;
    }

    public g setFontColor(int v) {
        a.checkState(true);
        this.b = v;
        this.c = true;
        return this;
    }

    public g setFontFamily(String s) {
        a.checkState(true);
        this.a = s;
        return this;
    }

    public g setFontSize(float f) {
        this.k = f;
        return this;
    }

    public g setFontSizeUnit(int v) {
        this.j = v;
        return this;
    }

    public g setId(String s) {
        this.l = s;
        return this;
    }

    public g setItalic(boolean z) {
        a.checkState(true);
        this.i = z;
        return this;
    }

    public g setLinethrough(boolean z) {
        a.checkState(true);
        this.f = z;
        return this;
    }

    public g setTextAlign(Layout.Alignment layout$Alignment0) {
        this.m = layout$Alignment0;
        return this;
    }

    public g setUnderline(boolean z) {
        a.checkState(true);
        this.g = z;
        return this;
    }
}


package e4;

import android.text.Layout.Alignment;
import android.text.TextUtils;
import j4.Y;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class d {
    public static final int FONT_SIZE_UNIT_EM = 2;
    public static final int FONT_SIZE_UNIT_PERCENT = 3;
    public static final int FONT_SIZE_UNIT_PIXEL = 1;
    public static final int STYLE_BOLD = 1;
    public static final int STYLE_BOLD_ITALIC = 3;
    public static final int STYLE_ITALIC = 2;
    public static final int STYLE_NORMAL = 0;
    public static final int UNSPECIFIED = -1;
    public String a;
    public String b;
    public List c;
    public String d;
    public String e;
    public int f;
    public boolean g;
    public int h;
    public boolean i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public float o;
    public Layout.Alignment p;

    public d() {
        super();
        this.reset();
    }

    public static int a(int v, int v1, String s, String s1) {
        if(!s.isEmpty() && v != -1) {
            return s.equals(s1) ? v + v1 : -1;
        }
        return v;
    }

    public void cascadeFrom(d d0) {
        if(d0.g) {
            this.setFontColor(d0.f);
        }
        int v = d0.l;
        if(v != -1) {
            this.l = v;
        }
        int v1 = d0.m;
        if(v1 != -1) {
            this.m = v1;
        }
        String s = d0.e;
        if(s != null) {
            this.e = s;
        }
        if(this.j == -1) {
            this.j = d0.j;
        }
        if(this.k == -1) {
            this.k = d0.k;
        }
        if(this.p == null) {
            this.p = d0.p;
        }
        if(this.n == -1) {
            this.n = d0.n;
            this.o = d0.o;
        }
        if(d0.i) {
            this.setBackgroundColor(d0.h);
        }
    }

    public int getBackgroundColor() {
        if(!this.i) {
            throw new IllegalStateException("Background color not defined.");
        }
        return this.h;
    }

    public int getFontColor() {
        if(!this.g) {
            throw new IllegalStateException("Font color not defined");
        }
        return this.f;
    }

    public String getFontFamily() {
        return this.e;
    }

    public float getFontSize() {
        return this.o;
    }

    public int getFontSizeUnit() {
        return this.n;
    }

    public int getSpecificityScore(String s, String s1, String[] arr_s, String s2) {
        if(this.a.isEmpty() && this.b.isEmpty() && this.c.isEmpty() && this.d.isEmpty()) {
            return TextUtils.isEmpty(s1);
        }
        int v = d.a(d.a(d.a(0, 0x40000000, this.a, s), 2, this.b, s1), 4, this.d, s2);
        return v == -1 || !Arrays.asList(arr_s).containsAll(this.c) ? 0 : this.c.size() * 4 + v;
    }

    public int getStyle() {
        int v = 0;
        int v1 = this.l;
        if(v1 == -1 && this.m == -1) {
            return -1;
        }
        if(this.m == 1) {
            v = 2;
        }
        return (v1 == 1 ? 1 : 0) | v;
    }

    public Layout.Alignment getTextAlign() {
        return this.p;
    }

    public boolean hasBackgroundColor() {
        return this.i;
    }

    public boolean hasFontColor() {
        return this.g;
    }

    public boolean isLinethrough() {
        return this.j == 1;
    }

    public boolean isUnderline() {
        return this.k == 1;
    }

    public void reset() {
        this.a = "";
        this.b = "";
        this.c = Collections.emptyList();
        this.d = "";
        this.e = null;
        this.g = false;
        this.i = false;
        this.j = -1;
        this.k = -1;
        this.l = -1;
        this.m = -1;
        this.n = -1;
        this.p = null;
    }

    public d setBackgroundColor(int v) {
        this.h = v;
        this.i = true;
        return this;
    }

    public d setBold(boolean z) {
        this.l = z;
        return this;
    }

    public d setFontColor(int v) {
        this.f = v;
        this.g = true;
        return this;
    }

    public d setFontFamily(String s) {
        this.e = Y.toLowerInvariant(s);
        return this;
    }

    public d setFontSize(float f) {
        this.o = f;
        return this;
    }

    public d setFontSizeUnit(short v) {
        this.n = v;
        return this;
    }

    public d setItalic(boolean z) {
        this.m = z;
        return this;
    }

    public d setLinethrough(boolean z) {
        this.j = z;
        return this;
    }

    public void setTargetClasses(String[] arr_s) {
        this.c = Arrays.asList(arr_s);
    }

    public void setTargetId(String s) {
        this.a = s;
    }

    public void setTargetTagName(String s) {
        this.b = s;
    }

    public void setTargetVoice(String s) {
        this.d = s;
    }

    public d setTextAlign(Layout.Alignment layout$Alignment0) {
        this.p = layout$Alignment0;
        return this;
    }

    public d setUnderline(boolean z) {
        this.k = z;
        return this;
    }
}


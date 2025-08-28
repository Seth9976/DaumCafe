package e4;

import android.text.Layout.Alignment;
import j4.a;
import net.daum.android.cafe.widget.errorlayout.d;

public final class e {
    public static final int TEXT_ALIGNMENT_CENTER = 2;
    public static final int TEXT_ALIGNMENT_END = 3;
    public static final int TEXT_ALIGNMENT_LEFT = 4;
    public static final int TEXT_ALIGNMENT_RIGHT = 5;
    public static final int TEXT_ALIGNMENT_START = 1;
    public long a;
    public long b;
    public CharSequence c;
    public int d;
    public float e;
    public int f;
    public int g;
    public float h;
    public int i;
    public float j;

    public e() {
        super();
        this.reset();
    }

    public f build() {
        int v3;
        float f = this.e;
        int v = this.f;
        int v1 = Float.compare(f, -3.402823E+38f);
        float f1 = 0.0f;
        if(v1 != 0 && v == 0 && (f < 0.0f || f > 1.0f)) {
            f = 1.0f;
        }
        else if(v1 == 0) {
            f = v == 0 ? 1.0f : -3.402823E+38f;
        }
        this.e = f;
        if(Float.compare(this.h, -3.402823E+38f) == 0) {
            int v2 = this.d;
            if(v2 != 4) {
                f1 = v2 == 5 ? 1.0f : 0.5f;
            }
            this.h = f1;
        }
        if(this.i == 0x80000000) {
            switch(this.d) {
                case 1: 
                case 4: {
                    v3 = 0;
                    break;
                }
                case 3: 
                case 5: {
                    v3 = 2;
                    break;
                }
                default: {
                    v3 = 1;
                }
            }
            this.i = v3;
        }
        float f2 = this.j;
        int v4 = this.i;
        float f3 = this.h;
        switch(v4) {
            case 0: {
                f3 = 1.0f - f3;
                break;
            }
            case 1: {
                f3 = Float.compare(f3, 0.5f) > 0 ? (1.0f - f3) * 2.0f : f3 * 2.0f;
                break;
            }
            case 2: {
                break;
            }
            default: {
                throw new IllegalStateException(String.valueOf(v4));
            }
        }
        this.j = Math.min(f2, f3);
        long v5 = this.a;
        long v6 = this.b;
        Object object0 = a.checkNotNull(this.c);
        int v7 = this.d;
        switch(v7) {
            case 2: {
                return new f(v5, v6, ((CharSequence)object0), Layout.Alignment.ALIGN_CENTER, this.e, this.f, this.g, this.h, this.i, this.j);
            }
            case 1: 
            case 4: {
                return new f(v5, v6, ((CharSequence)object0), Layout.Alignment.ALIGN_NORMAL, this.e, this.f, this.g, this.h, this.i, this.j);
            }
            case 3: 
            case 5: {
                return new f(v5, v6, ((CharSequence)object0), Layout.Alignment.ALIGN_OPPOSITE, this.e, this.f, this.g, this.h, this.i, this.j);
            }
            default: {
                d.g(v7, "Unknown textAlignment: ", "WebvttCueBuilder");
                return new f(v5, v6, ((CharSequence)object0), null, this.e, this.f, this.g, this.h, this.i, this.j);
            }
        }
    }

    public void reset() {
        this.a = 0L;
        this.b = 0L;
        this.c = null;
        this.d = 2;
        this.e = -3.402823E+38f;
        this.f = 1;
        this.g = 0;
        this.h = -3.402823E+38f;
        this.i = 0x80000000;
        this.j = 1.0f;
    }

    public e setEndTime(long v) {
        this.b = v;
        return this;
    }

    public e setLine(float f) {
        this.e = f;
        return this;
    }

    public e setLineAnchor(int v) {
        this.g = v;
        return this;
    }

    public e setLineType(int v) {
        this.f = v;
        return this;
    }

    public e setPosition(float f) {
        this.h = f;
        return this;
    }

    public e setPositionAnchor(int v) {
        this.i = v;
        return this;
    }

    public e setStartTime(long v) {
        this.a = v;
        return this;
    }

    public e setText(CharSequence charSequence0) {
        this.c = charSequence0;
        return this;
    }

    public e setTextAlignment(int v) {
        this.d = v;
        return this;
    }

    public e setWidth(float f) {
        this.j = f;
        return this;
    }
}


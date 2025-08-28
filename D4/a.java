package d4;

import W3.c;
import W3.e;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import j4.E;
import j4.Y;
import java.nio.charset.Charset;
import java.util.List;

public final class a extends c {
    public final E o;
    public final boolean p;
    public final int q;
    public final int r;
    public final String s;
    public final float t;
    public final int u;

    public a(List list0) {
        super("Tx3gDecoder");
        this.o = new E();
        String s = "sans-serif";
        boolean z = false;
        if(list0 != null && list0.size() == 1) {
            switch(((byte[])list0.get(0)).length) {
                case 0x30: 
                case 53: {
                    byte[] arr_b = (byte[])list0.get(0);
                    this.q = arr_b[24];
                    this.r = (arr_b[26] & 0xFF) << 24 | (arr_b[27] & 0xFF) << 16 | (arr_b[28] & 0xFF) << 8 | arr_b[29] & 0xFF;
                    if("Serif".equals(Y.fromUtf8Bytes(arr_b, 43, arr_b.length - 43))) {
                        s = "serif";
                    }
                    this.s = s;
                    int v = arr_b[25] * 20;
                    this.u = v;
                    if((arr_b[0] & 0x20) != 0) {
                        z = true;
                    }
                    this.p = z;
                    if(z) {
                        float f = ((float)(arr_b[11] & 0xFF | (arr_b[10] & 0xFF) << 8)) / ((float)v);
                        this.t = f;
                        this.t = Y.constrainValue(f, 0.0f, 0.95f);
                        return;
                    }
                    this.t = 0.85f;
                    return;
                }
            }
        }
        this.q = 0;
        this.r = -1;
        this.s = "sans-serif";
        this.p = false;
        this.t = 0.85f;
    }

    @Override  // W3.c
    public final e c(byte[] arr_b, int v, boolean z) {
        String s;
        E e0 = this.o;
        e0.reset(arr_b, v);
        if(e0.bytesLeft() < 2) {
            throw new SubtitleDecoderException("Unexpected subtitle format.");
        }
        int v1 = e0.readUnsignedShort();
        if(v1 == 0) {
            s = "";
        }
        else if(e0.bytesLeft() >= 2) {
            switch(e0.peekChar()) {
                case 0xFEFF: 
                case 0xFFFE: {
                    s = e0.readString(v1, Charset.forName("UTF-16"));
                    break;
                }
                default: {
                    s = e0.readString(v1, Charset.forName("UTF-8"));
                }
            }
        }
        else {
            s = e0.readString(v1, Charset.forName("UTF-8"));
        }
        if(s.isEmpty()) {
            return b.EMPTY;
        }
        SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder(s);
        int v2 = spannableStringBuilder0.length();
        a.e(spannableStringBuilder0, this.q, 0, 0, v2, 0xFF0000);
        int v3 = spannableStringBuilder0.length();
        a.d(spannableStringBuilder0, this.r, -1, 0, v3, 0xFF0000);
        int v4 = spannableStringBuilder0.length();
        String s1 = this.s;
        if(s1 != "sans-serif") {
            spannableStringBuilder0.setSpan(new TypefaceSpan(s1), 0, v4, 0xFF0021);
        }
        float f = this.t;
        while(e0.bytesLeft() >= 8) {
            int v5 = e0.getPosition();
            int v6 = e0.readInt();
            int v7 = e0.readInt();
            if(v7 == 1937013100) {
                if(e0.bytesLeft() >= 2) {
                    int v8 = e0.readUnsignedShort();
                    int v9 = 0;
                    while(true) {
                        if(v9 >= v8) {
                            goto label_53;
                        }
                        if(e0.bytesLeft() < 12) {
                            throw new SubtitleDecoderException("Unexpected subtitle format.");
                        }
                        int v10 = e0.readUnsignedShort();
                        int v11 = e0.readUnsignedShort();
                        e0.skipBytes(2);
                        int v12 = e0.readUnsignedByte();
                        e0.skipBytes(1);
                        int v13 = e0.readInt();
                        a.e(spannableStringBuilder0, v12, this.q, v10, v11, 0);
                        a.d(spannableStringBuilder0, v13, this.r, v10, v11, 0);
                        ++v9;
                    }
                }
                throw new SubtitleDecoderException("Unexpected subtitle format.");
            }
            else if(v7 == 1952608120 && this.p) {
                if(e0.bytesLeft() < 2) {
                    throw new SubtitleDecoderException("Unexpected subtitle format.");
                }
                f = Y.constrainValue(((float)e0.readUnsignedShort()) / ((float)this.u), 0.0f, 0.95f);
            }
        label_53:
            e0.setPosition(v5 + v6);
        }
        return new b(new W3.b(spannableStringBuilder0, null, f, 0, 0, -3.402823E+38f, 0x80000000, -3.402823E+38f));
    }

    public static void d(SpannableStringBuilder spannableStringBuilder0, int v, int v1, int v2, int v3, int v4) {
        if(v != v1) {
            spannableStringBuilder0.setSpan(new ForegroundColorSpan(v >>> 8 | (v & 0xFF) << 24), v2, v3, v4 | 33);
        }
    }

    public static void e(SpannableStringBuilder spannableStringBuilder0, int v, int v1, int v2, int v3, int v4) {
        boolean z = true;
        if(v != v1) {
            boolean z1 = (v & 1) != 0;
            boolean z2 = (v & 2) != 0;
            if(!z1) {
                if(z2) {
                    spannableStringBuilder0.setSpan(new StyleSpan(2), v2, v3, v4 | 33);
                }
            }
            else if(z2) {
                spannableStringBuilder0.setSpan(new StyleSpan(3), v2, v3, v4 | 33);
            }
            else {
                spannableStringBuilder0.setSpan(new StyleSpan(1), v2, v3, v4 | 33);
            }
            if((v & 4) == 0) {
                z = false;
            }
            else {
                spannableStringBuilder0.setSpan(new UnderlineSpan(), v2, v3, v4 | 33);
            }
            if(!z && !z1 && !z2) {
                spannableStringBuilder0.setSpan(new StyleSpan(0), v2, v3, v4 | 33);
            }
        }
    }
}


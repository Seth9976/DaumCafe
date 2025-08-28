package a4;

import W3.c;
import W3.e;
import android.graphics.PointF;
import android.text.Layout.Alignment;
import j4.E;
import j4.Y;
import j4.v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class a extends c {
    public final boolean o;
    public final b p;
    public LinkedHashMap q;
    public float r;
    public float s;
    public static final Pattern t;

    static {
        a.t = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    }

    public a() {
        this(null);
    }

    public a(List list0) {
        super("SsaDecoder");
        this.r = -3.402823E+38f;
        this.s = -3.402823E+38f;
        if(list0 != null && !list0.isEmpty()) {
            this.o = true;
            String s = Y.fromUtf8Bytes(((byte[])list0.get(0)));
            j4.a.checkArgument(s.startsWith("Format:"));
            this.p = (b)j4.a.checkNotNull(b.fromFormatLine(s));
            this.e(new E(((byte[])list0.get(1))));
            return;
        }
        this.o = false;
        this.p = null;
    }

    @Override  // W3.c
    public final e c(byte[] arr_b, int v, boolean z) {
        int v8;
        W3.b b1;
        Layout.Alignment layout$Alignment0;
        float f4;
        float f3;
        float f5;
        int v7;
        int v6;
        a4.e e1;
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        E e0 = new E(arr_b, v);
        boolean z1 = this.o;
        if(!z1) {
            this.e(e0);
        }
        b b0 = z1 ? this.p : null;
    alab1:
        while(true) {
            while(true) {
                String s = e0.readLine();
                if(s == null) {
                    break alab1;
                }
                if(s.startsWith("Format:")) {
                    b0 = b.fromFormatLine(s);
                }
                else {
                    if(!s.startsWith("Dialogue:")) {
                        continue alab1;
                    }
                    if(b0 == null) {
                        v.w("SsaDecoder", "Skipping dialogue line before complete format: " + s);
                    }
                    else {
                        j4.a.checkArgument(s.startsWith("Dialogue:"));
                        String[] arr_s = s.substring(9).split(",", b0.length);
                        if(arr_s.length == b0.length) {
                            long v1 = a.f(arr_s[b0.startTimeIndex]);
                            if(Long.compare(v1, 0x8000000000000001L) == 0) {
                                v.w("SsaDecoder", "Skipping invalid timing: " + s);
                            }
                            else {
                                long v2 = a.f(arr_s[b0.endTimeIndex]);
                                if(v2 == 0x8000000000000001L) {
                                    v.w("SsaDecoder", "Skipping invalid timing: " + s);
                                }
                                else {
                                    LinkedHashMap linkedHashMap0 = this.q;
                                    int v3 = -1;
                                    if(linkedHashMap0 == null) {
                                        e1 = null;
                                    }
                                    else {
                                        int v4 = b0.styleIndex;
                                        if(v4 != -1) {
                                            e1 = (a4.e)linkedHashMap0.get(arr_s[v4].trim());
                                        }
                                    }
                                    String s1 = arr_s[b0.textIndex];
                                    d d0 = d.parseFromDialogue(s1);
                                    String s2 = d.stripStyleOverrides(s1).replaceAll("\\\\N", "\n").replaceAll("\\\\n", "\n");
                                    float f = this.r;
                                    float f1 = this.s;
                                    int v5 = d0.alignment;
                                    if(v5 != -1) {
                                        v3 = v5;
                                    }
                                    else if(e1 != null) {
                                        v3 = e1.alignment;
                                    }
                                    switch(v3) {
                                        case -1: {
                                            v6 = 0x80000000;
                                            break;
                                        }
                                        case 1: 
                                        case 4: 
                                        case 7: {
                                            v6 = 0;
                                            break;
                                        }
                                        case 2: 
                                        case 5: 
                                        case 8: {
                                            v6 = 1;
                                            break;
                                        }
                                        case 3: 
                                        case 6: 
                                        case 9: {
                                            v6 = 2;
                                            break;
                                        }
                                        default: {
                                            net.daum.android.cafe.widget.errorlayout.d.g(v3, "Unknown alignment: ", "SsaDecoder");
                                            v6 = 0x80000000;
                                        }
                                    }
                                    switch(v3) {
                                        case -1: {
                                            v7 = 0x80000000;
                                            break;
                                        }
                                        case 1: 
                                        case 2: 
                                        case 3: {
                                            v7 = 2;
                                            break;
                                        }
                                        case 4: 
                                        case 5: 
                                        case 6: {
                                            v7 = 1;
                                            break;
                                        }
                                        case 7: 
                                        case 8: 
                                        case 9: {
                                            v7 = 0;
                                            break;
                                        }
                                        default: {
                                            net.daum.android.cafe.widget.errorlayout.d.g(v3, "Unknown alignment: ", "SsaDecoder");
                                            v7 = 0x80000000;
                                        }
                                    }
                                    PointF pointF0 = d0.position;
                                    float f2 = -3.402823E+38f;
                                    if(pointF0 == null || f1 == -3.402823E+38f || f == -3.402823E+38f) {
                                        switch(v6) {
                                            case 0: {
                                                f5 = 0.05f;
                                                break;
                                            }
                                            case 1: {
                                                f5 = 0.5f;
                                                break;
                                            }
                                            case 2: {
                                                f5 = 0.95f;
                                                break;
                                            }
                                            default: {
                                                f5 = -3.402823E+38f;
                                            }
                                        }
                                        switch(v7) {
                                            case 0: {
                                                f2 = 0.05f;
                                                break;
                                            }
                                            case 1: {
                                                f2 = 0.5f;
                                                break;
                                            }
                                            case 2: {
                                                f2 = 0.95f;
                                            }
                                        }
                                        f4 = f2;
                                        f3 = f5;
                                    }
                                    else {
                                        f3 = pointF0.x / f;
                                        f4 = pointF0.y / f1;
                                    }
                                    switch(v3) {
                                        case -1: {
                                            layout$Alignment0 = null;
                                            break;
                                        }
                                        case 1: 
                                        case 4: 
                                        case 7: {
                                            layout$Alignment0 = Layout.Alignment.ALIGN_NORMAL;
                                            break;
                                        }
                                        case 2: 
                                        case 5: 
                                        case 8: {
                                            layout$Alignment0 = Layout.Alignment.ALIGN_CENTER;
                                            break;
                                        }
                                        case 3: 
                                        case 6: 
                                        case 9: {
                                            layout$Alignment0 = Layout.Alignment.ALIGN_OPPOSITE;
                                            break;
                                        }
                                        default: {
                                            net.daum.android.cafe.widget.errorlayout.d.g(v3, "Unknown alignment: ", "SsaDecoder");
                                            layout$Alignment0 = null;
                                        }
                                    }
                                    b1 = new W3.b(s2, layout$Alignment0, f4, 0, v7, f3, v6, -3.402823E+38f);
                                    v8 = a.d(v1, arrayList1, arrayList0);
                                    int v9 = a.d(v2, arrayList1, arrayList0);
                                label_107:
                                    if(v8 < v9) {
                                        break;
                                    }
                                }
                            }
                        }
                        else {
                            v.w("SsaDecoder", "Skipping dialogue line with fewer columns than format: " + s);
                        }
                    }
                }
            }
            ((List)arrayList0.get(v8)).add(b1);
            ++v8;
            goto label_107;
        }
        return new f(arrayList0, arrayList1);
    }

    public static int d(long v, ArrayList arrayList0, ArrayList arrayList1) {
        int v2;
        for(int v1 = arrayList0.size() - 1; true; --v1) {
            v2 = 0;
            if(v1 < 0) {
                break;
            }
            if(((long)(((Long)arrayList0.get(v1)))) == v) {
                return v1;
            }
            if(((long)(((Long)arrayList0.get(v1)))) < v) {
                v2 = v1 + 1;
                break;
            }
        }
        arrayList0.add(v2, v);
        arrayList1.add(v2, (v2 == 0 ? new ArrayList() : new ArrayList(((Collection)arrayList1.get(v2 - 1)))));
        return v2;
    }

    public final void e(E e0) {
        String s1;
    alab1:
        while(true) {
            do {
            label_0:
                String s = e0.readLine();
                if(s == null) {
                    break alab1;
                }
                if(!"[Script Info]".equalsIgnoreCase(s)) {
                    goto label_15;
                }
            label_3:
                s1 = e0.readLine();
            }
            while(s1 == null || e0.bytesLeft() != 0 && e0.peekUnsignedByte() == 91);
            String[] arr_s = s1.split(":");
            if(arr_s.length != 2) {
                goto label_3;
            }
            String s2 = Y.toLowerInvariant(arr_s[0].trim());
            s2.getClass();
            if(s2.equals("playresx")) {
            }
            else if(s2.equals("playresy")) {
                this.s = Float.parseFloat(arr_s[1].trim());
                goto label_3;
            }
            else {
                goto label_3;
            }
            this.r = Float.parseFloat(arr_s[1].trim());
            goto label_3;
        label_15:
            if("[V4+ Styles]".equalsIgnoreCase(s)) {
                LinkedHashMap linkedHashMap0 = new LinkedHashMap();
                a4.c c0 = null;
                while(true) {
                    String s3 = e0.readLine();
                    if(s3 == null || e0.bytesLeft() != 0 && e0.peekUnsignedByte() == 91) {
                        break;
                    }
                    if(s3.startsWith("Format:")) {
                        c0 = a4.c.fromFormatLine(s3);
                    }
                    else if(!s3.startsWith("Style:")) {
                    }
                    else if(c0 == null) {
                        v.w("SsaDecoder", "Skipping \'Style:\' line before \'Format:\' line: " + s3);
                    }
                    else {
                        a4.e e1 = a4.e.fromStyleLine(s3, c0);
                        if(e1 != null) {
                            linkedHashMap0.put(e1.name, e1);
                        }
                    }
                }
                this.q = linkedHashMap0;
                goto label_0;
            }
            if("[V4 Styles]".equalsIgnoreCase(s)) {
                v.i("SsaDecoder", "[V4 Styles] are not supported");
                goto label_0;
            }
            if(!"[Events]".equalsIgnoreCase(s)) {
                goto label_0;
            }
            break;
        }
    }

    public static long f(String s) {
        Matcher matcher0 = a.t.matcher(s.trim());
        if(!matcher0.matches()) {
            return 0x8000000000000001L;
        }
        long v = Long.parseLong(((String)Y.castNonNull(matcher0.group(1))));
        long v1 = Long.parseLong(((String)Y.castNonNull(matcher0.group(2))));
        long v2 = Long.parseLong(((String)Y.castNonNull(matcher0.group(3))));
        return Long.parseLong(((String)Y.castNonNull(matcher0.group(4)))) * 10000L + (v2 * 1000000L + (v1 * 60000000L + v * 3600000000L));
    }
}


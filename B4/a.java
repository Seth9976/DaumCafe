package b4;

import W3.b;
import W3.c;
import W3.e;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import j4.E;
import j4.v;
import j4.w;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class a extends c {
    public final StringBuilder o;
    public final ArrayList p;
    public static final Pattern q;
    public static final Pattern r;

    static {
        a.q = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");
        a.r = Pattern.compile("\\{\\\\.*?\\}");
    }

    public a() {
        super("SubripDecoder");
        this.o = new StringBuilder();
        this.p = new ArrayList();
    }

    @Override  // W3.c
    public final e c(byte[] arr_b, int v, boolean z) {
        float f1;
        float f;
        int v6;
        int v5;
        b b0;
        ArrayList arrayList0 = new ArrayList();
        w w0 = new w();
        E e0 = new E(arr_b, v);
        String s;
        while((s = e0.readLine()) != null) {
            if(s.length() != 0) {
                try {
                    Integer.parseInt(s);
                }
                catch(NumberFormatException unused_ex) {
                    v.w("SubripDecoder", "Skipping invalid index: " + s);
                    continue;
                }
                String s1 = e0.readLine();
                if(s1 == null) {
                    v.w("SubripDecoder", "Unexpected end");
                    break;
                }
                Matcher matcher0 = a.q.matcher(s1);
                if(matcher0.matches()) {
                    w0.add(a.d(matcher0, 1));
                    w0.add(a.d(matcher0, 6));
                    StringBuilder stringBuilder0 = this.o;
                    stringBuilder0.setLength(0);
                    ArrayList arrayList1 = this.p;
                    arrayList1.clear();
                    for(String s2 = e0.readLine(); !TextUtils.isEmpty(s2); s2 = e0.readLine()) {
                        if(stringBuilder0.length() > 0) {
                            stringBuilder0.append("<br>");
                        }
                        String s3 = s2.trim();
                        StringBuilder stringBuilder1 = new StringBuilder(s3);
                        Matcher matcher1 = a.r.matcher(s3);
                        for(int v1 = 0; matcher1.find(); v1 += v3) {
                            String s4 = matcher1.group();
                            arrayList1.add(s4);
                            int v2 = matcher1.start();
                            int v3 = s4.length();
                            stringBuilder1.replace(v2 - v1, v2 - v1 + v3, "");
                        }
                        stringBuilder0.append(stringBuilder1.toString());
                    }
                    Spanned spanned0 = Html.fromHtml(stringBuilder0.toString());
                    int v4 = 0;
                    while(true) {
                        String s5 = null;
                        if(v4 < arrayList1.size()) {
                            String s6 = (String)arrayList1.get(v4);
                            if(s6.matches("\\{\\\\an[1-9]\\}")) {
                                s5 = s6;
                            }
                            else {
                                ++v4;
                                continue;
                            }
                        }
                        break;
                    }
                    if(s5 == null) {
                        b0 = new b(spanned0);
                    }
                    else {
                        switch(s5) {
                            case "{\an1}": {
                                v5 = 0;
                                break;
                            }
                            case "{\an2}": {
                                v5 = 1;
                                break;
                            }
                            case "{\an3}": {
                                v5 = 2;
                                break;
                            }
                            case "{\an4}": {
                                v5 = 0;
                                break;
                            }
                            case "{\an5}": {
                                v5 = 1;
                                break;
                            }
                            case "{\an6}": {
                                v5 = 2;
                                break;
                            }
                            case "{\an7}": {
                                v5 = 0;
                                break;
                            }
                            case "{\an8}": {
                                v5 = 1;
                                break;
                            }
                            case "{\an9}": {
                                v5 = 2;
                                break;
                            }
                            default: {
                                v5 = 1;
                            }
                        }
                        switch(s5) {
                            case "{\an1}": {
                                v6 = 2;
                                f = 0.92f;
                                break;
                            }
                            case "{\an2}": {
                                v6 = 2;
                                f = 0.92f;
                                break;
                            }
                            case "{\an3}": {
                                v6 = 2;
                                f = 0.92f;
                                break;
                            }
                            case "{\an4}": 
                            case "{\an5}": 
                            case "{\an6}": {
                                v6 = 1;
                                f = 0.5f;
                                break;
                            }
                            case "{\an7}": 
                            case "{\an8}": 
                            case "{\an9}": {
                                v6 = 0;
                                f = 0.08f;
                                break;
                            }
                            default: {
                                v6 = 1;
                                f = 0.5f;
                            }
                        }
                        switch(v5) {
                            case 0: {
                                f1 = 0.08f;
                                break;
                            }
                            case 1: {
                                f1 = 0.5f;
                                break;
                            }
                            case 2: {
                                f1 = 0.92f;
                                break;
                            }
                            default: {
                                throw new IllegalArgumentException();
                            }
                        }
                        b0 = new b(spanned0, null, f, 0, v6, f1, v5, -3.402823E+38f);
                    }
                    arrayList0.add(b0);
                    arrayList0.add(b.EMPTY);
                }
                else {
                    v.w("SubripDecoder", "Skipping invalid timing: " + s1);
                }
            }
        }
        b[] arr_b1 = new b[arrayList0.size()];
        arrayList0.toArray(arr_b1);
        return new b4.b(arr_b1, w0.toArray());
    }

    public static long d(Matcher matcher0, int v) {
        String s = matcher0.group(v + 1);
        long v1 = s == null ? 0L : Long.parseLong(s) * 3600000L;
        long v2 = Long.parseLong(matcher0.group(v + 2));
        long v3 = Long.parseLong(matcher0.group(v + 3)) * 1000L + (v2 * 60000L + v1);
        String s1 = matcher0.group(v + 4);
        if(s1 != null) {
            v3 += Long.parseLong(s1);
        }
        return v3 * 1000L;
    }
}


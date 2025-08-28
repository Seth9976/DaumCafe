package e4;

import android.text.TextUtils;
import j4.E;
import j4.Y;
import j4.f;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class a {
    public final E a;
    public final StringBuilder b;
    public static final Pattern c;

    static {
        a.c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    }

    public a() {
        super();
        this.a = new E();
        this.b = new StringBuilder();
    }

    public static String a(E e0, StringBuilder stringBuilder0) {
        boolean z = false;
        stringBuilder0.setLength(0);
        int v = e0.getPosition();
        int v1 = e0.limit();
        while(v < v1 && !z) {
            int v2 = (char)e0.data[v];
            if((v2 < 65 || v2 > 90) && (v2 < 97 || v2 > 0x7A) && (v2 < 0x30 || v2 > 57) && (v2 != 35 && v2 != 45 && v2 != 46 && v2 != 0x5F)) {
                z = true;
            }
            else {
                ++v;
                stringBuilder0.append(((char)v2));
            }
        }
        e0.skipBytes(v - e0.getPosition());
        return stringBuilder0.toString();
    }

    public static String b(E e0, StringBuilder stringBuilder0) {
        a.c(e0);
        if(e0.bytesLeft() == 0) {
            return null;
        }
        String s = a.a(e0, stringBuilder0);
        return "".equals(s) ? "" + ((char)e0.readUnsignedByte()) : s;
    }

    public static void c(E e0) {
    alab1:
        while(true) {
            boolean z = true;
        alab2:
            while(true) {
                if(e0.bytesLeft() <= 0 || !z) {
                    break alab1;
                }
                switch(((char)e0.data[e0.getPosition()])) {
                    case 9: 
                    case 10: 
                    case 12: 
                    case 13: 
                    case 0x20: {
                        break;
                    }
                    default: {
                        int v = e0.getPosition();
                        int v1 = e0.limit();
                        byte[] arr_b = e0.data;
                        int v2 = v + 2;
                        if(v2 <= v1 && arr_b[v] == 0x2F && arr_b[v + 1] == 42) {
                            while(v2 + 1 < v1) {
                                if(((char)arr_b[v2]) == 42 && ((char)arr_b[v2 + 1]) == 0x2F) {
                                    v2 += 2;
                                    v1 = v2;
                                }
                                else {
                                    ++v2;
                                }
                            }
                            e0.skipBytes(v1 - e0.getPosition());
                            break alab2;
                        }
                        z = false;
                        continue;
                    }
                }
                e0.skipBytes(1);
                break;
            }
        }
    }

    public List parseBlock(E e0) {
        String s5;
        Object object0;
        StringBuilder stringBuilder0 = this.b;
        stringBuilder0.setLength(0);
        int v = e0.getPosition();
        while(!TextUtils.isEmpty(e0.readLine())) {
        }
        E e1 = this.a;
        e1.reset(e0.data, e0.getPosition());
        e1.setPosition(v);
        List list0 = new ArrayList();
        while(true) {
            a.c(e1);
            if(e1.bytesLeft() < 5) {
                object0 = null;
            }
            else if("::cue".equals(e1.readString(5))) {
                int v1 = e1.getPosition();
                String s = a.b(e1, stringBuilder0);
                if(s == null) {
                    object0 = null;
                }
                else if("{".equals(s)) {
                    e1.setPosition(v1);
                    object0 = "";
                }
                else {
                    if("(".equals(s)) {
                        int v2 = e1.getPosition();
                        int v3 = e1.limit();
                        boolean z = false;
                        while(v2 < v3 && !z) {
                            z = ((char)e1.data[v2]) == 41;
                            ++v2;
                        }
                        object0 = e1.readString(v2 - 1 - e1.getPosition()).trim();
                    }
                    else {
                        object0 = null;
                    }
                    if(!")".equals(a.b(e1, stringBuilder0))) {
                        object0 = null;
                    }
                }
            }
            else {
                object0 = null;
            }
            if(object0 == null || !"{".equals(a.b(e1, stringBuilder0))) {
                break;
            }
            d d0 = new d();
            if(!"".equals(object0)) {
                int v4 = ((String)object0).indexOf(91);
                if(v4 != -1) {
                    Matcher matcher0 = a.c.matcher(((String)object0).substring(v4));
                    if(matcher0.matches()) {
                        d0.setTargetVoice(matcher0.group(1));
                    }
                    object0 = ((String)object0).substring(0, v4);
                }
                String[] arr_s = Y.split(((String)object0), "\\.");
                String s1 = arr_s[0];
                int v5 = s1.indexOf(35);
                if(v5 == -1) {
                    d0.setTargetTagName(s1);
                }
                else {
                    d0.setTargetTagName(s1.substring(0, v5));
                    d0.setTargetId(s1.substring(v5 + 1));
                }
                if(arr_s.length > 1) {
                    d0.setTargetClasses(((String[])Y.nullSafeArrayCopyOfRange(arr_s, 1, arr_s.length)));
                }
            }
            String s2 = null;
            int v6 = 0;
            while(v6 == 0) {
                int v7 = e1.getPosition();
                s2 = a.b(e1, stringBuilder0);
                int v8 = s2 == null || "}".equals(s2) ? 1 : 0;
                if(v8 == 0) {
                    e1.setPosition(v7);
                    a.c(e1);
                    String s3 = a.a(e1, stringBuilder0);
                    if(!"".equals(s3) && ":".equals(a.b(e1, stringBuilder0))) {
                        a.c(e1);
                        StringBuilder stringBuilder1 = new StringBuilder();
                        boolean z1 = false;
                        while(true) {
                            if(!z1) {
                                int v9 = e1.getPosition();
                                String s4 = a.b(e1, stringBuilder0);
                                if(s4 == null) {
                                    s5 = null;
                                    break;
                                }
                                else {
                                    if("}".equals(s4) || ";".equals(s4)) {
                                        e1.setPosition(v9);
                                        z1 = true;
                                    }
                                    else {
                                        stringBuilder1.append(s4);
                                    }
                                    continue;
                                }
                            }
                            s5 = stringBuilder1.toString();
                            break;
                        }
                        if(s5 != null && !"".equals(s5)) {
                            int v10 = e1.getPosition();
                            String s6 = a.b(e1, stringBuilder0);
                            if(";".equals(s6)) {
                            label_91:
                                if("color".equals(s3)) {
                                    d0.setFontColor(f.parseCssColor(s5));
                                }
                                else if("background-color".equals(s3)) {
                                    d0.setBackgroundColor(f.parseCssColor(s5));
                                }
                                else if(!"text-decoration".equals(s3)) {
                                    if("font-family".equals(s3)) {
                                        d0.setFontFamily(s5);
                                    }
                                    else if(!"font-weight".equals(s3)) {
                                        if("font-style".equals(s3) && "italic".equals(s5)) {
                                            d0.setItalic(true);
                                        }
                                    }
                                    else if("bold".equals(s5)) {
                                        d0.setBold(true);
                                    }
                                }
                                else if("underline".equals(s5)) {
                                    d0.setUnderline(true);
                                }
                            }
                            else if("}".equals(s6)) {
                                e1.setPosition(v10);
                                goto label_91;
                            }
                        }
                    }
                }
                v6 = v8;
            }
            if("}".equals(s2)) {
                ((ArrayList)list0).add(d0);
            }
        }
        return list0;
    }
}


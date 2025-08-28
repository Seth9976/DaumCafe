package c4;

import O1.f;
import W3.e;
import android.text.Layout.Alignment;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import j4.Y;
import j4.Z;
import j4.v;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

public final class c extends W3.c {
    public final XmlPullParserFactory o;
    public static final Pattern p;
    public static final Pattern q;
    public static final Pattern r;
    public static final Pattern s;
    public static final Pattern t;
    public static final Pattern u;
    public static final f v;
    public static final a w;

    static {
        c.p = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
        c.q = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
        c.r = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
        c.s = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");
        c.t = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");
        c.u = Pattern.compile("^(\\d+) (\\d+)$");
        c.v = new f(30.0f, 1, 1);
        c.w = new a(15);
    }

    public c() {
        super("TtmlDecoder");
        try {
            XmlPullParserFactory xmlPullParserFactory0 = XmlPullParserFactory.newInstance();
            this.o = xmlPullParserFactory0;
            xmlPullParserFactory0.setNamespaceAware(true);
        }
        catch(XmlPullParserException xmlPullParserException0) {
            throw new RuntimeException("Couldn\'t create XmlPullParserFactory instance", xmlPullParserException0);
        }
    }

    @Override  // W3.c
    public final e c(byte[] arr_b, int v, boolean z) {
        f f1;
        a a2;
        try {
            XmlPullParser xmlPullParser0 = this.o.newPullParser();
            HashMap hashMap0 = new HashMap();
            HashMap hashMap1 = new HashMap();
            HashMap hashMap2 = new HashMap();
            b b0 = null;
            hashMap1.put("", new c4.e(null));
            xmlPullParser0.setInput(new ByteArrayInputStream(arr_b, 0, v), null);
            ArrayDeque arrayDeque0 = new ArrayDeque();
            int v1 = xmlPullParser0.getEventType();
            f f0 = c.v;
            a a0 = c.w;
            int v2 = 0;
            e e0 = null;
            a a1 = a0;
            while(true) {
                if(v1 == 1) {
                    return e0;
                }
                d d0 = (d)arrayDeque0.peek();
                if(v2 == 0) {
                    String s = xmlPullParser0.getName();
                    if(v1 == 2) {
                        if("tt".equals(s)) {
                            f0 = c.h(xmlPullParser0);
                            a1 = c.f(xmlPullParser0, a0);
                            b0 = c.m(xmlPullParser0);
                        }
                        if(c.e(s)) {
                            if("head".equals(s)) {
                                a2 = a1;
                                f1 = f0;
                                c.i(xmlPullParser0, hashMap0, a1, b0, hashMap1, hashMap2);
                            }
                            else {
                                try {
                                    a2 = a1;
                                    f1 = f0;
                                    d d1 = c.j(xmlPullParser0, d0, hashMap1, f1);
                                    arrayDeque0.push(d1);
                                    if(d0 != null) {
                                        d0.addChild(d1);
                                    }
                                }
                                catch(SubtitleDecoderException subtitleDecoderException0) {
                                    v.w("TtmlDecoder", "Suppressing parser error", subtitleDecoderException0);
                                    v2 = 1;
                                }
                            }
                            a1 = a2;
                            f0 = f1;
                        }
                        else {
                            v.i("TtmlDecoder", "Ignoring unsupported tag: " + xmlPullParser0.getName());
                            v2 = 1;
                        }
                    }
                    else {
                        switch(v1) {
                            case 3: {
                                if(xmlPullParser0.getName().equals("tt")) {
                                    e0 = new h(((d)arrayDeque0.peek()), hashMap0, hashMap1, hashMap2);
                                }
                                arrayDeque0.pop();
                                break;
                            }
                            case 4: {
                                d0.addChild(d.buildTextNode(xmlPullParser0.getText()));
                            }
                        }
                    }
                }
                else if(v1 == 2) {
                    ++v2;
                }
                else if(v1 == 3) {
                    --v2;
                }
                xmlPullParser0.next();
                v1 = xmlPullParser0.getEventType();
            }
        }
        catch(XmlPullParserException xmlPullParserException0) {
        }
        catch(IOException iOException0) {
            throw new IllegalStateException("Unexpected error when reading input.", iOException0);
        }
        throw new SubtitleDecoderException("Unable to decode source", xmlPullParserException0);
    }

    public static g d(g g0) {
        return g0 == null ? new g() : g0;
    }

    // 去混淆评级： 中等(150)
    public static boolean e(String s) {
        return s.equals("tt") || s.equals("head") || s.equals("body") || s.equals("div") || s.equals("p") || s.equals("span") || s.equals("br") || s.equals("style") || s.equals("styling") || s.equals("layout") || s.equals("region") || s.equals("metadata") || s.equals("image") || s.equals("data") || s.equals("information");
    }

    public static a f(XmlPullParser xmlPullParser0, a a0) {
        String s = xmlPullParser0.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if(s == null) {
            return a0;
        }
        Matcher matcher0 = c.u.matcher(s);
        if(!matcher0.matches()) {
            v.w("TtmlDecoder", "Ignoring malformed cell resolution: " + s);
            return a0;
        }
        try {
            int v = Integer.parseInt(matcher0.group(1));
            int v1 = Integer.parseInt(matcher0.group(2));
            if(v == 0 || v1 == 0) {
                throw new SubtitleDecoderException("Invalid cell resolution " + v + " " + v1);
            }
            return new a(v1);
        }
        catch(NumberFormatException unused_ex) {
            v.w("TtmlDecoder", "Ignoring malformed cell resolution: " + s);
            return a0;
        }
    }

    public static void g(String s, g g0) {
        Matcher matcher0;
        String[] arr_s = Y.split(s, "\\s+");
        Pattern pattern0 = c.r;
        boolean z = false;
        if(arr_s.length == 1) {
            z = true;
            matcher0 = pattern0.matcher(s);
        }
        else if(arr_s.length == 2) {
            z = true;
            matcher0 = pattern0.matcher(arr_s[1]);
            v.w("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if(z) {
            if(!matcher0.matches()) {
                throw new SubtitleDecoderException("Invalid expression for fontSize: \'" + s + "\'.");
            }
            String s1 = matcher0.group(3);
            s1.getClass();
            switch(s1) {
                case "%": {
                    g0.setFontSizeUnit(3);
                    break;
                }
                case "em": {
                    g0.setFontSizeUnit(2);
                    break;
                }
                case "px": {
                    g0.setFontSizeUnit(1);
                    break;
                }
                default: {
                    throw new SubtitleDecoderException("Invalid unit for fontSize: \'" + s1 + "\'.");
                }
            }
            g0.setFontSize(((float)Float.valueOf(matcher0.group(1))));
            return;
        }
        StringBuilder stringBuilder0 = new StringBuilder("Invalid number of entries for fontSize: ");
        throw new SubtitleDecoderException(B.e.l(arr_s.length, ".", stringBuilder0));
    }

    public static f h(XmlPullParser xmlPullParser0) {
        float f;
        String s = xmlPullParser0.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int v = s == null ? 30 : Integer.parseInt(s);
        String s1 = xmlPullParser0.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if(s1 == null) {
            f = 1.0f;
        }
        else {
            String[] arr_s = Y.split(s1, " ");
            if(arr_s.length != 2) {
                throw new SubtitleDecoderException("frameRateMultiplier doesn\'t have 2 parts");
            }
            f = ((float)Integer.parseInt(arr_s[0])) / ((float)Integer.parseInt(arr_s[1]));
        }
        f f1 = c.v;
        int v1 = f1.b;
        String s2 = xmlPullParser0.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if(s2 != null) {
            v1 = Integer.parseInt(s2);
        }
        String s3 = xmlPullParser0.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        return s3 == null ? new f(((float)v) * f, v1, f1.c) : new f(((float)v) * f, v1, Integer.parseInt(s3));
    }

    public static void i(XmlPullParser xmlPullParser0, HashMap hashMap0, a a0, b b0, HashMap hashMap1, HashMap hashMap2) {
        Object object0;
        float f8;
        float f7;
        float f6;
        float f5;
        float f3;
        float f2;
        float f1;
        do {
            xmlPullParser0.next();
            if(Z.isStartTag(xmlPullParser0, "style")) {
                String s = Z.getAttributeValue(xmlPullParser0, "style");
                g g0 = c.k(xmlPullParser0, new g());
                if(s != null) {
                    String s1 = s.trim();
                    String[] arr_s = s1.isEmpty() ? new String[0] : Y.split(s1, "\\s+");
                    for(int v = 0; v < arr_s.length; ++v) {
                        g0.chain(((g)hashMap0.get(arr_s[v])));
                    }
                }
                if(g0.getId() != null) {
                    hashMap0.put(g0.getId(), g0);
                }
            }
            else if(Z.isStartTag(xmlPullParser0, "region")) {
                String s2 = Z.getAttributeValue(xmlPullParser0, "id");
                if(s2 != null) {
                    String s3 = Z.getAttributeValue(xmlPullParser0, "origin");
                    if(s3 == null) {
                    label_88:
                        v.w("TtmlDecoder", "Ignoring region without an origin");
                    }
                    else {
                        Pattern pattern0 = c.s;
                        Matcher matcher0 = pattern0.matcher(s3);
                        Pattern pattern1 = c.t;
                        Matcher matcher1 = pattern1.matcher(s3);
                        int v1 = 2;
                        if(matcher0.matches()) {
                            try {
                                float f = Float.parseFloat(matcher0.group(1)) / 100.0f;
                                f1 = Float.parseFloat(matcher0.group(2)) / 100.0f;
                                f2 = f;
                                goto label_44;
                            }
                            catch(NumberFormatException unused_ex) {
                                v.w("TtmlDecoder", "Ignoring region with malformed origin: " + s3);
                                goto label_89;
                            }
                        }
                        else if(matcher1.matches()) {
                            if(b0 == null) {
                                v.w("TtmlDecoder", "Ignoring region with missing tts:extent: " + s3);
                                goto label_89;
                            }
                            else {
                                try {
                                    int v2 = Integer.parseInt(matcher1.group(1));
                                    int v3 = Integer.parseInt(matcher1.group(2));
                                    f2 = ((float)v2) / ((float)b0.a);
                                    f3 = (float)v3;
                                }
                                catch(NumberFormatException unused_ex) {
                                    v.w("TtmlDecoder", "Ignoring region with malformed origin: " + s3);
                                    goto label_89;
                                }
                                f1 = f3 / ((float)b0.b);
                            }
                        label_44:
                            String s4 = Z.getAttributeValue(xmlPullParser0, "extent");
                            if(s4 != null) {
                                Matcher matcher2 = pattern0.matcher(s4);
                                Matcher matcher3 = pattern1.matcher(s4);
                                if(matcher2.matches()) {
                                    try {
                                        float f4 = Float.parseFloat(matcher2.group(1)) / 100.0f;
                                        f5 = Float.parseFloat(matcher2.group(2)) / 100.0f;
                                        f6 = f4;
                                        goto label_68;
                                    }
                                    catch(NumberFormatException unused_ex) {
                                        v.w("TtmlDecoder", "Ignoring region with malformed extent: " + s3);
                                        goto label_89;
                                    }
                                }
                                else if(matcher3.matches()) {
                                    if(b0 == null) {
                                        v.w("TtmlDecoder", "Ignoring region with missing tts:extent: " + s3);
                                        goto label_89;
                                    }
                                    else {
                                        try {
                                            int v4 = Integer.parseInt(matcher3.group(1));
                                            int v5 = Integer.parseInt(matcher3.group(2));
                                            f7 = ((float)v4) / ((float)b0.a);
                                            f8 = (float)v5;
                                        }
                                        catch(NumberFormatException unused_ex) {
                                            v.w("TtmlDecoder", "Ignoring region with malformed extent: " + s3);
                                            goto label_89;
                                        }
                                        f6 = f7;
                                        f5 = f8 / ((float)b0.b);
                                    }
                                label_68:
                                    String s5 = Z.getAttributeValue(xmlPullParser0, "displayAlign");
                                    if(s5 == null) {
                                        v1 = 0;
                                    }
                                    else {
                                        String s6 = Y.toLowerInvariant(s5);
                                        s6.getClass();
                                        if(s6.equals("center")) {
                                            f1 = f5 / 2.0f + f1;
                                            v1 = 1;
                                        }
                                        else if(s6.equals("after")) {
                                            f1 += f5;
                                        }
                                    }
                                    object0 = new c4.e(s2, f2, f1, 0, v1, f6, f5, 1, 1.0f / ((float)a0.a));
                                    goto label_90;
                                }
                                else {
                                    v.w("TtmlDecoder", "Ignoring region with unsupported extent: " + s3);
                                    goto label_89;
                                }
                            }
                            v.w("TtmlDecoder", "Ignoring region without an extent");
                            goto label_89;
                        }
                        else {
                            v.w("TtmlDecoder", "Ignoring region with unsupported origin: " + s3);
                            goto label_89;
                        }
                        goto label_88;
                    }
                }
            label_89:
                object0 = null;
            label_90:
                if(object0 != null) {
                    hashMap1.put(object0.id, object0);
                }
            }
            else if(Z.isStartTag(xmlPullParser0, "metadata")) {
                while(true) {
                    xmlPullParser0.next();
                    if(Z.isStartTag(xmlPullParser0, "image")) {
                        String s7 = Z.getAttributeValue(xmlPullParser0, "id");
                        if(s7 != null) {
                            hashMap2.put(s7, xmlPullParser0.nextText());
                        }
                    }
                    if(Z.isEndTag(xmlPullParser0, "metadata")) {
                        break;
                    }
                }
            }
        }
        while(!Z.isEndTag(xmlPullParser0, "head"));
    }

    public static d j(XmlPullParser xmlPullParser0, d d0, HashMap hashMap0, f f0) {
        int v = xmlPullParser0.getAttributeCount();
        g g0 = c.k(xmlPullParser0, null);
        String[] arr_s = null;
        String s = null;
        String s1 = "";
        long v2 = 0x8000000000000001L;
        long v3 = 0x8000000000000001L;
        long v4 = 0x8000000000000001L;
        for(int v1 = 0; v1 < v; ++v1) {
            String s2 = xmlPullParser0.getAttributeName(v1);
            String s3 = xmlPullParser0.getAttributeValue(v1);
            s2.getClass();
            switch(s2) {
                case "backgroundImage": {
                    if(s3.startsWith("#")) {
                        s = s3.substring(1);
                    }
                    break;
                }
                case "begin": {
                    v2 = c.l(s3, f0);
                    break;
                }
                case "dur": {
                    v4 = c.l(s3, f0);
                    break;
                }
                case "end": {
                    v3 = c.l(s3, f0);
                    break;
                }
                case "region": {
                    if(hashMap0.containsKey(s3)) {
                        s1 = s3;
                    }
                    break;
                }
                case "style": {
                    String s4 = s3.trim();
                    String[] arr_s1 = s4.isEmpty() ? new String[0] : Y.split(s4, "\\s+");
                    if(arr_s1.length > 0) {
                        arr_s = arr_s1;
                    }
                }
            }
        }
        if(d0 != null) {
            long v5 = d0.startTimeUs;
            if(v5 != 0x8000000000000001L) {
                if(v2 != 0x8000000000000001L) {
                    v2 += v5;
                }
                if(v3 != 0x8000000000000001L) {
                    v3 += v5;
                }
            }
        }
        if(v3 == 0x8000000000000001L) {
            if(v4 != 0x8000000000000001L) {
                return d.buildNode(xmlPullParser0.getName(), v2, v2 + v4, g0, arr_s, s1, s);
            }
            if(d0 != null) {
                return d0.endTimeUs == 0x8000000000000001L ? d.buildNode(xmlPullParser0.getName(), v2, 0x8000000000000001L, g0, arr_s, s1, s) : d.buildNode(xmlPullParser0.getName(), v2, d0.endTimeUs, g0, arr_s, s1, s);
            }
        }
        return d.buildNode(xmlPullParser0.getName(), v2, v3, g0, arr_s, s1, s);
    }

    public static g k(XmlPullParser xmlPullParser0, g g0) {
        String s4;
        int v = xmlPullParser0.getAttributeCount();
        int v1 = 0;
        while(v1 < v) {
            String s = xmlPullParser0.getAttributeValue(v1);
            String s1 = xmlPullParser0.getAttributeName(v1);
            s1.getClass();
            switch(s1) {
                case "backgroundColor": {
                    g0 = c.d(g0);
                    try {
                        g0.setBackgroundColor(j4.f.parseTtmlColor(s));
                        break;
                    }
                    catch(IllegalArgumentException unused_ex) {
                        s4 = "Failed parsing background value: ";
                    }
                label_59:
                    B.e.C(s4, s, "TtmlDecoder");
                    break;
                }
                case "color": {
                    g0 = c.d(g0);
                    try {
                        g0.setFontColor(j4.f.parseTtmlColor(s));
                        break;
                    }
                    catch(IllegalArgumentException unused_ex) {
                        s4 = "Failed parsing color value: ";
                        goto label_59;
                    }
                }
                case "fontFamily": {
                    g0 = c.d(g0).setFontFamily(s);
                    break;
                }
                case "fontSize": {
                    try {
                        g0 = c.d(g0);
                        c.g(s, g0);
                        break;
                    }
                    catch(SubtitleDecoderException unused_ex) {
                        s4 = "Failed parsing fontSize value: ";
                        goto label_59;
                    }
                }
                case "fontStyle": {
                    g0 = c.d(g0).setItalic("italic".equalsIgnoreCase(s));
                    break;
                }
                case "fontWeight": {
                    g0 = c.d(g0).setBold("bold".equalsIgnoreCase(s));
                    break;
                }
                case "id": {
                    if("style".equals(xmlPullParser0.getName())) {
                        g0 = c.d(g0).setId(s);
                    }
                    break;
                }
                case "textAlign": {
                    String s2 = Y.toLowerInvariant(s);
                    s2.getClass();
                    switch(s2) {
                        case "center": {
                            g0 = c.d(g0).setTextAlign(Layout.Alignment.ALIGN_CENTER);
                            break;
                        }
                        case "end": {
                            g0 = c.d(g0).setTextAlign(Layout.Alignment.ALIGN_OPPOSITE);
                            break;
                        }
                        case "left": {
                            g0 = c.d(g0).setTextAlign(Layout.Alignment.ALIGN_NORMAL);
                            break;
                        }
                        case "right": {
                            g0 = c.d(g0).setTextAlign(Layout.Alignment.ALIGN_OPPOSITE);
                            break;
                        }
                        case "start": {
                            g0 = c.d(g0).setTextAlign(Layout.Alignment.ALIGN_NORMAL);
                        }
                    }
                    break;
                }
                case "textDecoration": {
                    String s3 = Y.toLowerInvariant(s);
                    s3.getClass();
                    switch(s3) {
                        case "linethrough": {
                            g0 = c.d(g0).setLinethrough(true);
                            break;
                        }
                        case "nolinethrough": {
                            g0 = c.d(g0).setLinethrough(false);
                            break;
                        }
                        case "nounderline": {
                            g0 = c.d(g0).setUnderline(false);
                            break;
                        }
                        case "underline": {
                            g0 = c.d(g0).setUnderline(true);
                        }
                    }
                }
            }
            ++v1;
        }
        return g0;
    }

    public static long l(String s, f f0) {
        Matcher matcher0 = c.p.matcher(s);
        if(matcher0.matches()) {
            double f1 = ((double)(Long.parseLong(matcher0.group(1)) * 3600L)) + ((double)(Long.parseLong(matcher0.group(2)) * 60L)) + ((double)Long.parseLong(matcher0.group(3)));
            String s1 = matcher0.group(4);
            double f2 = 0.0;
            double f3 = s1 == null ? 0.0 : Double.parseDouble(s1);
            String s2 = matcher0.group(5);
            double f4 = s2 == null ? 0.0 : ((double)(((float)Long.parseLong(s2)) / f0.a));
            String s3 = matcher0.group(6);
            if(s3 != null) {
                f2 = ((double)Long.parseLong(s3)) / ((double)f0.b) / ((double)f0.a);
            }
            return (long)((f1 + f3 + f4 + f2) * 1000000.0);
        }
        Matcher matcher1 = c.q.matcher(s);
        if(matcher1.matches()) {
            double f5 = Double.parseDouble(matcher1.group(1));
            String s4 = matcher1.group(2);
            s4.getClass();
            switch(s4) {
                case "f": {
                    return (long)(f5 / ((double)f0.a) * 1000000.0);
                }
                case "h": {
                    return (long)(f5 * 3600000000.0);
                }
                case "m": {
                    return (long)(f5 * 60000000.0);
                }
                case "ms": {
                    return (long)(f5 / 1000.0 * 1000000.0);
                }
                case "t": {
                    return (long)(f5 / ((double)f0.c) * 1000000.0);
                }
                default: {
                    return (long)(f5 * 1000000.0);
                }
            }
        }
        throw new SubtitleDecoderException("Malformed time expression: " + s);
    }

    public static b m(XmlPullParser xmlPullParser0) {
        String s = Z.getAttributeValue(xmlPullParser0, "extent");
        if(s == null) {
            return null;
        }
        Matcher matcher0 = c.t.matcher(s);
        if(!matcher0.matches()) {
            v.w("TtmlDecoder", "Ignoring non-pixel tts extent: " + s);
            return null;
        }
        try {
            return new b(Integer.parseInt(matcher0.group(1)), Integer.parseInt(matcher0.group(2)));
        }
        catch(NumberFormatException unused_ex) {
            v.w("TtmlDecoder", "Ignoring malformed tts extent: " + s);
            return null;
        }
    }
}


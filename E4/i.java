package e4;

import android.text.Layout.Alignment;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan.Standard;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import j4.E;
import j4.Y;
import j4.a;
import j4.v;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class i {
    public static final Pattern CUE_HEADER_PATTERN;
    public final StringBuilder a;
    public static final Pattern b;

    static {
        i.CUE_HEADER_PATTERN = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");
        i.b = Pattern.compile("(\\S+?):(\\S+)");
    }

    public i() {
        super();
        this.a = new StringBuilder();
    }

    public static void a(String s, g g0, SpannableStringBuilder spannableStringBuilder0, List list0, ArrayList arrayList0) {
        int v = g0.position;
        int v1 = spannableStringBuilder0.length();
        g0.name.getClass();
        switch(g0.name) {
            case "": {
                break;
            }
            case "b": {
                spannableStringBuilder0.setSpan(new StyleSpan(1), v, v1, 33);
                break;
            }
            case "c": {
                break;
            }
            case "i": {
                spannableStringBuilder0.setSpan(new StyleSpan(2), v, v1, 33);
                break;
            }
            case "lang": 
            case "v": {
                break;
            }
            case "u": {
                spannableStringBuilder0.setSpan(new UnderlineSpan(), v, v1, 33);
                break;
            }
            default: {
                return;
            }
        }
        arrayList0.clear();
        int v2 = list0.size();
        for(int v3 = 0; v3 < v2; ++v3) {
            d d0 = (d)list0.get(v3);
            int v4 = d0.getSpecificityScore(s, g0.name, g0.classes, g0.voice);
            if(v4 > 0) {
                arrayList0.add(new h(v4, d0));
            }
        }
        Collections.sort(arrayList0);
        int v5 = arrayList0.size();
        for(int v6 = 0; v6 < v5; ++v6) {
            d d1 = ((h)arrayList0.get(v6)).style;
            if(d1 != null) {
                if(d1.getStyle() != -1) {
                    spannableStringBuilder0.setSpan(new StyleSpan(d1.getStyle()), v, v1, 33);
                }
                if(d1.isLinethrough()) {
                    spannableStringBuilder0.setSpan(new StrikethroughSpan(), v, v1, 33);
                }
                if(d1.isUnderline()) {
                    spannableStringBuilder0.setSpan(new UnderlineSpan(), v, v1, 33);
                }
                if(d1.hasFontColor()) {
                    spannableStringBuilder0.setSpan(new ForegroundColorSpan(d1.getFontColor()), v, v1, 33);
                }
                if(d1.hasBackgroundColor()) {
                    spannableStringBuilder0.setSpan(new BackgroundColorSpan(d1.getBackgroundColor()), v, v1, 33);
                }
                if(d1.getFontFamily() != null) {
                    spannableStringBuilder0.setSpan(new TypefaceSpan(d1.getFontFamily()), v, v1, 33);
                }
                Layout.Alignment layout$Alignment0 = d1.getTextAlign();
                if(layout$Alignment0 != null) {
                    spannableStringBuilder0.setSpan(new AlignmentSpan.Standard(layout$Alignment0), v, v1, 33);
                }
                switch(d1.getFontSizeUnit()) {
                    case 1: {
                        spannableStringBuilder0.setSpan(new AbsoluteSizeSpan(((int)d1.getFontSize()), true), v, v1, 33);
                        break;
                    }
                    case 2: {
                        spannableStringBuilder0.setSpan(new RelativeSizeSpan(d1.getFontSize()), v, v1, 33);
                        break;
                    }
                    case 3: {
                        spannableStringBuilder0.setSpan(new RelativeSizeSpan(d1.getFontSize() / 100.0f), v, v1, 33);
                    }
                }
            }
        }
    }

    public static boolean b(String s, Matcher matcher0, E e0, e e1, StringBuilder stringBuilder0, List list0) {
        try {
            e1.setStartTime(k.parseTimestampUs(matcher0.group(1))).setEndTime(k.parseTimestampUs(matcher0.group(2)));
        }
        catch(NumberFormatException unused_ex) {
            v.w("WebvttCueParser", "Skipping cue with bad header: " + matcher0.group());
            return false;
        }
        i.c(matcher0.group(3), e1);
        stringBuilder0.setLength(0);
        for(String s1 = e0.readLine(); !TextUtils.isEmpty(s1); s1 = e0.readLine()) {
            if(stringBuilder0.length() > 0) {
                stringBuilder0.append("\n");
            }
            stringBuilder0.append(s1.trim());
        }
        i.d(s, stringBuilder0.toString(), e1, list0);
        return true;
    }

    public static void c(String s, e e0) {
        int v4;
        int v1;
        int v2;
        Matcher matcher0 = i.b.matcher(s);
        while(matcher0.find()) {
            String s1 = matcher0.group(1);
            String s2 = matcher0.group(2);
            try {
                if(!"line".equals(s1)) {
                    if("align".equals(s1)) {
                        s2.getClass();
                        switch(s2) {
                            case "center": {
                                v2 = 2;
                                break;
                            }
                            case "end": {
                                v2 = 3;
                                break;
                            }
                            case "left": {
                                v2 = 4;
                                break;
                            }
                            case "middle": {
                                v2 = 2;
                                break;
                            }
                            case "right": {
                                v2 = 5;
                                break;
                            }
                            case "start": {
                                v2 = 1;
                                break;
                            }
                            default: {
                                v.w("WebvttCueParser", "Invalid alignment value: " + s2);
                                v2 = 2;
                                break;
                            }
                        }
                        e0.setTextAlignment(v2);
                    }
                    else if("position".equals(s1)) {
                        int v = s2.indexOf(44);
                        if(v != -1) {
                            String s3 = s2.substring(v + 1);
                            s3.getClass();
                            switch(s3) {
                                case "center": 
                                case "middle": {
                                    v1 = 1;
                                    break;
                                }
                                case "end": {
                                    v1 = 2;
                                    break;
                                }
                                case "start": {
                                    v1 = 0;
                                    break;
                                }
                                default: {
                                    v.w("WebvttCueParser", "Invalid anchor value: " + s3);
                                    v1 = 0x80000000;
                                }
                            }
                            e0.setPositionAnchor(v1);
                            s2 = s2.substring(0, v);
                        }
                        e0.setPosition(k.parsePercentage(s2));
                    }
                    else if("size".equals(s1)) {
                        e0.setWidth(k.parsePercentage(s2));
                    }
                    else {
                        v.w("WebvttCueParser", "Unknown cue setting " + s1 + ":" + s2);
                    }
                    continue;
                }
                int v3 = s2.indexOf(44);
                if(v3 != -1) {
                    String s4 = s2.substring(v3 + 1);
                    s4.getClass();
                    switch(s4) {
                        case "center": 
                        case "middle": {
                            v4 = 1;
                            break;
                        }
                        case "end": {
                            v4 = 2;
                            break;
                        }
                        case "start": {
                            v4 = 0;
                            break;
                        }
                        default: {
                            v.w("WebvttCueParser", "Invalid anchor value: " + s4);
                            v4 = 0x80000000;
                        }
                    }
                    e0.setLineAnchor(v4);
                    s2 = s2.substring(0, v3);
                }
                if(!s2.endsWith("%")) {
                    int v5 = Integer.parseInt(s2);
                    if(v5 < 0) {
                        --v5;
                    }
                    e0.setLine(((float)v5)).setLineType(1);
                    continue;
                }
                e0.setLine(k.parsePercentage(s2)).setLineType(0);
            }
            catch(NumberFormatException unused_ex) {
                v.w("WebvttCueParser", "Skipping bad cue setting: " + matcher0.group());
            }
        }
    }

    public static void d(String s, String s1, e e0, List list0) {
        SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder();
        ArrayDeque arrayDeque0 = new ArrayDeque();
        ArrayList arrayList0 = new ArrayList();
        int v = 0;
        while(v < s1.length()) {
            int v1 = s1.charAt(v);
        alab1:
            switch(v1) {
                case 38: {
                    ++v;
                    int v2 = s1.indexOf(59, v);
                    int v3 = s1.indexOf(0x20, v);
                    if(v2 == -1) {
                        v2 = v3;
                    }
                    else if(v3 != -1) {
                        v2 = Math.min(v2, v3);
                    }
                    if(v2 == -1) {
                        spannableStringBuilder0.append('&');
                        break;
                    }
                    else {
                        String s2 = s1.substring(v, v2);
                        s2.getClass();
                        switch(s2) {
                            case "amp": {
                                spannableStringBuilder0.append('&');
                                break;
                            }
                            case "gt": {
                                spannableStringBuilder0.append('>');
                                break;
                            }
                            case "lt": {
                                spannableStringBuilder0.append('<');
                                break;
                            }
                            case "nbsp": {
                                spannableStringBuilder0.append(' ');
                                break;
                            }
                            default: {
                                v.w("WebvttCueParser", "ignoring unsupported entity: \'&" + s2 + ";\'");
                            }
                        }
                        if(v2 == v3) {
                            spannableStringBuilder0.append(" ");
                        }
                        v = v2 + 1;
                        continue;
                    }
                    goto label_37;
                }
                case 60: {
                label_37:
                    if(v + 1 < s1.length()) {
                        boolean z = s1.charAt(v + 1) == 0x2F;
                        int v4 = s1.indexOf(62, v + 1);
                        int v5 = v4 == -1 ? s1.length() : v4 + 1;
                        int v6 = v5 - 2;
                        boolean z1 = s1.charAt(v6) == 0x2F;
                        if(!z1) {
                            v6 = v5 - 1;
                        }
                        String s3 = s1.substring(v + (z ? 2 : 1), v6);
                        if(!s3.trim().isEmpty()) {
                            String s4 = s3.trim();
                            a.checkArgument(!s4.isEmpty());
                            String s5 = Y.splitAtFirst(s4, "[ \\.]")[0];
                            s5.getClass();
                            switch(s5) {
                                case "b": 
                                case "c": 
                                case "i": 
                                case "lang": 
                                case "u": 
                                case "v": {
                                    if(z) {
                                        while(!arrayDeque0.isEmpty()) {
                                            g g0 = (g)arrayDeque0.pop();
                                            i.a(s, g0, spannableStringBuilder0, list0, arrayList0);
                                            if(g0.name.equals(s5)) {
                                                break;
                                            }
                                        }
                                    }
                                    else if(!z1) {
                                        arrayDeque0.push(g.buildStartTag(s3, spannableStringBuilder0.length()));
                                    }
                                    v = v5;
                                    break alab1;
                                }
                            }
                        }
                        v = v5;
                    }
                    else {
                        ++v;
                    }
                    break;
                }
                default: {
                    spannableStringBuilder0.append(((char)v1));
                    ++v;
                }
            }
        }
        while(!arrayDeque0.isEmpty()) {
            i.a(s, ((g)arrayDeque0.pop()), spannableStringBuilder0, list0, arrayList0);
        }
        i.a(s, g.buildWholeCueVirtualTag(), spannableStringBuilder0, list0, arrayList0);
        e0.setText(spannableStringBuilder0);
    }

    public boolean parseCue(E e0, e e1, List list0) {
        String s = e0.readLine();
        if(s == null) {
            return false;
        }
        Pattern pattern0 = i.CUE_HEADER_PATTERN;
        Matcher matcher0 = pattern0.matcher(s);
        if(matcher0.matches()) {
            return i.b(null, matcher0, e0, e1, this.a, list0);
        }
        String s1 = e0.readLine();
        if(s1 == null) {
            return false;
        }
        Matcher matcher1 = pattern0.matcher(s1);
        return matcher1.matches() ? i.b(s.trim(), matcher1, e0, e1, this.a, list0) : false;
    }
}


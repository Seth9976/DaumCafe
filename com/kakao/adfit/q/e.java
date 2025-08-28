package com.kakao.adfit.q;

import com.kakao.adfit.common.volley.a.a;
import com.kakao.adfit.common.volley.h;
import com.kakao.adfit.p.b;
import com.kakao.adfit.p.d;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.TreeSet;

public abstract class e {
    public static a a(d d0) {
        long v8;
        long v4;
        long v3;
        boolean z;
        long v = System.currentTimeMillis();
        Map map0 = d0.c;
        if(map0 == null) {
            return null;
        }
        String s = (String)map0.get("Date");
        long v1 = s == null ? 0L : e.b(s);
        String s1 = (String)map0.get("Cache-Control");
        int v2 = 0;
        if(s1 == null) {
            z = false;
            v3 = 0L;
            v4 = 0L;
        }
        else {
            String[] arr_s = s1.split(",", 0);
            z = false;
            v3 = 0L;
            v4 = 0L;
            while(v2 < arr_s.length) {
                String s2 = arr_s[v2].trim();
                if(!s2.equals("no-cache") && !s2.equals("no-store")) {
                    if(s2.startsWith("max-age=")) {
                        try {
                            v3 = Long.parseLong(s2.substring(8));
                            ++v2;
                            continue;
                        label_19:
                            if(s2.startsWith("stale-while-revalidate=")) {
                                v4 = Long.parseLong(s2.substring(23));
                            }
                            else if(s2.equals("must-revalidate") || s2.equals("proxy-revalidate")) {
                                z = true;
                            }
                        }
                        catch(Exception unused_ex) {
                        }
                    }
                    else {
                        goto label_19;
                    }
                    ++v2;
                    continue;
                }
                return null;
            }
            v2 = 1;
        }
        String s3 = (String)map0.get("Expires");
        long v5 = s3 == null ? 0L : e.b(s3);
        String s4 = (String)map0.get("Last-Modified");
        long v6 = s4 == null ? 0L : e.b(s4);
        long v7 = 0L;
        String s5 = (String)map0.get("ETag");
        if(v2 != 0) {
            v8 = v + v3 * 1000L;
            if(z) {
                v7 = v8;
            }
            else {
                v7 = v8;
                v8 = v4 * 1000L + v8;
            }
        }
        else if(v1 <= 0L || v5 < v1) {
            v8 = 0L;
        }
        else {
            v8 = v + (v5 - v1);
            v7 = v8;
        }
        a a$a0 = new a();
        a$a0.a = d0.b;
        a$a0.b = s5;
        a$a0.f = v7;
        a$a0.e = v8;
        a$a0.c = v1;
        a$a0.d = v6;
        a$a0.g = map0;
        a$a0.h = d0.d;
        return a$a0;
    }

    public static String a(long v) {
        return e.a("EEE, dd MMM yyyy HH:mm:ss \'GMT\'").format(new Date(v));
    }

    public static String a(Map map0) {
        return e.a(map0, "UTF-8");
    }

    public static String a(Map map0, String s) {
        if(map0 == null) {
            return s;
        }
        String s1 = (String)map0.get("Content-Type");
        if(s1 != null) {
            String[] arr_s = s1.split(";", 0);
            for(int v = 1; v < arr_s.length; ++v) {
                String[] arr_s1 = arr_s[v].trim().split("=", 0);
                if(arr_s1.length == 2 && arr_s1[0].equals("charset")) {
                    return arr_s1[1];
                }
            }
        }
        return s;
    }

    private static SimpleDateFormat a(String s) {
        SimpleDateFormat simpleDateFormat0 = new SimpleDateFormat(s, Locale.US);
        simpleDateFormat0.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat0;
    }

    public static List a(List list0, a a$a0) {
        TreeSet treeSet0 = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        if(!list0.isEmpty()) {
            for(Object object0: list0) {
                treeSet0.add(((b)object0).a());
            }
        }
        List list1 = new ArrayList(list0);
        List list2 = a$a0.h;
        if(list2 != null) {
            if(!list2.isEmpty()) {
                for(Object object1: a$a0.h) {
                    b b0 = (b)object1;
                    if(!treeSet0.contains(b0.a())) {
                        ((ArrayList)list1).add(b0);
                    }
                }
                return list1;
            }
        }
        else if(!a$a0.g.isEmpty()) {
            for(Object object2: a$a0.g.entrySet()) {
                Map.Entry map$Entry0 = (Map.Entry)object2;
                if(!treeSet0.contains(map$Entry0.getKey())) {
                    ((ArrayList)list1).add(new b(((String)map$Entry0.getKey()), ((String)map$Entry0.getValue())));
                }
            }
        }
        return list1;
    }

    public static Map a(a a$a0) {
        Map map0 = new HashMap();
        if(a$a0 == null) {
            return map0;
        }
        String s = a$a0.b;
        if(s != null) {
            ((HashMap)map0).put("If-None-Match", s);
        }
        long v = a$a0.d;
        if(v > 0L) {
            ((HashMap)map0).put("If-Modified-Since", e.a(v));
        }
        return map0;
    }

    public static Map a(List list0) {
        Map map0 = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for(Object object0: list0) {
            ((TreeMap)map0).put(((b)object0).a(), ((b)object0).b());
        }
        return map0;
    }

    public static long b(String s) {
        try {
            return e.a("EEE, dd MMM yyyy HH:mm:ss zzz").parse(s).getTime();
        }
        catch(ParseException parseException0) {
            if(!"0".equals(s) && !"-1".equals(s)) {
                h.a(parseException0, "Unable to parse dateStr: %s, falling back to 0", new Object[]{s});
                return 0L;
            }
            h.d("Unable to parse dateStr: %s, falling back to 0", new Object[]{s});
            return 0L;
        }
    }

    public static List b(Map map0) {
        List list0 = new ArrayList(map0.size());
        for(Object object0: map0.entrySet()) {
            ((ArrayList)list0).add(new b(((String)((Map.Entry)object0).getKey()), ((String)((Map.Entry)object0).getValue())));
        }
        return list0;
    }
}


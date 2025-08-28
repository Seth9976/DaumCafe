package com.kakao.adfit.q;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.compose.animation.j0;
import com.kakao.adfit.common.volley.a;
import com.kakao.adfit.common.volley.h;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;

public class d implements a {
    static class com.kakao.adfit.q.d.a {
        long a;
        final String b;
        final String c;
        final long d;
        final long e;
        final long f;
        final long g;
        final List h;

        public com.kakao.adfit.q.d.a(String s, com.kakao.adfit.common.volley.a.a a$a0) {
            this(s, a$a0.b, a$a0.c, a$a0.d, a$a0.e, a$a0.f, com.kakao.adfit.q.d.a.a(a$a0));
        }

        private com.kakao.adfit.q.d.a(String s, String s1, long v, long v1, long v2, long v3, List list0) {
            super();
            this.b = s;
            if("".equals(s1)) {
                s1 = null;
            }
            this.c = s1;
            this.d = v;
            this.e = v1;
            this.f = v2;
            this.g = v3;
            this.h = list0;
        }

        public static com.kakao.adfit.q.d.a a(b d$b0) {
            if(d.b(d$b0) != 0x20150306) {
                throw new IOException();
            }
            return new com.kakao.adfit.q.d.a(d.b(d$b0), d.b(d$b0), d.c(d$b0), d.c(d$b0), d.c(d$b0), d.c(d$b0), d.a(d$b0));
        }

        private static List a(com.kakao.adfit.common.volley.a.a a$a0) {
            List list0 = a$a0.h;
            return list0 == null ? e.b(a$a0.g) : list0;
        }

        public com.kakao.adfit.common.volley.a.a a(byte[] arr_b) {
            com.kakao.adfit.common.volley.a.a a$a0 = new com.kakao.adfit.common.volley.a.a();
            a$a0.a = arr_b;
            a$a0.b = this.c;
            a$a0.c = this.d;
            a$a0.d = this.e;
            a$a0.e = this.f;
            a$a0.f = this.g;
            a$a0.g = e.a(this.h);
            a$a0.h = Collections.unmodifiableList(this.h);
            return a$a0;
        }

        public boolean a(OutputStream outputStream0) {
            try {
                d.a(outputStream0, 0x20150306);
                d.a(outputStream0, this.b);
                d.a(outputStream0, (this.c == null ? "" : this.c));
                d.a(outputStream0, this.d);
                d.a(outputStream0, this.e);
                d.a(outputStream0, this.f);
                d.a(outputStream0, this.g);
                d.a(this.h, outputStream0);
                outputStream0.flush();
                return true;
            }
            catch(IOException iOException0) {
            }
            h.b("%s", new Object[]{iOException0.toString()});
            return false;
        }
    }

    static class b extends FilterInputStream {
        private final long a;
        private long b;

        public b(InputStream inputStream0, long v) {
            super(inputStream0);
            this.a = v;
        }

        public long a() {
            return this.a - this.b;
        }

        @Override
        public int read() {
            int v = super.read();
            if(v != -1) {
                ++this.b;
            }
            return v;
        }

        @Override
        public int read(byte[] arr_b, int v, int v1) {
            int v2 = super.read(arr_b, v, v1);
            if(v2 != -1) {
                this.b += (long)v2;
            }
            return v2;
        }
    }

    public interface c {
        File get();
    }

    private final Map a;
    private long b;
    private final c c;
    private final int d;

    public d(c d$c0) {
        this(d$c0, 0x500000);
    }

    public d(c d$c0, int v) {
        super();
        this.a = new LinkedHashMap(16, 0.75f, true);
        this.b = 0L;
        this.c = d$c0;
        this.d = v;
    }

    private static int a(InputStream inputStream0) {
        int v = inputStream0.read();
        if(v == -1) {
            throw new EOFException();
        }
        return v;
    }

    public static List a(b d$b0) {
        int v = d.b(d$b0);
        if(v < 0) {
            throw new IOException("readHeaderList size=" + v);
        }
        List list0 = v == 0 ? Collections.emptyList() : new ArrayList();
        for(int v1 = 0; v1 < v; ++v1) {
            list0.add(new com.kakao.adfit.p.b(d.b(d$b0).intern(), d.b(d$b0).intern()));
        }
        return list0;
    }

    public static void a(OutputStream outputStream0, int v) {
        outputStream0.write(v & 0xFF);
        outputStream0.write(v >> 8 & 0xFF);
        outputStream0.write(v >> 16 & 0xFF);
        outputStream0.write(v >> 24 & 0xFF);
    }

    public static void a(OutputStream outputStream0, long v) {
        outputStream0.write(((int)(((byte)(((int)v))))));
        outputStream0.write(((int)(((byte)(((int)(v >>> 8)))))));
        outputStream0.write(((int)(((byte)(((int)(v >>> 16)))))));
        outputStream0.write(((int)(((byte)(((int)(v >>> 24)))))));
        outputStream0.write(((int)(((byte)(((int)(v >>> 0x20)))))));
        outputStream0.write(((int)(((byte)(((int)(v >>> 40)))))));
        outputStream0.write(((int)(((byte)(((int)(v >>> 0x30)))))));
        outputStream0.write(((int)(((byte)(((int)(v >>> 56)))))));
    }

    public static void a(OutputStream outputStream0, String s) {
        byte[] arr_b = s.getBytes("UTF-8");
        d.a(outputStream0, ((long)arr_b.length));
        outputStream0.write(arr_b, 0, arr_b.length);
    }

    private void a(String s, com.kakao.adfit.q.d.a d$a0) {
        if(this.a.containsKey(s)) {
            com.kakao.adfit.q.d.a d$a1 = (com.kakao.adfit.q.d.a)this.a.get(s);
            this.b = d$a0.a - d$a1.a + this.b;
        }
        else {
            this.b += d$a0.a;
        }
        this.a.put(s, d$a0);
    }

    public static void a(List list0, OutputStream outputStream0) {
        if(list0 != null) {
            d.a(outputStream0, list0.size());
            for(Object object0: list0) {
                d.a(outputStream0, ((com.kakao.adfit.p.b)object0).a());
                d.a(outputStream0, ((com.kakao.adfit.p.b)object0).b());
            }
            return;
        }
        d.a(outputStream0, 0);
    }

    public static byte[] a(b d$b0, long v) {
        long v1 = d$b0.a();
        if(v < 0L || v > v1 || ((long)(((int)v))) != v) {
            throw new IOException("streamToBytes length=" + v + ", maxLength=" + v1);
        }
        byte[] arr_b = new byte[((int)v)];
        new DataInputStream(d$b0).readFully(arr_b);
        return arr_b;
    }

    @Override  // com.kakao.adfit.common.volley.a
    public com.kakao.adfit.common.volley.a.a a(String s) {
        com.kakao.adfit.common.volley.a.a a$a0;
        b d$b0;
        File file0;
        com.kakao.adfit.q.d.a d$a0;
        __monitor_enter(this);
        try {
            d$a0 = (com.kakao.adfit.q.d.a)this.a.get(s);
            if(d$a0 != null) {
                file0 = this.b(s);
                try {
                    d$b0 = new b(new BufferedInputStream(this.a(file0)), file0.length());
                    goto label_5;
                }
                catch(IOException iOException0) {
                    goto label_20;
                }
            }
            goto label_29;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        try {
        label_5:
            com.kakao.adfit.q.d.a d$a1 = com.kakao.adfit.q.d.a.a(d$b0);
            if(!TextUtils.equals(s, d$a1.b)) {
                h.b("%s: key=%s, found=%s", new Object[]{file0.getAbsolutePath(), s, d$a1.b});
                this.e(s);
                goto label_9;
            }
            a$a0 = d$a0.a(d.a(d$b0, d$b0.a()));
            goto label_17;
        }
        catch(Throwable throwable1) {
            goto label_15;
        }
        try {
        label_9:
            d$b0.close();
        }
        catch(IOException iOException0) {
            goto label_20;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return null;
        try {
            a$a0 = d$a0.a(d.a(d$b0, d$b0.a()));
            goto label_17;
        }
        catch(Throwable throwable1) {
            try {
                try {
                label_15:
                    d$b0.close();
                    throw throwable1;
                label_17:
                    d$b0.close();
                    goto label_27;
                }
                catch(IOException iOException0) {
                }
            label_20:
                h.b("%s: %s", new Object[]{file0.getAbsolutePath(), iOException0.toString()});
                this.d(s);
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
        }
        __monitor_exit(this);
        return null;
    label_27:
        __monitor_exit(this);
        return a$a0;
    label_29:
        __monitor_exit(this);
        return null;
    }

    public InputStream a(File file0) {
        return new FileInputStream(file0);
    }

    @Override  // com.kakao.adfit.common.volley.a
    public void a() {
        b d$b0;
        long v1;
        File file1;
        int v;
        File file0;
        __monitor_enter(this);
        try {
            file0 = this.c.get();
            if(!file0.exists()) {
                if(!file0.mkdirs()) {
                    h.c("Unable to create cache dir %s", new Object[]{file0.getAbsolutePath()});
                }
                goto label_5;
            }
            goto label_7;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_5:
        __monitor_exit(this);
        return;
        try {
        label_7:
            File[] arr_file = file0.listFiles();
            if(arr_file != null) {
                v = 0;
                while(true) {
                label_10:
                    if(v >= arr_file.length) {
                        goto label_30;
                    }
                    file1 = arr_file[v];
                    try {
                        v1 = file1.length();
                        d$b0 = new b(new BufferedInputStream(this.a(file1)), v1);
                        goto label_14;
                    }
                    catch(IOException unused_ex) {
                        goto label_23;
                    }
                }
            }
            goto label_32;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        try {
        label_14:
            com.kakao.adfit.q.d.a d$a0 = com.kakao.adfit.q.d.a.a(d$b0);
            d$a0.a = v1;
            this.a(d$a0.b, d$a0);
            goto label_21;
        }
        catch(Throwable throwable1) {
            try {
                try {
                    d$b0.close();
                    throw throwable1;
                label_21:
                    d$b0.close();
                }
                catch(IOException unused_ex) {
                label_23:
                    file1.delete();
                }
                ++v;
                goto label_10;
            }
            catch(Throwable throwable0) {
            }
        }
        __monitor_exit(this);
        throw throwable0;
    label_30:
        __monitor_exit(this);
        return;
    label_32:
        __monitor_exit(this);
    }

    @Override  // com.kakao.adfit.common.volley.a
    public void a(String s, com.kakao.adfit.common.volley.a.a a$a0) {
        __monitor_enter(this);
        try {
            byte[] arr_b = a$a0.a;
            int v = this.d;
            if(this.b + ((long)arr_b.length) > ((long)v)) {
                goto label_4;
            }
            goto label_7;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_4:
        if(((float)arr_b.length) > ((float)v) * 0.9f) {
            __monitor_exit(this);
            return;
        }
        try {
        label_7:
            File file0 = this.b(s);
            try {
                BufferedOutputStream bufferedOutputStream0 = new BufferedOutputStream(this.b(file0));
                com.kakao.adfit.q.d.a d$a0 = new com.kakao.adfit.q.d.a(s, a$a0);
                if(d$a0.a(bufferedOutputStream0)) {
                    bufferedOutputStream0.write(a$a0.a);
                    bufferedOutputStream0.close();
                    d$a0.a = file0.length();
                    this.a(s, d$a0);
                    this.c();
                }
                else {
                    bufferedOutputStream0.close();
                    h.b("Failed to write header for %s", new Object[]{file0.getAbsolutePath()});
                    goto label_19;
                }
                goto label_26;
            }
            catch(IOException unused_ex) {
            }
        label_19:
            if(!file0.delete()) {
                h.b("Could not clean up file %s", new Object[]{file0.getAbsolutePath()});
            }
            this.b();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_26:
        __monitor_exit(this);
    }

    @Override  // com.kakao.adfit.common.volley.a
    public void a(String s, boolean z) {
        __monitor_enter(this);
        try {
            com.kakao.adfit.common.volley.a.a a$a0 = this.a(s);
            if(a$a0 != null) {
                a$a0.f = 0L;
                if(z) {
                    a$a0.e = 0L;
                }
                this.a(s, a$a0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public static int b(InputStream inputStream0) {
        int v = d.a(inputStream0);
        int v1 = d.a(inputStream0);
        int v2 = d.a(inputStream0);
        return d.a(inputStream0) << 24 | (v | v1 << 8 | v2 << 16);
    }

    public static String b(b d$b0) {
        return new String(d.a(d$b0, d.c(d$b0)), "UTF-8");
    }

    private void b() {
        if(!this.c.get().exists()) {
            h.b("Re-initializing cache after external clearing.", new Object[0]);
            this.a.clear();
            this.b = 0L;
            this.a();
        }
    }

    public File b(String s) {
        return new File(this.c.get(), this.c(s));
    }

    public OutputStream b(File file0) {
        return new FileOutputStream(file0);
    }

    public static long c(InputStream inputStream0) {
        return ((long)d.a(inputStream0)) & 0xFFL | (((long)d.a(inputStream0)) & 0xFFL) << 8 | (((long)d.a(inputStream0)) & 0xFFL) << 16 | (((long)d.a(inputStream0)) & 0xFFL) << 24 | (((long)d.a(inputStream0)) & 0xFFL) << 0x20 | (((long)d.a(inputStream0)) & 0xFFL) << 40 | (((long)d.a(inputStream0)) & 0xFFL) << 0x30 | (0xFFL & ((long)d.a(inputStream0))) << 56;
    }

    private String c(String s) {
        int v = s.length();
        StringBuilder stringBuilder0 = j0.s(String.valueOf(s.substring(0, v / 2).hashCode()));
        stringBuilder0.append(String.valueOf(s.substring(v / 2).hashCode()));
        return stringBuilder0.toString();
    }

    private void c() {
        int v = 0;
        if(this.b < ((long)this.d)) {
            return;
        }
        if(h.b) {
            h.d("Pruning old cache entries.", new Object[0]);
        }
        long v1 = this.b;
        long v2 = SystemClock.elapsedRealtime();
        Iterator iterator0 = this.a.entrySet().iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            com.kakao.adfit.q.d.a d$a0 = (com.kakao.adfit.q.d.a)((Map.Entry)object0).getValue();
            if(this.b(d$a0.b).delete()) {
                this.b -= d$a0.a;
            }
            else {
                String s = this.c(d$a0.b);
                h.b("Could not delete cache entry for key=%s, filename=%s", new Object[]{d$a0.b, s});
            }
            iterator0.remove();
            ++v;
            if(((float)this.b) < ((float)this.d) * 0.9f) {
                break;
            }
        }
        if(h.b) {
            h.d("pruned %d files, %d bytes, %d ms", new Object[]{v, ((long)(this.b - v1)), ((long)(SystemClock.elapsedRealtime() - v2))});
        }
    }

    public void d(String s) {
        __monitor_enter(this);
        try {
            boolean z = this.b(s).delete();
            this.e(s);
            if(!z) {
                h.b("Could not delete cache entry for key=%s, filename=%s", new Object[]{s, this.c(s)});
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    private void e(String s) {
        com.kakao.adfit.q.d.a d$a0 = (com.kakao.adfit.q.d.a)this.a.remove(s);
        if(d$a0 != null) {
            this.b -= d$a0.a;
        }
    }
}


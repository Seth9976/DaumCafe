package com.kakao.adfit.m;

import com.kakao.adfit.n.c0;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Map.Entry;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.M;
import kotlin.text.T;
import kotlin.text.e;

public final class f implements Closeable {
    public static final class a {
        private a() {
            super();
        }

        public a(s s0) {
            this();
        }

        public final f a(File file0) {
            A.checkNotNullParameter(file0, "directory");
            File file1 = new File(file0, "com.kakao.adfit.sdk.sal.log");
            File file2 = new File(file0, "com.kakao.adfit.sdk.sal.log.bkp");
            if(file2.exists()) {
                if(file1.exists()) {
                    try {
                        file2.delete();
                    }
                    catch(IOException unused_ex) {
                    }
                }
                else if(!file2.renameTo(file1)) {
                    throw new IOException("Failed to restore the backup file.");
                }
            }
            if(file1.exists()) {
                try {
                    f f0 = new f(file0);
                    f0.e();
                    return f0;
                }
                catch(IOException iOException0) {
                    com.kakao.adfit.n.f.b(("Failed to read the log file: " + iOException0));
                    try {
                        file1.delete();
                    }
                    catch(IOException unused_ex) {
                    }
                }
            }
            file0.mkdirs();
            f f1 = new f(file0);
            f1.b();
            return f1;
        }

        public final Charset a() {
            return e.US_ASCII;
        }
    }

    private final File a;
    private final File b;
    private final File c;
    private b d;
    private Writer e;
    private int f;
    public static final a g;

    static {
        f.g = new a(null);
    }

    public f(File file0) {
        A.checkNotNullParameter(file0, "directory");
        super();
        this.a = new File(file0, "com.kakao.adfit.sdk.sal.log");
        this.b = new File(file0, "com.kakao.adfit.sdk.sal.log.tmp");
        this.c = new File(file0, "com.kakao.adfit.sdk.sal.log.bkp");
    }

    public final void a() {
        this.close();
        this.a.delete();
        this.b.delete();
        this.c.delete();
    }

    public final void a(com.kakao.adfit.m.a a0) {
        A.checkNotNullParameter(a0, "action");
        Writer writer0 = this.e;
        if(writer0 == null) {
            throw new IllegalStateException("Log is closed.");
        }
        b b0 = this.d;
        b b1 = null;
        if(b0 == null) {
            A.throwUninitializedPropertyAccessException("log");
            b0 = null;
        }
        if(b0.a().containsKey(a0)) {
            ++this.f;
        }
        b b2 = this.d;
        if(b2 == null) {
            A.throwUninitializedPropertyAccessException("log");
            b2 = null;
        }
        com.kakao.adfit.m.b.b b$b0 = b2.a();
        b b3 = this.d;
        if(b3 == null) {
            A.throwUninitializedPropertyAccessException("log");
        }
        else {
            b1 = b3;
        }
        b$b0.put(a0, ((int)(((Number)b1.a().get(a0)).intValue() + 1)));
        writer0.append(a0.b()).append(' ').append(a0.a()).append(' ').append('1').append('\n');
    }

    private final void b() {
        this.d = b.d.a();
        this.f();
    }

    public final void c() {
        Writer writer0 = this.e;
        if(writer0 == null) {
            throw new IllegalStateException("Log is closed.");
        }
        writer0.flush();
    }

    @Override
    public void close() {
        Writer writer0 = this.e;
        if(writer0 == null) {
            return;
        }
        writer0.close();
        this.e = null;
    }

    public final b d() {
        b b0 = this.d;
        if(b0 == null) {
            A.throwUninitializedPropertyAccessException("log");
            return null;
        }
        return b0;
    }

    private final void e() {
        String s5;
        c0 c00 = new c0(new FileInputStream(this.a), f.g.a());
        try {
            String s = c00.c();
            A.checkNotNullExpressionValue(s, "reader.readLine()");
            String s1 = c00.c();
            A.checkNotNullExpressionValue(s1, "reader.readLine()");
            String s2 = c00.c();
            A.checkNotNullExpressionValue(s2, "reader.readLine()");
            c c0 = c.c.b(s2);
            String s3 = c00.c();
            A.checkNotNullExpressionValue(s3, "reader.readLine()");
            String s4 = c00.c();
            A.checkNotNullExpressionValue(s4, "reader.readLine()");
            if(!A.areEqual("com.kakao.adfit.ads", s) || !A.areEqual("1", s1) || c0 == null || T.isBlank(s3) || !T.isBlank(s4)) {
                throw new IOException("Unexpected header: [" + s + ", " + s1 + ", " + s2 + ", " + s3 + ", " + s4 + ']');
            }
            this.d = b.d.a(c0, s3);
            this.f = 0;
            try {
                while(true) {
                    s5 = c00.c();
                    A.checkNotNullExpressionValue(s5, "reader.readLine()");
                    int v = T.indexOf$default(s5, ' ', 0, false, 6, null);
                    if(v == -1) {
                        throw new IOException("Unexpected line: " + s5);
                    }
                    int v1 = T.indexOf$default(s5, ' ', v + 1, false, 4, null);
                    if(v1 == -1) {
                        throw new IOException("Unexpected line: " + s5);
                    }
                    String s6 = s5.substring(0, v);
                    A.checkNotNullExpressionValue(s6, "this as java.lang.String…ing(startIndex, endIndex)");
                    String s7 = s5.substring(v + 1, v1);
                    A.checkNotNullExpressionValue(s7, "this as java.lang.String…ing(startIndex, endIndex)");
                    String s8 = s5.substring(v1 + 1);
                    A.checkNotNullExpressionValue(s8, "this as java.lang.String).substring(startIndex)");
                    Integer integer0 = M.toIntOrNull(s8);
                    int v2 = integer0 == null ? -1 : ((int)integer0);
                    if(s6.length() == 0 || s7.length() == 0 || v2 <= 0) {
                        break;
                    }
                    com.kakao.adfit.m.a a0 = new com.kakao.adfit.m.a(s6, s7);
                    b b0 = this.d;
                    if(b0 == null) {
                        A.throwUninitializedPropertyAccessException("log");
                        b0 = null;
                    }
                    if(b0.a().containsKey(a0)) {
                        ++this.f;
                    }
                    b b1 = this.d;
                    if(b1 == null) {
                        A.throwUninitializedPropertyAccessException("log");
                        b1 = null;
                    }
                    com.kakao.adfit.m.b.b b$b0 = b1.a();
                    b b2 = this.d;
                    if(b2 == null) {
                        A.throwUninitializedPropertyAccessException("log");
                        b2 = null;
                    }
                    b$b0.put(a0, ((int)(((Number)b2.a().get(a0)).intValue() + v2)));
                }
                throw new IOException("Unexpected line: " + s5);
            label_53:
                Throwable throwable1 = throwable0;
                throw throwable1;
            }
            catch(EOFException unused_ex) {
            }
            boolean z = c00.b();
        }
        catch(Throwable throwable0) {
            goto label_53;
        }
        kotlin.io.c.closeFinally(c00, null);
        if(z) {
            this.f();
            return;
        }
        this.e = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.a, true), f.g.a()));
    }

    public final void f() {
        Writer writer0 = this.e;
        if(writer0 != null) {
            writer0.close();
        }
        BufferedWriter bufferedWriter0 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b), f.g.a()));
        try {
            bufferedWriter0.append("com.kakao.adfit.ads").append('\n');
            bufferedWriter0.append("1").append('\n');
            b b0 = this.d;
            if(b0 == null) {
                A.throwUninitializedPropertyAccessException("log");
                b0 = null;
            }
            bufferedWriter0.append(b0.b().toString()).append('\n');
            b b1 = this.d;
            if(b1 == null) {
                A.throwUninitializedPropertyAccessException("log");
                b1 = null;
            }
            bufferedWriter0.append(b1.c()).append('\n');
            bufferedWriter0.append('\n');
            b b2 = this.d;
            if(b2 == null) {
                A.throwUninitializedPropertyAccessException("log");
                b2 = null;
            }
            Iterator iterator0 = b2.a().entrySet().iterator();
            while(true) {
                if(!iterator0.hasNext()) {
                    goto label_33;
                }
                Object object0 = iterator0.next();
                com.kakao.adfit.m.a a0 = (com.kakao.adfit.m.a)((Map.Entry)object0).getKey();
                int v = ((Number)((Map.Entry)object0).getValue()).intValue();
                bufferedWriter0.append(a0.b()).append(' ').append(a0.a()).append(' ').append(String.valueOf(v)).append('\n');
            }
        }
        catch(Throwable throwable0) {
        }
        try {
            throw throwable0;
        }
        catch(Throwable throwable1) {
            kotlin.io.c.closeFinally(bufferedWriter0, throwable0);
            throw throwable1;
        }
    label_33:
        kotlin.io.c.closeFinally(bufferedWriter0, null);
        if(this.a.exists()) {
            if(this.c.exists() && !this.c.delete()) {
                throw new IOException("Failed to delete the backup log file.");
            }
            if(!this.a.renameTo(this.c)) {
                throw new IOException("Failed to rename the log file to backup log file.");
            }
        }
        if(!this.b.renameTo(this.a)) {
            throw new IOException("Failed to rename the new log file.");
        }
        try {
            this.c.delete();
        }
        catch(IOException unused_ex) {
        }
        this.f = 0;
        this.e = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.a, true), f.g.a()));
    }
}


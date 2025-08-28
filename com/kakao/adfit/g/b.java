package com.kakao.adfit.g;

import android.content.Context;
import com.kakao.adfit.f.h;
import com.kakao.adfit.f.i;
import com.kakao.adfit.k.d;
import com.kakao.adfit.n.f;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;
import kotlin.text.e;

public final class b implements c {
    public static final class a {
        private a() {
            super();
        }

        public a(s s0) {
            this();
        }

        private final boolean a(File file0) {
            try {
                return file0.delete();
            }
            catch(Exception unused_ex) {
                return false;
            }
        }
    }

    public static final class com.kakao.adfit.g.b.b implements V7.a, Iterator {
        private final Iterator a;
        private final d b;
        private h c;
        private boolean d;

        public com.kakao.adfit.g.b.b(Iterator iterator0, d d0) {
            A.checkNotNullParameter(iterator0, "files");
            A.checkNotNullParameter(d0, "serializer");
            super();
            this.a = iterator0;
            this.b = d0;
        }

        private final h a(File file0) {
            h h0;
            BufferedReader bufferedReader0;
            try {
                bufferedReader0 = new BufferedReader(new InputStreamReader(new FileInputStream(file0), e.UTF_8), 0x2000);
            }
            catch(FileNotFoundException unused_ex) {
                f.a(("Event file \'" + file0.getAbsolutePath() + "\' disappeared while converting all cached files to events."));
                return null;
            }
            catch(IOException iOException0) {
                f.b(("Error while reading cached event from file " + file0.getAbsolutePath()), iOException0);
                return null;
            }
            try {
                h0 = this.b.a(bufferedReader0);
                i i0 = h0 == null ? null : h0.g();
                goto label_10;
            }
            catch(Throwable throwable0) {
                try {
                    kotlin.io.c.closeFinally(bufferedReader0, throwable0);
                    throw throwable0;
                label_10:
                    if(i0 == null) {
                        kotlin.io.c.closeFinally(bufferedReader0, null);
                        return null;
                    }
                    kotlin.io.c.closeFinally(bufferedReader0, null);
                    return h0;
                }
                catch(FileNotFoundException unused_ex) {
                }
                catch(IOException iOException0) {
                    f.b(("Error while reading cached event from file " + file0.getAbsolutePath()), iOException0);
                    return null;
                }
            }
            f.a(("Event file \'" + file0.getAbsolutePath() + "\' disappeared while converting all cached files to events."));
            return null;
        }

        public h a() {
            if(this.c == null && !this.hasNext()) {
                throw new NoSuchElementException();
            }
            h h0 = this.c;
            A.checkNotNull(h0);
            this.c = null;
            return h0;
        }

        @Override
        public boolean hasNext() {
            if(this.d) {
                return false;
            }
            if(this.c == null) {
                while(this.a.hasNext()) {
                    Object object0 = this.a.next();
                    h h0 = this.a(((File)object0));
                    if(h0 != null) {
                        this.c = h0;
                        return true;
                    }
                    b.d.a(((File)object0));
                }
                this.d = true;
                return false;
            }
            return true;
        }

        @Override
        public Object next() {
            return this.a();
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private final File a;
    private final int b;
    private final d c;
    public static final a d;

    static {
        b.d = new a(null);
    }

    public b(Context context0, int v, d d0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(d0, "serializer");
        this(new File(context0.getCacheDir(), "com.kakao.adfit.matrix.cache"), v, d0);
    }

    public b(File file0, int v, d d0) {
        A.checkNotNullParameter(file0, "directory");
        A.checkNotNullParameter(d0, "serializer");
        super();
        this.a = file0;
        this.b = v;
        this.c = d0;
    }

    private final File a(String s) {
        return new File(this.a.getAbsolutePath(), s + ".matrix-event");
    }

    public static boolean a(b b0, File file0, int v, Object object0) {
        if((v & 1) != 0) {
            file0 = b0.a;
        }
        return b0.a(file0);
    }

    private final boolean a(File file0) {
        if((file0.exists() && file0.isDirectory() || file0.mkdirs()) && file0.canWrite() && file0.canRead()) {
            return true;
        }
        f.b(("The directory for caching Matrix events is inaccessible: " + file0.getAbsolutePath()));
        return false;
    }

    private static final boolean a(File file0, String s) {
        A.checkNotNullExpressionValue(s, "name");
        return N.endsWith$default(s, ".matrix-event", false, 2, null);
    }

    private final File[] a() {
        if(b.a(this, null, 1, null)) {
            P5.a a0 = new P5.a(4);
            File[] arr_file = this.a.listFiles(a0);
            A.checkNotNullExpressionValue(arr_file, "directory.listFiles { di…e.endsWith(FILE_SUFFIX) }");
            return arr_file;
        }
        return new File[0];
    }

    @Override  // com.kakao.adfit.g.c
    public void a(h h0) {
        A.checkNotNullParameter(h0, "event");
        i i0 = h0.g();
        String s = i0 == null ? null : i0.toString();
        if(s != null && s.length() != 0) {
            File file0 = this.a(s);
            if(!file0.exists()) {
                f.a(("Event was not cached: " + file0.getAbsolutePath()));
                return;
            }
            if(!a.a(b.d, file0)) {
                f.b(("Failed to delete Event: " + file0.getAbsolutePath()));
            }
            return;
        }
        f.b("Event ID is empty");
    }

    private final int b() {
        return this.a().length;
    }

    public static boolean b(File file0, String s) {
        return b.a(file0, s);
    }

    @Override  // com.kakao.adfit.g.c
    public void b(h h0) {
        A.checkNotNullParameter(h0, "event");
        i i0 = h0.g();
        String s = i0 == null ? null : i0.toString();
        if(s != null && s.length() != 0) {
            if(this.b() >= this.b) {
                f.e(("Disk cache full (respecting maxSize). Not storing event: " + s));
                return;
            }
            File file0 = this.a(s);
            if(file0.exists()) {
                f.e(("Not adding Event to offline storage because it already exists: " + file0.getAbsolutePath()));
                return;
            }
            try {
                BufferedWriter bufferedWriter0 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file0), e.UTF_8), 0x2000);
                try {
                    this.c.a(h0, bufferedWriter0);
                }
                catch(Throwable throwable0) {
                    kotlin.io.c.closeFinally(bufferedWriter0, throwable0);
                    throw throwable0;
                }
                kotlin.io.c.closeFinally(bufferedWriter0, null);
            }
            catch(Exception exception0) {
                f.b(("Error writing Event to offline storage: " + s), exception0);
                a.a(b.d, file0);
            }
            return;
        }
        f.b("Event ID is empty");
    }

    @Override
    public Iterator iterator() {
        return new com.kakao.adfit.g.b.b(kotlin.jvm.internal.h.iterator(this.a()), this.c);
    }
}


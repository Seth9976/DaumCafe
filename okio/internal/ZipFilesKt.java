package okio.internal;

import U7.l;
import U7.p;
import java.io.IOException;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.jvm.internal.Ref.LongRef;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.t;
import kotlin.text.T;
import kotlin.text.c;
import okio.N;
import okio.U;
import okio.V;
import okio.m0;
import okio.n;
import okio.u;
import okio.v;
import okio.x;

public abstract class ZipFilesKt {
    public static final int COMPRESSION_METHOD_DEFLATED = 8;
    public static final int COMPRESSION_METHOD_STORED;

    public static final Map a(ArrayList arrayList0) {
        h h1;
        V v0 = U.get$default(V.Companion, "/", false, 1, null);
        Map map0 = G0.mutableMapOf(new Pair[]{t.to(v0, new h(v0, true, null, 0L, 0L, 0L, 0, null, 0L, 508, null))});
        Iterator iterator0 = s0.sortedWith(arrayList0, new i()).iterator();
    label_3:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            h h0 = (h)object0;
            if(((h)map0.put(h0.getCanonicalPath(), h0)) == null) {
                while(true) {
                    V v1 = h0.getCanonicalPath().parent();
                    if(v1 == null) {
                        continue label_3;
                    }
                    h1 = (h)map0.get(v1);
                    if(h1 != null) {
                        break;
                    }
                    h h2 = new h(v1, true, null, 0L, 0L, 0L, 0, null, 0L, 508, null);
                    map0.put(v1, h2);
                    h2.getChildren().add(h0.getCanonicalPath());
                    h0 = h2;
                }
                h1.getChildren().add(h0.getCanonicalPath());
            }
        }
        return map0;
    }

    public static final String b(int v) {
        String s = Integer.toString(v, c.checkRadix(16));
        A.checkNotNullExpressionValue(s, "toString(this, checkRadix(radix))");
        return "0x" + s;
    }

    public static final void c(n n0, int v, p p0) {
        for(long v1 = (long)v; v1 != 0L; v1 = v1 - 4L - v3) {
            if(v1 < 4L) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int v2 = n0.readShortLe() & 0xFFFF;
            long v3 = ((long)n0.readShortLe()) & 0xFFFFL;
            if(v1 - 4L < v3) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            n0.require(v3);
            long v4 = n0.getBuffer().size();
            p0.invoke(v2, v3);
            long v5 = n0.getBuffer().size() + v3 - v4;
            int v6 = Long.compare(v5, 0L);
            if(v6 < 0) {
                throw new IOException("unsupported zip: too many bytes processed for " + v2);
            }
            if(v6 > 0) {
                n0.getBuffer().skip(v5);
            }
        }
    }

    public static final v d(n n0, v v0) {
        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
        ref$ObjectRef0.element = v0 == null ? null : v0.getLastModifiedAtMillis();
        Ref.ObjectRef ref$ObjectRef1 = new Ref.ObjectRef();
        Ref.ObjectRef ref$ObjectRef2 = new Ref.ObjectRef();
        int v1 = n0.readIntLe();
        if(v1 != 0x4034B50) {
            throw new IOException("bad zip: expected " + ZipFilesKt.b(0x4034B50) + " but was " + ZipFilesKt.b(v1));
        }
        n0.skip(2L);
        int v2 = n0.readShortLe();
        if((v2 & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + ZipFilesKt.b(v2 & 0xFFFF));
        }
        n0.skip(18L);
        long v3 = ((long)n0.readShortLe()) & 0xFFFFL;
        int v4 = n0.readShortLe();
        n0.skip(v3);
        if(v0 == null) {
            n0.skip(((long)(v4 & 0xFFFF)));
            return null;
        }
        ZipFilesKt.c(n0, v4 & 0xFFFF, new ZipFilesKt.readOrSkipLocalHeader.1(n0, ref$ObjectRef0, ref$ObjectRef1, ref$ObjectRef2));
        return new v(v0.isRegularFile(), v0.isDirectory(), null, v0.getSize(), ((Long)ref$ObjectRef2.element), ((Long)ref$ObjectRef0.element), ((Long)ref$ObjectRef1.element), null, 0x80, null);
    }

    public static final m0 openZip(V v0, x x0, l l0) {
        m0 m00;
        n n3;
        ArrayList arrayList0;
        e e1;
        n n2;
        n n1;
        String s;
        e e0;
        n n0;
        long v2;
        long v1;
        A.checkNotNullParameter(v0, "zipPath");
        A.checkNotNullParameter(x0, "fileSystem");
        A.checkNotNullParameter(l0, "predicate");
        u u0 = x0.openReadOnly(v0);
        try {
            v1 = u0.size() - 22L;
            v2 = 0L;
            if(v1 < 0L) {
                throw new IOException("not a zip: size=" + u0.size());
            }
            long v3 = Math.max(v1 - 0x10000L, 0L);
            while(true) {
            label_9:
                n0 = N.buffer(u0.source(v1));
                break;
            }
        }
        catch(Throwable throwable0) {
            kotlin.io.c.closeFinally(u0, throwable0);
            throw throwable0;
        }
        try {
            if(n0.readIntLe() == 101010256) {
                int v4 = n0.readShortLe();
                int v5 = n0.readShortLe();
                int v6 = n0.readShortLe();
                if(Long.compare(v6 & 0xFFFF, n0.readShortLe() & 0xFFFF) != 0 || (v4 & 0xFFFF) != 0 || (v5 & 0xFFFF) != 0) {
                    throw new IOException("unsupported zip: spanned");
                }
                n0.skip(4L);
                e0 = new e(((long)(v6 & 0xFFFF)), ((long)n0.readIntLe()) & 0xFFFFFFFFL, n0.readShortLe() & 0xFFFF);
                s = n0.readUtf8(((long)e0.getCommentByteCount()));
                goto label_23;
            }
            goto label_72;
        }
        catch(Throwable throwable1) {
            try {
                n0.close();
                throw throwable1;
            label_23:
                n0.close();
                if(Long.compare(v1 - 20L, 0L) > 0) {
                    n1 = N.buffer(u0.source(v1 - 20L));
                    goto label_26;
                }
                goto label_54;
            }
            catch(Throwable throwable0) {
                kotlin.io.c.closeFinally(u0, throwable0);
                throw throwable0;
            }
        }
        try {
        label_26:
            if(n1.readIntLe() == 0x7064B50) {
                int v7 = n1.readIntLe();
                long v8 = n1.readLongLe();
                if(n1.readIntLe() != 1 || v7 != 0) {
                    throw new IOException("unsupported zip: spanned");
                }
                n2 = N.buffer(u0.source(v8));
                goto label_32;
            }
            goto label_53;
        }
        catch(Throwable throwable2) {
            goto label_51;
        }
        try {
        label_32:
            int v9 = n2.readIntLe();
            if(v9 != 0x6064B50) {
                throw new IOException("bad zip: expected " + ZipFilesKt.b(0x6064B50) + " but was " + ZipFilesKt.b(v9));
            }
            n2.skip(12L);
            int v10 = n2.readIntLe();
            int v11 = n2.readIntLe();
            long v12 = n2.readLongLe();
            if(v12 != n2.readLongLe() || v10 != 0 || v11 != 0) {
                throw new IOException("unsupported zip: spanned");
            }
            n2.skip(8L);
            e1 = new e(v12, n2.readLongLe(), e0.getCommentByteCount());
            goto label_47;
        }
        catch(Throwable throwable3) {
            try {
                kotlin.io.c.closeFinally(n2, throwable3);
                throw throwable3;
            label_47:
                kotlin.io.c.closeFinally(n2, null);
                e0 = e1;
                goto label_53;
            }
            catch(Throwable throwable2) {
            }
        }
        try {
        label_51:
            kotlin.io.c.closeFinally(n1, throwable2);
            throw throwable2;
        label_53:
            kotlin.io.c.closeFinally(n1, null);
        label_54:
            arrayList0 = new ArrayList();
            n3 = N.buffer(u0.source(e0.getCentralDirectoryOffset()));
        }
        catch(Throwable throwable0) {
            kotlin.io.c.closeFinally(u0, throwable0);
            throw throwable0;
        }
        try {
            long v13 = e0.getEntryCount();
            while(true) {
                if(v2 >= v13) {
                    goto label_68;
                }
                h h0 = ZipFilesKt.readEntry(n3);
                if(h0.getOffset() >= e0.getCentralDirectoryOffset()) {
                    throw new IOException("bad zip: local file header offset >= central directory offset");
                }
                if(((Boolean)l0.invoke(h0)).booleanValue()) {
                    arrayList0.add(h0);
                }
                ++v2;
            }
        }
        catch(Throwable throwable4) {
            try {
                kotlin.io.c.closeFinally(n3, throwable4);
                throw throwable4;
            label_68:
                kotlin.io.c.closeFinally(n3, null);
                m00 = new m0(v0, x0, ZipFilesKt.a(arrayList0), s);
            }
            catch(Throwable throwable0) {
                kotlin.io.c.closeFinally(u0, throwable0);
                throw throwable0;
            }
        }
        kotlin.io.c.closeFinally(u0, null);
        return m00;
        try {
        label_72:
            n0.close();
            --v1;
            if(v1 < v3) {
                throw new IOException("not a zip: end of central directory signature not found");
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            kotlin.io.c.closeFinally(u0, throwable0);
            throw throwable0;
        }
    }

    public static m0 openZip$default(V v0, x x0, l l0, int v1, Object object0) {
        if((v1 & 4) != 0) {
            l0 = okio.internal.ZipFilesKt.openZip.1.INSTANCE;
        }
        return ZipFilesKt.openZip(v0, x0, l0);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lokio/internal/h;", "it", "", "invoke", "(Lokio/internal/h;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class okio.internal.ZipFilesKt.openZip.1 extends Lambda implements l {
            public static final okio.internal.ZipFilesKt.openZip.1 INSTANCE;

            static {
                okio.internal.ZipFilesKt.openZip.1.INSTANCE = new okio.internal.ZipFilesKt.openZip.1();
            }

            public okio.internal.ZipFilesKt.openZip.1() {
                super(1);
            }

            public final Boolean invoke(h h0) {
                A.checkNotNullParameter(h0, "it");
                return true;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((h)object0));
            }
        }

    }

    public static final h readEntry(n n0) {
        Ref.LongRef ref$LongRef3;
        long v9;
        Long long0;
        A.checkNotNullParameter(n0, "<this>");
        int v = n0.readIntLe();
        if(v != 0x2014B50) {
            throw new IOException("bad zip: expected " + ZipFilesKt.b(0x2014B50) + " but was " + ZipFilesKt.b(v));
        }
        n0.skip(4L);
        int v1 = n0.readShortLe();
        if((v1 & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + ZipFilesKt.b(v1 & 0xFFFF));
        }
        int v2 = n0.readShortLe();
        int v3 = n0.readShortLe();
        int v4 = n0.readShortLe();
        if((v3 & 0xFFFF) == -1) {
            long0 = null;
        }
        else {
            GregorianCalendar gregorianCalendar0 = new GregorianCalendar();
            gregorianCalendar0.set(14, 0);
            gregorianCalendar0.set(((v4 & 0xFFFF) >> 9 & 0x7F) + 1980, ((v4 & 0xFFFF) >> 5 & 15) - 1, v4 & 0x1F, (v3 & 0xFFFF) >> 11 & 0x1F, (v3 & 0xFFFF) >> 5 & 0x3F, (v3 & 0x1F) << 1);
            long0 = gregorianCalendar0.getTime().getTime();
        }
        long v5 = ((long)n0.readIntLe()) & 0xFFFFFFFFL;
        Ref.LongRef ref$LongRef0 = new Ref.LongRef();
        ref$LongRef0.element = ((long)n0.readIntLe()) & 0xFFFFFFFFL;
        Ref.LongRef ref$LongRef1 = new Ref.LongRef();
        ref$LongRef1.element = ((long)n0.readIntLe()) & 0xFFFFFFFFL;
        int v6 = n0.readShortLe();
        int v7 = n0.readShortLe();
        int v8 = n0.readShortLe();
        n0.skip(8L);
        Ref.LongRef ref$LongRef2 = new Ref.LongRef();
        ref$LongRef2.element = ((long)n0.readIntLe()) & 0xFFFFFFFFL;
        String s = n0.readUtf8(((long)(v6 & 0xFFFF)));
        if(T.contains$default(s, '\u0000', false, 2, null)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        if(Long.compare(ref$LongRef1.element, 0xFFFFFFFFL) == 0) {
            v9 = 8L;
            ref$LongRef3 = ref$LongRef2;
        }
        else {
            ref$LongRef3 = ref$LongRef2;
            v9 = 0L;
        }
        if(Long.compare(ref$LongRef0.element, 0xFFFFFFFFL) == 0) {
            v9 += 8L;
        }
        if(ref$LongRef3.element == 0xFFFFFFFFL) {
            v9 += 8L;
        }
        Ref.BooleanRef ref$BooleanRef0 = new Ref.BooleanRef();
        ZipFilesKt.c(n0, v7 & 0xFFFF, new p(ref$BooleanRef0, v9, ref$LongRef1, n0, ref$LongRef0, ref$LongRef3) {
            final Ref.LongRef $compressedSize;
            final Ref.BooleanRef $hasZip64Extra;
            final Ref.LongRef $offset;
            final long $requiredZip64ExtraSize;
            final Ref.LongRef $size;
            final n $this_readEntry;

            {
                this.$hasZip64Extra = ref$BooleanRef0;
                this.$requiredZip64ExtraSize = v;
                this.$size = ref$LongRef0;
                this.$this_readEntry = n0;
                this.$compressedSize = ref$LongRef1;
                this.$offset = ref$LongRef2;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((Number)object0).intValue(), ((Number)object1).longValue());
                return L.INSTANCE;
            }

            public final void invoke(int v, long v1) {
                if(v == 1) {
                    Ref.BooleanRef ref$BooleanRef0 = this.$hasZip64Extra;
                    if(ref$BooleanRef0.element) {
                        throw new IOException("bad zip: zip64 extra repeated");
                    }
                    ref$BooleanRef0.element = true;
                    if(v1 < this.$requiredZip64ExtraSize) {
                        throw new IOException("bad zip: zip64 extra too short");
                    }
                    this.$size.element = this.$size.element == 0xFFFFFFFFL ? this.$this_readEntry.readLongLe() : this.$size.element;
                    long v2 = 0L;
                    this.$compressedSize.element = Long.compare(this.$compressedSize.element, 0xFFFFFFFFL) == 0 ? this.$this_readEntry.readLongLe() : 0L;
                    Ref.LongRef ref$LongRef0 = this.$offset;
                    if(ref$LongRef0.element == 0xFFFFFFFFL) {
                        v2 = this.$this_readEntry.readLongLe();
                    }
                    ref$LongRef0.element = v2;
                }
            }
        });
        if(v9 > 0L && !ref$BooleanRef0.element) {
            throw new IOException("bad zip: zip64 extra required but absent");
        }
        String s1 = n0.readUtf8(((long)(v8 & 0xFFFF)));
        return new h(U.get$default(V.Companion, "/", false, 1, null).resolve(s), kotlin.text.N.endsWith$default(s, "/", false, 2, null), s1, v5, ref$LongRef0.element, ref$LongRef1.element, v2 & 0xFFFF, long0, ref$LongRef3.element);
    }

    public static final v readLocalHeader(n n0, v v0) {
        A.checkNotNullParameter(n0, "<this>");
        A.checkNotNullParameter(v0, "basicMetadata");
        v v1 = ZipFilesKt.d(n0, v0);
        A.checkNotNull(v1);
        return v1;
    }

    public static final void skipLocalHeader(n n0) {
        A.checkNotNullParameter(n0, "<this>");
        ZipFilesKt.d(n0, null);
    }
}


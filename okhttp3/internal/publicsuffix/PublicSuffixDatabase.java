package okhttp3.internal.publicsuffix;

import ge.s;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import je.a;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.io.c;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.T;
import okio.B;
import okio.N;
import okio.n;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000E2\u00020\u0001:\u0001\u000FB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001A\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001D\u0010\f\u001A\u00020\u000B2\u0006\u0010\t\u001A\u00020\b2\u0006\u0010\n\u001A\u00020\b¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "", "<init>", "()V", "", "domain", "getEffectiveTldPlusOne", "(Ljava/lang/String;)Ljava/lang/String;", "", "publicSuffixListBytes", "publicSuffixExceptionListBytes", "Lkotlin/L;", "setListBytes", "([B[B)V", "Companion", "je/a", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class PublicSuffixDatabase {
    public static final a Companion = null;
    public static final String PUBLIC_SUFFIX_RESOURCE = "publicsuffixes.gz";
    public final AtomicBoolean a;
    public final CountDownLatch b;
    public byte[] c;
    public byte[] d;
    public static final byte[] e;
    public static final List f;
    public static final PublicSuffixDatabase g;

    static {
        PublicSuffixDatabase.Companion = new a(null);
        PublicSuffixDatabase.e = new byte[]{42};
        PublicSuffixDatabase.f = f0.listOf("*");
        PublicSuffixDatabase.g = new PublicSuffixDatabase();
    }

    public PublicSuffixDatabase() {
        super();
        this.a = new AtomicBoolean(false);
        this.b = new CountDownLatch(1);
    }

    public final void a() {
        try {
            Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
            Ref.ObjectRef ref$ObjectRef1 = new Ref.ObjectRef();
            InputStream inputStream0 = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
            if(inputStream0 != null) {
                n n0 = N.buffer(new B(N.source(inputStream0)));
                try {
                    ref$ObjectRef0.element = n0.readByteArray(((long)n0.readInt()));
                    ref$ObjectRef1.element = n0.readByteArray(((long)n0.readInt()));
                }
                catch(Throwable throwable1) {
                    c.closeFinally(n0, throwable1);
                    throw throwable1;
                }
                c.closeFinally(n0, null);
                __monitor_enter(this);
                try {
                    Object object0 = ref$ObjectRef0.element;
                    A.checkNotNull(object0);
                    this.c = (byte[])object0;
                    Object object1 = ref$ObjectRef1.element;
                    A.checkNotNull(object1);
                    this.d = (byte[])object1;
                }
                catch(Throwable throwable2) {
                    __monitor_exit(this);
                    throw throwable2;
                }
                __monitor_exit(this);
                goto label_28;
            }
            goto label_30;
        }
        catch(Throwable throwable0) {
            this.b.countDown();
            throw throwable0;
        }
    label_28:
        this.b.countDown();
        return;
    label_30:
        this.b.countDown();
    }

    public static final PublicSuffixDatabase access$getInstance$cp() {
        return PublicSuffixDatabase.g;
    }

    public static List b(String s) {
        List list0 = T.split$default(s, new char[]{'.'}, false, 0, 6, null);
        return A.areEqual(s0.last(list0), "") ? s0.dropLast(list0, 1) : list0;
    }

    public final String getEffectiveTldPlusOne(String s) {
        List list2;
        List list1;
        String s3;
        A.checkNotNullParameter(s, "domain");
        String s1 = IDN.toUnicode(s);
        A.checkNotNullExpressionValue(s1, "unicodeDomain");
        List list0 = PublicSuffixDatabase.b(s1);
        if(this.a.get() || !this.a.compareAndSet(false, true)) {
            try {
                this.b.await();
            }
            catch(InterruptedException unused_ex) {
                Thread.currentThread().interrupt();
            }
        }
        else {
            boolean z = false;
            try {
                while(true) {
                    try {
                        this.a();
                        goto label_20;
                    }
                    catch(InterruptedIOException unused_ex) {
                    }
                    catch(IOException iOException0) {
                        break;
                    }
                    Thread.interrupted();
                    z = true;
                }
                s.Companion.get().log("Failed to read public suffix list", 5, iOException0);
                if(z) {
                    goto label_14;
                }
                goto label_26;
            }
            catch(Throwable throwable0) {
                goto label_17;
            }
        label_14:
            Thread.currentThread().interrupt();
            goto label_26;
        label_17:
            if(z) {
                Thread.currentThread().interrupt();
            }
            throw throwable0;
        label_20:
            if(z) {
                Thread.currentThread().interrupt();
            }
        }
    label_26:
        if(this.c == null) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
        }
        int v = list0.size();
        byte[][] arr2_b = new byte[v][];
        for(int v1 = 0; v1 < v; ++v1) {
            String s2 = (String)list0.get(v1);
            Charset charset0 = StandardCharsets.UTF_8;
            A.checkNotNullExpressionValue(charset0, "UTF_8");
            byte[] arr_b = s2.getBytes(charset0);
            A.checkNotNullExpressionValue(arr_b, "this as java.lang.String).getBytes(charset)");
            arr2_b[v1] = arr_b;
        }
        for(int v2 = 0; true; ++v2) {
            s3 = null;
            if(v2 >= v) {
                break;
            }
            a a0 = PublicSuffixDatabase.Companion;
            byte[] arr_b1 = this.c;
            if(arr_b1 == null) {
                A.throwUninitializedPropertyAccessException("publicSuffixListBytes");
                arr_b1 = null;
            }
            String s4 = a.access$binarySearch(a0, arr_b1, arr2_b, v2);
            if(s4 != null) {
                s3 = s4;
                break;
            }
        }
        String s5 = null;
        if(v > 1) {
            byte[][] arr2_b1 = (byte[][])arr2_b.clone();
            int v3 = arr2_b1.length - 1;
            for(int v4 = 0; v4 < v3; ++v4) {
                arr2_b1[v4] = PublicSuffixDatabase.e;
                a a1 = PublicSuffixDatabase.Companion;
                byte[] arr_b2 = this.c;
                if(arr_b2 == null) {
                    A.throwUninitializedPropertyAccessException("publicSuffixListBytes");
                    arr_b2 = null;
                }
                String s6 = a.access$binarySearch(a1, arr_b2, arr2_b1, v4);
                if(s6 != null) {
                    s5 = s6;
                    break;
                }
            }
        }
        String s7 = null;
        if(s5 != null) {
            for(int v5 = 0; v5 < v - 1; ++v5) {
                a a2 = PublicSuffixDatabase.Companion;
                byte[] arr_b3 = this.d;
                if(arr_b3 == null) {
                    A.throwUninitializedPropertyAccessException("publicSuffixExceptionListBytes");
                    arr_b3 = null;
                }
                String s8 = a.access$binarySearch(a2, arr_b3, arr2_b, v5);
                if(s8 != null) {
                    s7 = s8;
                    break;
                }
            }
        }
        if(s7 != null) {
            list1 = T.split$default(("!" + s7), new char[]{'.'}, false, 0, 6, null);
        }
        else if(s3 != null || s5 != null) {
            if(s3 == null) {
                list2 = h0.emptyList();
            }
            else {
                list2 = T.split$default(s3, new char[]{'.'}, false, 0, 6, null);
                if(list2 == null) {
                    list2 = h0.emptyList();
                }
            }
            if(s5 == null) {
                list1 = h0.emptyList();
            }
            else {
                list1 = T.split$default(s5, new char[]{'.'}, false, 0, 6, null);
                if(list1 == null) {
                    list1 = h0.emptyList();
                }
            }
            if(list2.size() > list1.size()) {
                list1 = list2;
            }
        }
        else {
            list1 = PublicSuffixDatabase.f;
        }
        if(list0.size() == list1.size() && ((String)list1.get(0)).charAt(0) != 33) {
            return null;
        }
        return ((String)list1.get(0)).charAt(0) == 33 ? SequencesKt___SequencesKt.joinToString$default(SequencesKt___SequencesKt.drop(s0.asSequence(PublicSuffixDatabase.b(s)), list0.size() - list1.size()), ".", null, null, 0, null, null, 62, null) : SequencesKt___SequencesKt.joinToString$default(SequencesKt___SequencesKt.drop(s0.asSequence(PublicSuffixDatabase.b(s)), list0.size() - (list1.size() + 1)), ".", null, null, 0, null, null, 62, null);
    }

    public final void setListBytes(byte[] arr_b, byte[] arr_b1) {
        A.checkNotNullParameter(arr_b, "publicSuffixListBytes");
        A.checkNotNullParameter(arr_b1, "publicSuffixExceptionListBytes");
        this.c = arr_b;
        this.d = arr_b1;
        this.a.set(true);
        this.b.countDown();
    }
}


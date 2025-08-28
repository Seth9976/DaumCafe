package ge;

import he.e;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import okhttp3.Protocol;
import okio.l;

public final class r {
    public r(s s0) {
        super();
    }

    public final ge.s a() {
        ge.s s0;
        if(this.isAndroid()) {
            e.INSTANCE.enable();
            s0 = b.Companion.buildIfSupported();
            if(s0 == null) {
                s0 = ge.e.Companion.buildIfSupported();
                A.checkNotNull(s0);
                return s0;
            }
        }
        else if(A.areEqual("Conscrypt", Security.getProviders()[0].getName())) {
            s0 = j.Companion.buildIfSupported();
            if(s0 == null) {
                goto label_10;
            }
        }
        else {
        label_10:
            if(A.areEqual("BC", Security.getProviders()[0].getName())) {
                s0 = g.Companion.buildIfSupported();
                if(s0 == null) {
                    goto label_13;
                }
            }
            else {
            label_13:
                if(A.areEqual("OpenJSSE", Security.getProviders()[0].getName())) {
                    s0 = q.Companion.buildIfSupported();
                    if(s0 == null) {
                        goto label_16;
                    }
                }
                else {
                label_16:
                    s0 = o.Companion.buildIfSupported();
                    if(s0 == null) {
                        s0 = m.Companion.buildIfSupported();
                        return s0 == null ? new ge.s() : s0;
                    }
                }
            }
        }
        return s0;
    }

    public static final ge.s access$findPlatform(r r0) {
        return r0.a();
    }

    public final List alpnProtocolNames(List list0) {
        A.checkNotNullParameter(list0, "protocols");
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            if(((Protocol)object0) != Protocol.HTTP_1_0) {
                arrayList0.add(object0);
            }
        }
        List list1 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
        for(Object object1: arrayList0) {
            list1.add(((Protocol)object1).toString());
        }
        return list1;
    }

    public final byte[] concatLengthPrefixed(List list0) {
        A.checkNotNullParameter(list0, "protocols");
        l l0 = new l();
        for(Object object0: this.alpnProtocolNames(list0)) {
            l0.writeByte(((String)object0).length());
            l0.writeUtf8(((String)object0));
        }
        return l0.readByteArray();
    }

    public final ge.s get() {
        return ge.s.a;
    }

    public final boolean isAndroid() {
        return A.areEqual("Dalvik", System.getProperty("java.vm.name"));
    }

    public final void resetForTests(ge.s s0) {
        A.checkNotNullParameter(s0, "platform");
        ge.s.a = s0;
    }

    public static void resetForTests$default(r r0, ge.s s0, int v, Object object0) {
        if((v & 1) != 0) {
            s0 = r0.a();
        }
        r0.resetForTests(s0);
    }
}


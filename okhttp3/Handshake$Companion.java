package okhttp3;

import U7.a;
import Zd.c;
import java.io.IOException;
import java.security.cert.Certificate;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.collections.h0;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class Handshake.Companion {
    @f
    public final Handshake -deprecated_get(SSLSession sSLSession0) {
        A.checkNotNullParameter(sSLSession0, "sslSession");
        return this.get(sSLSession0);
    }

    public Handshake.Companion(s s0) {
        super();
    }

    public final Handshake get(SSLSession sSLSession0) {
        List list0;
        A.checkNotNullParameter(sSLSession0, "<this>");
        String s = sSLSession0.getCipherSuite();
        if(s == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        if((A.areEqual(s, "TLS_NULL_WITH_NULL_NULL") ? true : A.areEqual(s, "SSL_NULL_WITH_NULL_NULL"))) {
            throw new IOException("cipherSuite == " + s);
        }
        z z0 = z.Companion.forJavaName(s);
        String s1 = sSLSession0.getProtocol();
        if(s1 == null) {
            throw new IllegalStateException("tlsVersion == null");
        }
        if(A.areEqual("NONE", s1)) {
            throw new IOException("tlsVersion == NONE");
        }
        TlsVersion tlsVersion0 = TlsVersion.Companion.forJavaName(s1);
        try {
            Certificate[] arr_certificate = sSLSession0.getPeerCertificates();
            list0 = arr_certificate == null ? h0.emptyList() : c.immutableListOf(Arrays.copyOf(arr_certificate, arr_certificate.length));
        }
        catch(SSLPeerUnverifiedException unused_ex) {
            list0 = h0.emptyList();
        }
        Certificate[] arr_certificate1 = sSLSession0.getLocalCertificates();
        return arr_certificate1 == null ? new Handshake(tlsVersion0, z0, h0.emptyList(), new a() {
            final List $peerCertificatesCopy;

            {
                this.$peerCertificatesCopy = list0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return this.$peerCertificatesCopy;
            }
        }) : new Handshake(tlsVersion0, z0, c.immutableListOf(Arrays.copyOf(arr_certificate1, arr_certificate1.length)), new a() {
            final List $peerCertificatesCopy;

            {
                this.$peerCertificatesCopy = list0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return this.$peerCertificatesCopy;
            }
        });
    }

    public final Handshake get(TlsVersion tlsVersion0, z z0, List list0, List list1) {
        A.checkNotNullParameter(tlsVersion0, "tlsVersion");
        A.checkNotNullParameter(z0, "cipherSuite");
        A.checkNotNullParameter(list0, "peerCertificates");
        A.checkNotNullParameter(list1, "localCertificates");
        List list2 = c.toImmutableList(list0);
        return new Handshake(tlsVersion0, z0, c.toImmutableList(list1), new a() {
            final List $peerCertificatesCopy;

            {
                this.$peerCertificatesCopy = list0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return this.$peerCertificatesCopy;
            }
        });
    }
}


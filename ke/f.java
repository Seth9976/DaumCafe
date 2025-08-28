package ke;

import Zd.a;
import Zd.c;
import com.google.common.base.z;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import kotlin.text.T;
import okio.k0;

public final class f implements HostnameVerifier {
    public static final f INSTANCE;

    static {
        f.INSTANCE = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static List a(X509Certificate x509Certificate0, int v) {
        try {
            Collection collection0 = x509Certificate0.getSubjectAlternativeNames();
            if(collection0 == null) {
                return h0.emptyList();
            }
            List list0 = new ArrayList();
            for(Object object0: collection0) {
                List list1 = (List)object0;
                if(list1 != null && list1.size() >= 2 && A.areEqual(list1.get(0), v)) {
                    Object object1 = list1.get(1);
                    if(object1 != null) {
                        ((ArrayList)list0).add(((String)object1));
                    }
                }
            }
            return list0;
        }
        catch(CertificateParsingException unused_ex) {
            return h0.emptyList();
        }
    }

    public final List allSubjectAltNames(X509Certificate x509Certificate0) {
        A.checkNotNullParameter(x509Certificate0, "certificate");
        return s0.plus(f.a(x509Certificate0, 7), f.a(x509Certificate0, 2));
    }

    public final boolean verify(String s, X509Certificate x509Certificate0) {
        boolean z;
        String s1 = s;
        A.checkNotNullParameter(s1, "host");
        A.checkNotNullParameter(x509Certificate0, "certificate");
        if(c.canParseAsIpAddress(s)) {
            String s2 = a.toCanonicalHost(s);
            Iterable iterable0 = f.a(x509Certificate0, 7);
            if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
                for(Object object0: iterable0) {
                    if(!A.areEqual(s2, a.toCanonicalHost(((String)object0)))) {
                        continue;
                    }
                    return true;
                }
            }
        }
        else {
            if(s.length() == ((int)k0.size$default(s1, 0, 0, 3, null))) {
                s1 = z.m(Locale.US, "US", s1, Locale.US, "this as java.lang.String).toLowerCase(locale)");
            }
            Iterable iterable1 = f.a(x509Certificate0, 2);
            if(!(iterable1 instanceof Collection) || !((Collection)iterable1).isEmpty()) {
                for(Object object1: iterable1) {
                    String s3 = (String)object1;
                    f.INSTANCE.getClass();
                    if(s1 == null || s1.length() == 0 || N.startsWith$default(s1, ".", false, 2, null) || N.endsWith$default(s1, "..", false, 2, null) || s3 == null || s3.length() == 0 || N.startsWith$default(s3, ".", false, 2, null) || N.endsWith$default(s3, "..", false, 2, null)) {
                        z = false;
                    }
                    else {
                        String s4 = N.endsWith$default(s1, ".", false, 2, null) ? s1 : s1 + ".";
                        if(!N.endsWith$default(s3, ".", false, 2, null)) {
                            s3 = s3 + ".";
                        }
                        if(s3.length() == ((int)k0.size$default(s3, 0, 0, 3, null))) {
                            s3 = z.m(Locale.US, "US", s3, Locale.US, "this as java.lang.String).toLowerCase(locale)");
                        }
                        if(!T.contains$default(s3, "*", false, 2, null)) {
                            z = A.areEqual(s4, s3);
                        }
                        else if(N.startsWith$default(s3, "*.", false, 2, null) && T.indexOf$default(s3, '*', 1, false, 4, null) == -1 && s4.length() >= s3.length() && !A.areEqual("*.", s3)) {
                            String s5 = s3.substring(1);
                            A.checkNotNullExpressionValue(s5, "this as java.lang.String).substring(startIndex)");
                            if(N.endsWith$default(s4, s5, false, 2, null)) {
                                int v = s4.length() - s5.length();
                                if(v <= 0 || T.lastIndexOf$default(s4, '.', v - 1, false, 4, null) == -1) {
                                    z = true;
                                }
                            }
                        }
                    }
                    if(z) {
                        return true;
                    }
                    if(false) {
                        break;
                    }
                }
            }
        }
        return false;
    }

    @Override  // javax.net.ssl.HostnameVerifier
    public boolean verify(String s, SSLSession sSLSession0) {
        A.checkNotNullParameter(s, "host");
        A.checkNotNullParameter(sSLSession0, "session");
        if(s.length() == ((int)k0.size$default(s, 0, 0, 3, null))) {
            try {
                Certificate certificate0 = sSLSession0.getPeerCertificates()[0];
                A.checkNotNull(certificate0, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                return this.verify(s, ((X509Certificate)certificate0));
            }
            catch(SSLException unused_ex) {
            }
        }
        return false;
    }
}


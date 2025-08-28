package androidx.compose.ui.text.googlefonts;

import D0.d;
import android.annotation.SuppressLint;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import androidx.compose.ui.contentcapture.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.collections.b0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import w0.j;

public abstract class b {
    public static final d a;

    static {
        b.a = new d(5);
    }

    public static final String access$repr(byte[] arr_b) {
        return b0.joinToString$default(arr_b, ",", "byteArrayOf(", ")", 0, null, null, 56, null);
    }

    @SuppressLint({"ListIterator"})
    public static final boolean checkAvailable(androidx.compose.ui.text.googlefonts.d d0, PackageManager packageManager0, Resources resources0) {
        ProviderInfo providerInfo0 = packageManager0.resolveContentProvider(d0.getProviderAuthority$ui_text_google_fonts_release(), 0);
        if(providerInfo0 == null) {
            return false;
        }
        if(!A.areEqual(providerInfo0.packageName, d0.getProviderPackage$ui_text_google_fonts_release())) {
            return false;
        }
        Signature[] arr_signature = packageManager0.getPackageInfo(providerInfo0.packageName, 0x40).signatures;
        ArrayList arrayList0 = new ArrayList();
        for(int v = 0; v < arr_signature.length; ++v) {
            arrayList0.add(arr_signature[v].toByteArray());
        }
        d d1 = b.a;
        List list0 = s0.sortedWith(arrayList0, d1);
        List list1 = d0.getCertificates$ui_text_google_fonts_release() == null ? j.readCerts(resources0, d0.getCertificatesRes$ui_text_google_fonts_release()) : d0.getCertificates$ui_text_google_fonts_release();
        if(!(list1 instanceof Collection) || !list1.isEmpty()) {
            for(Object object0: list1) {
                List list2 = (List)object0;
                List list3 = list2 == null ? null : s0.sortedWith(list2, d1);
                if(list3 == null || list3.size() != list0.size()) {
                    continue;
                }
                int v1 = list3.size();
                int v2 = 0;
            label_24:
                if(v2 < v1) {
                    if(!Arrays.equals(((byte[])list3.get(v2)), ((byte[])list0.get(v2)))) {
                        continue;
                    }
                    ++v2;
                    goto label_24;
                }
                return true;
            }
        }
        throw new IllegalStateException(a.D("Provided signatures did not match. Actual signatures of package are:\n\n", s0.joinToString$default(arrayList0, ",", "listOf(listOf(", "))", 0, null, FontProviderHelperKt.throwFormattedCertsMissError.fullDescription.1.INSTANCE, 24, null)));
    }
}


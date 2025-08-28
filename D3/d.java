package d3;

import Bd.g;
import V5.a;
import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build.VERSION;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.glance.session.m;
import c3.c;
import com.google.android.datatransport.cct.internal.ClientInfo.ClientType;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo.MobileSubtype;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo.NetworkType;
import com.google.android.datatransport.cct.internal.QosTier;
import e3.A;
import e3.B;
import e3.E;
import e3.b;
import e3.v;
import e3.x;
import e3.y;
import e3.z;
import f3.s;
import f3.t;
import f3.u;
import g3.h;
import g3.i;
import g3.o;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.TimeZone;

public final class d implements o {
    public final a a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final p3.a e;
    public final p3.a f;
    public final int g;

    public d(Context context0, p3.a a0, p3.a a1) {
        super();
        this.a = v.createDataEncoder();
        this.c = context0;
        this.b = (ConnectivityManager)context0.getSystemService("connectivity");
        this.d = d.a(d3.a.c);
        this.e = a1;
        this.f = a0;
        this.g = 130000;
    }

    public static URL a(String s) {
        try {
            return new URL(s);
        }
        catch(MalformedURLException malformedURLException0) {
            throw new IllegalArgumentException("Invalid url: " + s, malformedURLException0);
        }
    }

    @Override  // g3.o
    public u decorate(u u0) {
        int v;
        NetworkInfo networkInfo0 = this.b.getActiveNetworkInfo();
        t t0 = u0.toBuilder().addMetadata("sdk-version", Build.VERSION.SDK_INT).addMetadata("model", Build.MODEL).addMetadata("hardware", Build.HARDWARE).addMetadata("device", Build.DEVICE).addMetadata("product", Build.PRODUCT).addMetadata("os-uild", Build.ID).addMetadata("manufacturer", Build.MANUFACTURER).addMetadata("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        t t1 = t0.addMetadata("tz-offset", ((long)(TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000))).addMetadata("net-type", (networkInfo0 == null ? NetworkConnectionInfo.NetworkType.NONE.getValue() : networkInfo0.getType()));
        if(networkInfo0 == null) {
            v = NetworkConnectionInfo.MobileSubtype.UNKNOWN_MOBILE_SUBTYPE.getValue();
        }
        else {
            v = networkInfo0.getSubtype();
            if(v == -1) {
                v = NetworkConnectionInfo.MobileSubtype.COMBINED.getValue();
            }
            else if(NetworkConnectionInfo.MobileSubtype.forNumber(v) == null) {
                v = 0;
            }
        }
        t t2 = t1.addMetadata("mobile-subtype", v).addMetadata("country", Locale.getDefault().getCountry()).addMetadata("locale", Locale.getDefault().getLanguage()).addMetadata("mcc_mnc", ((TelephonyManager)this.c.getSystemService("phone")).getSimOperator());
        try {
            return t2.addMetadata("application_build", Integer.toString(this.c.getPackageManager().getPackageInfo(this.c.getPackageName(), 0).versionCode)).build();
        }
        catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
            j3.a.e("CctTransportBackend", "Unable to find version code for package", packageManager$NameNotFoundException0);
            return t2.addMetadata("application_build", "-1").build();
        }
    }

    @Override  // g3.o
    public i send(h h0) {
        y y0;
        HashMap hashMap0 = new HashMap();
        for(Object object0: h0.getEvents()) {
            u u0 = (u)object0;
            String s = u0.getTransportName();
            if(hashMap0.containsKey(s)) {
                ((List)hashMap0.get(s)).add(u0);
            }
            else {
                ArrayList arrayList0 = new ArrayList();
                arrayList0.add(u0);
                hashMap0.put(s, arrayList0);
            }
        }
        ArrayList arrayList1 = new ArrayList();
        for(Object object1: hashMap0.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object1;
            u u1 = (u)((List)map$Entry0.getValue()).get(0);
            A a0 = B.builder().setQosTier(QosTier.DEFAULT).setRequestTimeMs(this.f.getTime()).setRequestUptimeMs(this.e.getTime()).setClientInfo(x.builder().setClientType(ClientInfo.ClientType.ANDROID_FIREBASE).setAndroidClientInfo(b.builder().setSdkVersion(u1.getInteger("sdk-version")).setModel(u1.get("model")).setHardware(u1.get("hardware")).setDevice(u1.get("device")).setProduct(u1.get("product")).setOsBuild(u1.get("os-uild")).setManufacturer(u1.get("manufacturer")).setFingerprint(u1.get("fingerprint")).setCountry(u1.get("country")).setLocale(u1.get("locale")).setMccMnc(u1.get("mcc_mnc")).setApplicationBuild(u1.get("application_build")).build()).build());
            try {
                a0.setSource(Integer.parseInt(((String)map$Entry0.getKey())));
            }
            catch(NumberFormatException unused_ex) {
                a0.setSource(((String)map$Entry0.getKey()));
            }
            ArrayList arrayList2 = new ArrayList();
            for(Object object2: ((List)map$Entry0.getValue())) {
                u u2 = (u)object2;
                s s1 = u2.getEncodedPayload();
                c c0 = s1.getEncoding();
                if(c0.equals(c.of("proto"))) {
                    y0 = z.protoBuilder(s1.getBytes());
                }
                else if(c0.equals(c.of("json"))) {
                    y0 = z.jsonBuilder(new String(s1.getBytes(), Charset.forName("UTF-8")));
                }
                else {
                    goto label_40;
                }
                y0.setEventTimeMs(u2.getEventMillis()).setEventUptimeMs(u2.getUptimeMillis()).setTimezoneOffsetSeconds(u2.getLong("tz-offset")).setNetworkConnectionInfo(E.builder().setNetworkType(NetworkConnectionInfo.NetworkType.forNumber(u2.getInteger("net-type"))).setMobileSubtype(NetworkConnectionInfo.MobileSubtype.forNumber(u2.getInteger("mobile-subtype"))).build());
                if(u2.getCode() != null) {
                    y0.setEventCode(u2.getCode());
                }
                arrayList2.add(y0.build());
                continue;
            label_40:
                j3.a.w("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", c0);
            }
            a0.setLogEvents(arrayList2);
            arrayList1.add(a0.build());
        }
        v v0 = v.create(arrayList1);
        byte[] arr_b = h0.getExtras();
        String s2 = null;
        URL uRL0 = this.d;
        if(arr_b != null) {
            try {
                d3.a a1 = d3.a.fromByteArray(h0.getExtras());
                if(a1.getAPIKey() != null) {
                    s2 = a1.getAPIKey();
                }
                if(a1.getEndPoint() != null) {
                    uRL0 = d.a(a1.getEndPoint());
                }
            }
            catch(IllegalArgumentException unused_ex) {
                return i.fatalError();
            }
        }
        try {
            d3.c c1 = (d3.c)k3.b.retry(5, new d3.b(uRL0, v0, s2), new g(this, 22), new m(8));
            int v1 = c1.a;
            if(v1 == 200) {
                return i.ok(c1.c);
            }
            if(v1 < 500) {
                switch(v1) {
                    case 400: {
                        return i.invalidPayload();
                    }
                    case 404: {
                        break;
                    }
                    default: {
                        return i.fatalError();
                    }
                }
            }
            return i.transientError();
        }
        catch(IOException iOException0) {
        }
        j3.a.e("CctTransportBackend", "Could not make request to the backend", iOException0);
        return i.transientError();
    }
}


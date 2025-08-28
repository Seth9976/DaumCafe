package u4;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri.Builder;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;

public final class g0 {
    public final String a;
    public final String b;
    public final ComponentName c;
    public final int d;
    public final boolean e;
    public static final Uri f;

    static {
        g0.f = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();
    }

    public g0(ComponentName componentName0, int v) {
        super();
        this.a = null;
        this.b = null;
        s.checkNotNull(componentName0);
        this.c = componentName0;
        this.d = v;
        this.e = false;
    }

    public g0(String s, int v, boolean z) {
        this(s, "com.google.android.gms", v, false);
    }

    public g0(String s, String s1, int v, boolean z) {
        super();
        s.checkNotEmpty(s);
        this.a = s;
        s.checkNotEmpty(s1);
        this.b = s1;
        this.c = null;
        this.d = v;
        this.e = z;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof g0 ? r.equal(this.a, ((g0)object0).a) && r.equal(this.b, ((g0)object0).b) && r.equal(this.c, ((g0)object0).c) && this.d == ((g0)object0).d && this.e == ((g0)object0).e : false;
    }

    @Override
    public final int hashCode() {
        return r.hashCode(new Object[]{this.a, this.b, this.c, this.d, Boolean.valueOf(this.e)});
    }

    @Override
    public final String toString() {
        String s = this.a;
        if(s == null) {
            s.checkNotNull(this.c);
            return this.c.flattenToString();
        }
        return s;
    }

    public final int zza() {
        return this.d;
    }

    public final ComponentName zzb() {
        return this.c;
    }

    public final Intent zzc(Context context0) {
        Bundle bundle1;
        Intent intent0 = null;
        String s = this.a;
        if(s != null) {
            if(this.e) {
                Bundle bundle0 = new Bundle();
                bundle0.putString("serviceActionBundleKey", s);
                try {
                    bundle1 = context0.getContentResolver().call(g0.f, "serviceIntentCall", null, bundle0);
                }
                catch(IllegalArgumentException illegalArgumentException0) {
                    Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: " + illegalArgumentException0.toString());
                    bundle1 = null;
                }
                if(bundle1 != null) {
                    intent0 = (Intent)bundle1.getParcelable("serviceResponseIntentKey");
                }
                if(intent0 == null) {
                    Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: " + s);
                }
            }
            return intent0 == null ? new Intent(s).setPackage(this.b) : intent0;
        }
        return new Intent().setComponent(this.c);
    }

    public final String zzd() {
        return this.b;
    }
}


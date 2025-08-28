package I2;

import D2.r;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import java.util.List;

public final class o0 implements X {
    public final Context a;
    public final X b;

    public o0(Context context0, X x0) {
        super();
        this.a = context0.getApplicationContext();
        this.b = x0;
    }

    public W buildLoadData(Uri uri0, int v, int v1, r r0) {
        List list0 = uri0.getPathSegments();
        X x0 = this.b;
        if(list0.size() == 1) {
            try {
                int v2 = Integer.parseInt(((String)uri0.getPathSegments().get(0)));
                if(v2 != 0) {
                    return x0.buildLoadData(v2, v, v1, r0);
                }
                if(Log.isLoggable("ResourceUriLoader", 5)) {
                    Log.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri0);
                    return null;
                }
                return null;
            }
            catch(NumberFormatException numberFormatException0) {
            }
            if(Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to parse resource id from: " + uri0, numberFormatException0);
            }
            return null;
        }
        if(list0.size() == 2) {
            List list1 = uri0.getPathSegments();
            String s = (String)list1.get(0);
            String s1 = (String)list1.get(1);
            int v3 = this.a.getResources().getIdentifier(s1, s, this.a.getPackageName());
            if(v3 == 0) {
                if(Log.isLoggable("ResourceUriLoader", 5)) {
                    Log.w("ResourceUriLoader", "Failed to find resource id for: " + uri0);
                    return null;
                }
                return null;
            }
            return x0.buildLoadData(v3, v, v1, r0);
        }
        if(Log.isLoggable("ResourceUriLoader", 5)) {
            Log.w("ResourceUriLoader", "Failed to parse resource uri: " + uri0);
        }
        return null;
    }

    @Override  // I2.X
    public W buildLoadData(Object object0, int v, int v1, r r0) {
        return this.buildLoadData(((Uri)object0), v, v1, r0);
    }

    // 去混淆评级： 低(20)
    public boolean handles(Uri uri0) {
        return "android.resource".equals(uri0.getScheme()) && this.a.getPackageName().equals(uri0.getAuthority());
    }

    @Override  // I2.X
    public boolean handles(Object object0) {
        return this.handles(((Uri)object0));
    }

    public static Y newAssetFileDescriptorFactory(Context context0) {
        return new m0(context0);
    }

    public static Y newStreamFactory(Context context0) {
        return new n0(context0);
    }
}


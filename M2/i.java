package M2;

import D2.q;
import D2.r;
import D2.s;
import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.load.engine.X;
import java.util.List;

public final class i implements s {
    public static final q THEME;
    public final Context a;

    static {
        i.THEME = q.memory("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme");
    }

    public i(Context context0) {
        super();
        this.a = context0.getApplicationContext();
    }

    public X decode(Uri uri0, int v, int v1, r r0) {
        int v2;
        Context context1;
        String s = uri0.getAuthority();
        if(TextUtils.isEmpty(s)) {
            throw new IllegalStateException("Package name for " + uri0 + " is null or empty");
        }
        Context context0 = this.a;
        if(s.equals(context0.getPackageName())) {
            context1 = context0;
        }
        else {
            try {
                context1 = context0.createPackageContext(s, 0);
            }
            catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
                if(!s.contains(context0.getPackageName())) {
                    throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri0, packageManager$NameNotFoundException0);
                }
                context1 = context0;
            }
        }
        List list0 = uri0.getPathSegments();
        if(list0.size() == 2) {
            List list1 = uri0.getPathSegments();
            String s1 = uri0.getAuthority();
            String s2 = (String)list1.get(0);
            String s3 = (String)list1.get(1);
            v2 = context1.getResources().getIdentifier(s3, s2, s1);
            if(v2 == 0) {
                v2 = Resources.getSystem().getIdentifier(s3, s2, "android");
            }
            if(v2 == 0) {
                throw new IllegalArgumentException("Failed to find resource id for: " + uri0);
            }
        }
        else {
            if(list0.size() != 1) {
                throw new IllegalArgumentException("Unrecognized Uri format: " + uri0);
            }
            List list2 = uri0.getPathSegments();
            try {
                v2 = Integer.parseInt(((String)list2.get(0)));
            }
            catch(NumberFormatException numberFormatException0) {
                throw new IllegalArgumentException("Unrecognized Uri format: " + uri0, numberFormatException0);
            }
        }
        Resources.Theme resources$Theme0 = ((String)W2.r.checkNotNull(s)).equals(context0.getPackageName()) ? ((Resources.Theme)r0.get(i.THEME)) : null;
        Drawable drawable0 = resources$Theme0 == null ? e.getDrawable(context0, context1, v2) : e.getDrawable(context0, v2, resources$Theme0);
        return drawable0 != null ? new h(drawable0) : null;  // 初始化器: LM2/f;-><init>(Landroid/graphics/drawable/Drawable;)V
    }

    @Override  // D2.s
    public X decode(Object object0, int v, int v1, r r0) {
        return this.decode(((Uri)object0), v, v1, r0);
    }

    public boolean handles(Uri uri0, r r0) {
        String s = uri0.getScheme();
        return s != null && s.equals("android.resource");
    }

    @Override  // D2.s
    public boolean handles(Object object0, r r0) {
        return this.handles(((Uri)object0), r0);
    }
}


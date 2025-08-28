package coil.fetch;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import coil.decode.DataSource;
import coil.decode.ImageSources;
import coil.decode.z;
import coil.request.p;
import coil.util.q;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.text.M;
import kotlin.text.T;
import okio.N;

public final class u implements n {
    public static final s Companion;
    public final Uri a;
    public final p b;

    static {
        u.Companion = new s(null);
    }

    public u(Uri uri0, p p0) {
        super();
        this.a = uri0;
        this.b = p0;
    }

    @Override  // coil.fetch.n
    public Object fetch(d d0) {
        Uri uri0 = this.a;
        String s = uri0.getAuthority();
        if(s != null) {
            if(T.isBlank(s)) {
                s = null;
            }
            if(s != null) {
                String s1 = (String)s0.lastOrNull(uri0.getPathSegments());
                if(s1 != null) {
                    Integer integer0 = M.toIntOrNull(s1);
                    if(integer0 != null) {
                        int v = (int)integer0;
                        p p0 = this.b;
                        Context context0 = p0.getContext();
                        Resources resources0 = A.areEqual(s, context0.getPackageName()) ? context0.getResources() : context0.getPackageManager().getResourcesForApplication(s);
                        TypedValue typedValue0 = new TypedValue();
                        resources0.getValue(v, typedValue0, true);
                        CharSequence charSequence0 = typedValue0.string;
                        String s2 = charSequence0.subSequence(T.lastIndexOf$default(charSequence0, '/', 0, false, 6, null), charSequence0.length()).toString();
                        String s3 = q.getMimeTypeFromUrl(MimeTypeMap.getSingleton(), s2);
                        if(A.areEqual(s3, "text/xml")) {
                            Drawable drawable0 = A.areEqual(s, context0.getPackageName()) ? coil.util.d.getDrawableCompat(context0, v) : coil.util.d.getXmlDrawableCompat(context0, resources0, v);
                            boolean z = q.isVector(drawable0);
                            if(z) {
                                Bitmap bitmap0 = coil.util.s.INSTANCE.convertToBitmap(drawable0, p0.getConfig(), p0.getSize(), p0.getScale(), p0.getAllowInexactSize());
                                drawable0 = new BitmapDrawable(context0.getResources(), bitmap0);
                            }
                            return new k(drawable0, z, DataSource.DISK);
                        }
                        TypedValue typedValue1 = new TypedValue();
                        return new v(ImageSources.create(N.buffer(N.source(resources0.openRawResource(v, typedValue1))), context0, new z(s, v, typedValue1.density)), s3, DataSource.DISK);
                    }
                }
                throw new IllegalStateException("Invalid android.resource URI: " + uri0);
            }
        }
        throw new IllegalStateException("Invalid android.resource URI: " + uri0);
    }
}


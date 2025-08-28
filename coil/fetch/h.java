package coil.fetch;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import androidx.compose.ui.platform.f1;
import coil.decode.DataSource;
import coil.decode.ImageSources;
import coil.request.p;
import coil.size.c;
import coil.size.e;
import java.io.InputStream;
import java.util.List;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import okio.N;

public final class h implements n {
    public final Uri a;
    public final p b;

    public h(Uri uri0, p p0) {
        super();
        this.a = uri0;
        this.b = p0;
    }

    @Override  // coil.fetch.n
    public Object fetch(d d0) {
        Bundle bundle0;
        p p0 = this.b;
        ContentResolver contentResolver0 = p0.getContext().getContentResolver();
        Uri uri0 = this.a;
        InputStream inputStream0 = null;
        if(this.isContactPhotoUri$coil_base_release(uri0)) {
            AssetFileDescriptor assetFileDescriptor0 = contentResolver0.openAssetFileDescriptor(uri0, "r");
            if(assetFileDescriptor0 != null) {
                inputStream0 = assetFileDescriptor0.createInputStream();
            }
            if(inputStream0 == null) {
                throw new IllegalStateException(("Unable to find a contact photo associated with \'" + uri0 + "\'.").toString());
            }
        }
        else {
            if(Build.VERSION.SDK_INT >= 29 && this.isMusicThumbnailUri$coil_base_release(uri0)) {
                e e0 = p0.getSize().getWidth();
                c c0 = e0 instanceof c ? ((c)e0) : null;
                if(c0 == null) {
                    bundle0 = null;
                }
                else {
                    int v = c0.px;
                    e e1 = p0.getSize().getHeight();
                    c c1 = e1 instanceof c ? ((c)e1) : null;
                    if(c1 == null) {
                        bundle0 = null;
                    }
                    else {
                        bundle0 = new Bundle(1);
                        bundle0.putParcelable("android.content.extra.SIZE", new Point(v, c1.px));
                    }
                }
                AssetFileDescriptor assetFileDescriptor1 = f1.c(contentResolver0, uri0, bundle0);
                if(assetFileDescriptor1 != null) {
                    inputStream0 = assetFileDescriptor1.createInputStream();
                }
                if(inputStream0 == null) {
                    throw new IllegalStateException(("Unable to find a music thumbnail associated with \'" + uri0 + "\'.").toString());
                }
                return new v(ImageSources.create(N.buffer(N.source(inputStream0)), p0.getContext(), new coil.decode.e(uri0)), contentResolver0.getType(uri0), DataSource.DISK);
            }
            inputStream0 = contentResolver0.openInputStream(uri0);
            if(inputStream0 == null) {
                throw new IllegalStateException(("Unable to open \'" + uri0 + "\'.").toString());
            }
        }
        return new v(ImageSources.create(N.buffer(N.source(inputStream0)), p0.getContext(), new coil.decode.e(uri0)), contentResolver0.getType(uri0), DataSource.DISK);
    }

    // 去混淆评级： 低(20)
    public final boolean isContactPhotoUri$coil_base_release(Uri uri0) {
        return A.areEqual(uri0.getAuthority(), "com.android.contacts") && A.areEqual(uri0.getLastPathSegment(), "display_photo");
    }

    public final boolean isMusicThumbnailUri$coil_base_release(Uri uri0) {
        if(!A.areEqual(uri0.getAuthority(), "media")) {
            return false;
        }
        List list0 = uri0.getPathSegments();
        int v = list0.size();
        return v >= 3 && A.areEqual(list0.get(v - 3), "audio") && A.areEqual(list0.get(v - 2), "albums");
    }
}


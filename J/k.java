package j;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import androidx.activity.result.s;
import kotlin.collections.s0;
import kotlin.f;
import kotlin.jvm.internal.A;

public final class k extends b {
    public static final String ACTION_SYSTEM_FALLBACK_PICK_IMAGES = "androidx.activity.result.contract.action.PICK_IMAGES";
    public static final e Companion = null;
    public static final String EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_MAX = "androidx.activity.result.contract.extra.PICK_IMAGES_MAX";
    public static final String GMS_ACTION_PICK_IMAGES = "com.google.android.gms.provider.action.PICK_IMAGES";
    public static final String GMS_EXTRA_PICK_IMAGES_MAX = "com.google.android.gms.provider.extra.PICK_IMAGES_MAX";

    static {
        k.Companion = new e(null);
    }

    public k() {
        super();
    }

    public Intent createIntent(Context context0, s s0) {
        Intent intent1;
        Intent intent0;
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s0, "input");
        e e0 = k.Companion;
        if(e0.isSystemPickerAvailable$activity_release()) {
            intent0 = new Intent("android.provider.action.PICK_IMAGES");
            intent0.setType(e0.getVisualMimeType$activity_release(s0.getMediaType()));
            return intent0;
        }
        if(e0.isSystemFallbackPickerAvailable$activity_release(context0)) {
            ResolveInfo resolveInfo0 = e0.getSystemFallbackPicker$activity_release(context0);
            if(resolveInfo0 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            ActivityInfo activityInfo0 = resolveInfo0.activityInfo;
            intent1 = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
            intent1.setClassName(activityInfo0.applicationInfo.packageName, activityInfo0.name);
            intent1.setType(e0.getVisualMimeType$activity_release(s0.getMediaType()));
            return intent1;
        }
        if(e0.isGmsPickerAvailable$activity_release(context0)) {
            ResolveInfo resolveInfo1 = e0.getGmsPicker$activity_release(context0);
            if(resolveInfo1 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            ActivityInfo activityInfo1 = resolveInfo1.activityInfo;
            intent1 = new Intent("com.google.android.gms.provider.action.PICK_IMAGES");
            intent1.setClassName(activityInfo1.applicationInfo.packageName, activityInfo1.name);
            intent1.setType(e0.getVisualMimeType$activity_release(s0.getMediaType()));
            return intent1;
        }
        intent0 = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent0.setType(e0.getVisualMimeType$activity_release(s0.getMediaType()));
        if(intent0.getType() == null) {
            intent0.setType("*/*");
            intent0.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
        }
        return intent0;
    }

    @Override  // j.b
    public Intent createIntent(Context context0, Object object0) {
        return this.createIntent(context0, ((s)object0));
    }

    public static final ResolveInfo getGmsPicker$activity_release(Context context0) {
        return k.Companion.getGmsPicker$activity_release(context0);
    }

    public final a getSynchronousResult(Context context0, s s0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s0, "input");
        return null;
    }

    @Override  // j.b
    public a getSynchronousResult(Context context0, Object object0) {
        return this.getSynchronousResult(context0, ((s)object0));
    }

    public static final ResolveInfo getSystemFallbackPicker$activity_release(Context context0) {
        return k.Companion.getSystemFallbackPicker$activity_release(context0);
    }

    public static final boolean isGmsPickerAvailable$activity_release(Context context0) {
        return k.Companion.isGmsPickerAvailable$activity_release(context0);
    }

    @SuppressLint({"ClassVerificationFailure", "NewApi"})
    @f
    public static final boolean isPhotoPickerAvailable() {
        return k.Companion.isPhotoPickerAvailable();
    }

    @SuppressLint({"ClassVerificationFailure", "NewApi"})
    public static final boolean isPhotoPickerAvailable(Context context0) {
        return k.Companion.isPhotoPickerAvailable(context0);
    }

    public static final boolean isSystemFallbackPickerAvailable$activity_release(Context context0) {
        return k.Companion.isSystemFallbackPickerAvailable$activity_release(context0);
    }

    @SuppressLint({"ClassVerificationFailure", "NewApi"})
    public static final boolean isSystemPickerAvailable$activity_release() {
        return k.Companion.isSystemPickerAvailable$activity_release();
    }

    public final Uri parseResult(int v, Intent intent0) {
        if(v != -1) {
            intent0 = null;
        }
        if(intent0 != null) {
            Uri uri0 = intent0.getData();
            return uri0 == null ? ((Uri)s0.firstOrNull(d.Companion.getClipDataUris$activity_release(intent0))) : uri0;
        }
        return null;
    }

    @Override  // j.b
    public Object parseResult(int v, Intent intent0) {
        return this.parseResult(v, intent0);
    }
}


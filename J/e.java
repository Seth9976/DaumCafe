package j;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Build.VERSION;
import androidx.core.view.N1;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class e {
    public e(s s0) {
        super();
    }

    public static void getACTION_SYSTEM_FALLBACK_PICK_IMAGES$annotations() {
    }

    public static void getEXTRA_SYSTEM_FALLBACK_PICK_IMAGES_MAX$annotations() {
    }

    public final ResolveInfo getGmsPicker$activity_release(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return context0.getPackageManager().resolveActivity(new Intent("com.google.android.gms.provider.action.PICK_IMAGES"), 0x110000);
    }

    public final ResolveInfo getSystemFallbackPicker$activity_release(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return context0.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 0x110000);
    }

    public final String getVisualMimeType$activity_release(j j0) {
        A.checkNotNullParameter(j0, "input");
        if(j0 instanceof g) {
            return "image/*";
        }
        if(j0 instanceof i) {
            return "video/*";
        }
        if(j0 instanceof h) {
            return ((h)j0).getMimeType();
        }
        if(!(j0 instanceof f)) {
            throw new NoWhenBranchMatchedException();
        }
        return null;
    }

    public final boolean isGmsPickerAvailable$activity_release(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return this.getGmsPicker$activity_release(context0) != null;
    }

    @SuppressLint({"ClassVerificationFailure", "NewApi"})
    @kotlin.f
    public final boolean isPhotoPickerAvailable() {
        return this.isSystemPickerAvailable$activity_release();
    }

    @SuppressLint({"ClassVerificationFailure", "NewApi"})
    public final boolean isPhotoPickerAvailable(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return this.isSystemPickerAvailable$activity_release() || this.isSystemFallbackPickerAvailable$activity_release(context0) || this.isGmsPickerAvailable$activity_release(context0);
    }

    public final boolean isSystemFallbackPickerAvailable$activity_release(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return this.getSystemFallbackPicker$activity_release(context0) != null;
    }

    @SuppressLint({"ClassVerificationFailure", "NewApi"})
    public final boolean isSystemPickerAvailable$activity_release() {
        return Build.VERSION.SDK_INT >= 33 || Build.VERSION.SDK_INT >= 30 && N1.a() >= 2;
    }
}


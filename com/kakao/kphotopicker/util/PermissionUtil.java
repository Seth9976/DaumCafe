package com.kakao.kphotopicker.util;

import Ab.c;
import Bb.m;
import U7.a;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build.VERSION;
import com.kakao.kphotopicker.R.string;
import com.kakao.kphotopicker.loader.GalleryType;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.G;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import l.s;
import s0.l;
import u0.h;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u00C6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u001F\u0010\t\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\t\u0010\nJ;\u0010\u0014\u001A\u00020\u00122\u0006\u0010\f\u001A\u00020\u000B2\f\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00060\r2\u0006\u0010\u0010\u001A\u00020\u000F2\f\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002\u00A2\u0006\u0004\b\u0014\u0010\u0015J\'\u0010\u0018\u001A\u00020\b2\u000E\u0010\u000E\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u00060\r2\u0006\u0010\u0017\u001A\u00020\u0016H\u0003\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u001D\u0010\u001C\u001A\b\u0012\u0004\u0012\u00020\u00060\r2\b\b\u0002\u0010\u001B\u001A\u00020\u001A\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u0015\u0010\u001F\u001A\u00020\u001E2\u0006\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\u0004\b\u001F\u0010 J#\u0010\t\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\f\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00060\r\u00A2\u0006\u0004\b\t\u0010!J3\u0010\"\u001A\u00020\b2\u0006\u0010\f\u001A\u00020\u000B2\u0006\u0010\u001B\u001A\u00020\u001A2\u0006\u0010\u0010\u001A\u00020\u000F2\f\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00120\u0011\u00A2\u0006\u0004\b\"\u0010#J9\u0010$\u001A\u00020\b2\u0006\u0010\f\u001A\u00020\u000B2\f\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00060\r2\u0006\u0010\u0010\u001A\u00020\u000F2\f\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00120\u0011\u00A2\u0006\u0004\b$\u0010%J%\u0010\u001F\u001A\u00020\u001E2\u000E\u0010\u000E\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u00060\r2\u0006\u0010\u0017\u001A\u00020\u0016\u00A2\u0006\u0004\b\u001F\u0010&JC\u0010*\u001A\u00020\u00122\u0006\u0010\u0005\u001A\u00020\u00042\b\b\u0001\u0010\'\u001A\u00020\u000F2\u0010\b\u0002\u0010(\u001A\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0010\b\u0002\u0010)\u001A\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u00A2\u0006\u0004\b*\u0010+J\u0015\u0010,\u001A\u00020\u00122\u0006\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\u0004\b,\u0010-J\u001F\u00101\u001A\u00020\u00122\u0006\u0010\f\u001A\u00020\u000B2\u0006\u0010.\u001A\u00020\u001EH\u0000\u00A2\u0006\u0004\b/\u00100\u00A8\u00062"}, d2 = {"Lcom/kakao/kphotopicker/util/PermissionUtil;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "permission", "", "checkPermission", "(Landroid/content/Context;Ljava/lang/String;)Z", "Landroid/app/Activity;", "activity", "", "permissions", "", "requestCode", "Lkotlin/Function0;", "Lkotlin/L;", "failGuideCallback", "requestPermissions", "(Landroid/app/Activity;[Ljava/lang/String;ILU7/a;)V", "", "grantResults", "isPartiallyGranted", "([Ljava/lang/String;[I)Z", "Lcom/kakao/kphotopicker/loader/GalleryType;", "galleryType", "getMediaPermissions", "(Lcom/kakao/kphotopicker/loader/GalleryType;)[Ljava/lang/String;", "Lcom/kakao/kphotopicker/util/MediaPermissionState;", "checkMediaPermissionState", "(Landroid/content/Context;)Lcom/kakao/kphotopicker/util/MediaPermissionState;", "(Landroid/content/Context;[Ljava/lang/String;)Z", "requestMediaPermission", "(Landroid/app/Activity;Lcom/kakao/kphotopicker/loader/GalleryType;ILU7/a;)Z", "requestPermission", "(Landroid/app/Activity;[Ljava/lang/String;ILU7/a;)Z", "([Ljava/lang/String;[I)Lcom/kakao/kphotopicker/util/MediaPermissionState;", "messageRes", "allowCallback", "deniedCallback", "showPermissionDialog", "(Landroid/content/Context;ILU7/a;LU7/a;)V", "goToPermissionSettings", "(Landroid/content/Context;)V", "state", "reRequestMediaPermissionWhenGranted$kphotopicker_release", "(Landroid/app/Activity;Lcom/kakao/kphotopicker/util/MediaPermissionState;)V", "reRequestMediaPermissionWhenGranted", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class PermissionUtil {
    public static final PermissionUtil INSTANCE;

    static {
        PermissionUtil.INSTANCE = new PermissionUtil();
    }

    private PermissionUtil() {
        super();
    }

    public final MediaPermissionState checkMediaPermissionState(Context context0) {
        A.checkNotNullParameter(context0, "context");
        int v = Build.VERSION.SDK_INT;
        if(v >= 33 && (this.checkPermission(context0, "android.permission.READ_MEDIA_IMAGES") || this.checkPermission(context0, "android.permission.READ_MEDIA_VIDEO"))) {
            return MediaPermissionState.GRANTED;
        }
        if(v >= 34 && this.checkPermission(context0, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
            return MediaPermissionState.PARTIALLY_GRANTED;
        }
        if(v >= 29 && this.checkPermission(context0, "android.permission.READ_EXTERNAL_STORAGE")) {
            return MediaPermissionState.GRANTED;
        }
        return this.checkPermission(context0, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}) ? MediaPermissionState.GRANTED : MediaPermissionState.DENIED;
    }

    public final MediaPermissionState checkMediaPermissionState(String[] arr_s, int[] arr_v) {
        A.checkNotNullParameter(arr_s, "permissions");
        A.checkNotNullParameter(arr_v, "grantResults");
        if(Build.VERSION.SDK_INT >= 34 && b0.contains(arr_s, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") && this.isPartiallyGranted(arr_s, arr_v)) {
            return MediaPermissionState.PARTIALLY_GRANTED;
        }
        int v = 0;
        while(v < arr_v.length) {
            if(arr_v[v] == 0) {
                ++v;
                continue;
            }
            return MediaPermissionState.DENIED;
        }
        return MediaPermissionState.GRANTED;
    }

    private final boolean checkPermission(Context context0, String s) {
        return h.checkSelfPermission(context0, s) == 0;
    }

    public final boolean checkPermission(Context context0, String[] arr_s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(arr_s, "permissions");
        boolean z = true;
        for(int v = 0; v < arr_s.length; ++v) {
            z = z && PermissionUtil.INSTANCE.checkPermission(context0, arr_s[v]);
        }
        return z;
    }

    public final String[] getMediaPermissions(GalleryType galleryType0) {
        A.checkNotNullParameter(galleryType0, "galleryType");
        int v = Build.VERSION.SDK_INT;
        if(v >= 34) {
            return (String[])G.plus(galleryType0.getMediaPermissions$kphotopicker_release(), "android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
        }
        if(v >= 33) {
            return new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"};
        }
        return v < 29 ? new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"} : new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
    }

    public static String[] getMediaPermissions$default(PermissionUtil permissionUtil0, GalleryType galleryType0, int v, Object object0) {
        if((v & 1) != 0) {
            galleryType0 = GalleryType.AllMedia;
        }
        return permissionUtil0.getMediaPermissions(galleryType0);
    }

    public final void goToPermissionSettings(Context context0) {
        A.checkNotNullParameter(context0, "context");
        Intent intent0 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent0.setData(Uri.fromParts("package", context0.getPackageName(), null));
        context0.startActivity(intent0);
    }

    private final boolean isPartiallyGranted(String[] arr_s, int[] arr_v) {
        Integer[] arr_integer = G.toTypedArray(arr_v);
        int v = Math.min(arr_s.length, arr_integer.length);
        ArrayList arrayList0 = new ArrayList(v);
        for(int v1 = 0; true; ++v1) {
            boolean z = true;
            if(v1 >= v) {
                break;
            }
            String s = arr_s[v1];
            int v2 = arr_integer[v1].intValue();
            if(!A.areEqual(s, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
                if(v2 != -1) {
                    z = false;
                }
            }
            else if(v2 != 0) {
                z = false;
            }
            arrayList0.add(Boolean.valueOf(z));
        }
        if(!arrayList0.isEmpty()) {
            for(Object object0: arrayList0) {
                if(!((Boolean)object0).booleanValue()) {
                    return false;
                }
                if(false) {
                    break;
                }
            }
        }
        return true;
    }

    public final void reRequestMediaPermissionWhenGranted$kphotopicker_release(Activity activity0, MediaPermissionState mediaPermissionState0) {
        A.checkNotNullParameter(activity0, "activity");
        A.checkNotNullParameter(mediaPermissionState0, "state");
        if(mediaPermissionState0 == MediaPermissionState.GRANTED) {
            l.requestPermissions(activity0, PermissionUtil.getMediaPermissions$default(this, null, 1, null), 0);
        }
    }

    public final boolean requestMediaPermission(Activity activity0, GalleryType galleryType0, int v, a a0) {
        A.checkNotNullParameter(activity0, "activity");
        A.checkNotNullParameter(galleryType0, "galleryType");
        A.checkNotNullParameter(a0, "failGuideCallback");
        if(this.checkMediaPermissionState(activity0).isGranted()) {
            return true;
        }
        this.requestPermissions(activity0, this.getMediaPermissions(galleryType0), v, a0);
        return false;
    }

    public final boolean requestPermission(Activity activity0, String[] arr_s, int v, a a0) {
        A.checkNotNullParameter(activity0, "activity");
        A.checkNotNullParameter(arr_s, "permissions");
        A.checkNotNullParameter(a0, "failGuideCallback");
        if(this.checkPermission(activity0, arr_s)) {
            return true;
        }
        this.requestPermissions(activity0, arr_s, v, a0);
        return false;
    }

    private final void requestPermissions(Activity activity0, String[] arr_s, int v, a a0) {
        ArrayList arrayList0 = new ArrayList();
        for(int v1 = 0; v1 < arr_s.length; ++v1) {
            String s = arr_s[v1];
            if(PermissionUtil.INSTANCE.checkPermission(activity0, s)) {
                s = null;
            }
            else if(l.shouldShowRequestPermissionRationale(activity0, s)) {
                s = null;
            }
            if(s != null) {
                arrayList0.add(s);
            }
        }
        if(!arrayList0.isEmpty()) {
            l.requestPermissions(activity0, ((String[])arrayList0.toArray(new String[0])), v);
            return;
        }
        a0.invoke();
    }

    public final void showPermissionDialog(Context context0, int v, a a0, a a1) {
        A.checkNotNullParameter(context0, "context");
        new s(context0).setMessage(v).setPositiveButton(string.kphotopicker_positive, new m(6, context0, a0)).setNegativeButton(string.kphotopicker_negative, new Rc.a(a1, 2)).setOnCancelListener(new c(a1, 1)).show();
    }

    public static void showPermissionDialog$default(PermissionUtil permissionUtil0, Context context0, int v, a a0, a a1, int v1, Object object0) {
        if((v1 & 4) != 0) {
            a0 = null;
        }
        if((v1 & 8) != 0) {
            a1 = null;
        }
        permissionUtil0.showPermissionDialog(context0, v, a0, a1);
    }

    private static final void showPermissionDialog$lambda$5(Context context0, a a0, DialogInterface dialogInterface0, int v) {
        A.checkNotNullParameter(context0, "$context");
        dialogInterface0.dismiss();
        PermissionUtil.INSTANCE.goToPermissionSettings(context0);
        if(a0 != null) {
            a0.invoke();
        }
    }

    private static final void showPermissionDialog$lambda$6(a a0, DialogInterface dialogInterface0, int v) {
        dialogInterface0.dismiss();
        if(a0 != null) {
            a0.invoke();
        }
    }

    private static final void showPermissionDialog$lambda$7(a a0, DialogInterface dialogInterface0) {
        if(a0 != null) {
            a0.invoke();
        }
    }
}


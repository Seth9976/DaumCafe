package net.daum.android.cafe.activity.photo;

import Ab.b;
import android.content.Context;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import xd.m;

public final class e {
    public static final int $stable;
    public static final e INSTANCE;

    static {
        e.INSTANCE = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static void a(Context context0, int v, c c0, String[] arr_s) {
        new m(context0, 0, 2, null).setTitle(v).setItems(arr_s, new b(c0, 13)).setOnCancelListener(new Ab.c(c0, 3)).show();
    }

    public static final void show(Context context0, int v, c c0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(c0, "callback");
        String[] arr_s = GetPhotoDialog.Item.Companion.getNames(context0);
        e.INSTANCE.getClass();
        e.a(context0, v, c0, arr_s);
    }

    public static final void show(Context context0, c c0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(c0, "callback");
        e.show$default(context0, 0, c0, 2, null);
    }

    public static void show$default(Context context0, int v, c c0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = Z0.GetPhotoDialog_title;
        }
        e.show(context0, v, c0);
    }

    public static final void showWithRandom(Context context0, int v, c c0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(c0, "callback");
        String[] arr_s = GetPhotoDialog.Item.Companion.getNamesWithRandom(context0);
        e.INSTANCE.getClass();
        e.a(context0, v, c0, arr_s);
    }

    public static final void showWithRandom(Context context0, c c0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(c0, "callback");
        e.showWithRandom$default(context0, 0, c0, 2, null);
    }

    public static void showWithRandom$default(Context context0, int v, c c0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = Z0.GetPhotoDialog_title;
        }
        e.showWithRandom(context0, v, c0);
    }

    public static final void showWithoutDelete(Context context0, int v, c c0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(c0, "callback");
        String[] arr_s = GetPhotoDialog.Item.Companion.getNamesWithoutDelete(context0);
        e.INSTANCE.getClass();
        e.a(context0, v, c0, arr_s);
    }

    public static final void showWithoutDelete(Context context0, c c0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(c0, "callback");
        e.showWithoutDelete$default(context0, 0, c0, 2, null);
    }

    public static void showWithoutDelete$default(Context context0, int v, c c0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = Z0.GetPhotoDialog_title;
        }
        e.showWithoutDelete(context0, v, c0);
    }
}


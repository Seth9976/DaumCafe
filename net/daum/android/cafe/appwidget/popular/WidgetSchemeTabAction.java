package net.daum.android.cafe.appwidget.popular;

import a1.f;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.glance.appwidget.action.a;
import androidx.glance.v;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\u0006\u0010\n\u001A\u00020\u000BH\u0096@¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/appwidget/popular/WidgetSchemeTabAction;", "Landroidx/glance/appwidget/action/ActionCallback;", "<init>", "()V", "onAction", "", "context", "Landroid/content/Context;", "glanceId", "Landroidx/glance/GlanceId;", "parameters", "Landroidx/glance/action/ActionParameters;", "(Landroid/content/Context;Landroidx/glance/GlanceId;Landroidx/glance/action/ActionParameters;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class WidgetSchemeTabAction implements a {
    public static final int $stable;

    public WidgetSchemeTabAction() {
        super();
    }

    @Override  // androidx.glance.appwidget.action.a
    public Object onAction(Context context0, v v0, f f0, d d0) {
        String s = (String)f0.get(new a1.d("daumcafe"));
        Intent intent0 = new Intent("android.intent.action.VIEW");
        intent0.setData(Uri.parse(s));
        intent0.setFlags(0x10000000);
        context0.startActivity(intent0);
        return L.INSTANCE;
    }
}


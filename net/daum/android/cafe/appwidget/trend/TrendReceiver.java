package net.daum.android.cafe.appwidget.trend;

import androidx.glance.appwidget.GlanceAppWidget;
import androidx.glance.appwidget.GlanceAppWidgetReceiver;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001A\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/appwidget/trend/TrendReceiver;", "Landroidx/glance/appwidget/GlanceAppWidgetReceiver;", "<init>", "()V", "glanceAppWidget", "Landroidx/glance/appwidget/GlanceAppWidget;", "getGlanceAppWidget", "()Landroidx/glance/appwidget/GlanceAppWidget;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public class TrendReceiver extends GlanceAppWidgetReceiver {
    public static final int $stable;
    public final TrendWidget b;

    static {
        TrendReceiver.$stable = GlanceAppWidgetReceiver.$stable | GlanceAppWidget.$stable;
    }

    public TrendReceiver() {
        super();
        this.b = new TrendWidget();
    }

    @Override  // androidx.glance.appwidget.GlanceAppWidgetReceiver
    public GlanceAppWidget getGlanceAppWidget() {
        return this.b;
    }
}


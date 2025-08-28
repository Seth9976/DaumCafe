package androidx.glance.appwidget;

import android.content.Intent;
import android.widget.RemoteViewsService.RemoteViewsFactory;
import android.widget.RemoteViewsService;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0002\n\u000BB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Landroidx/glance/appwidget/GlanceRemoteViewsService;", "Landroid/widget/RemoteViewsService;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Landroid/widget/RemoteViewsService$RemoteViewsFactory;", "onGetViewFactory", "(Landroid/content/Intent;)Landroid/widget/RemoteViewsService$RemoteViewsFactory;", "Companion", "androidx/glance/appwidget/X", "androidx/glance/appwidget/Y", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class GlanceRemoteViewsService extends RemoteViewsService {
    public static final int $stable = 0;
    public static final X Companion = null;
    public static final String EXTRA_SIZE_INFO = "androidx.glance.widget.extra.size_info";
    public static final String EXTRA_VIEW_ID = "androidx.glance.widget.extra.view_id";
    public static final String TAG = "GlanceRemoteViewService";
    public static final p0 b;

    static {
        GlanceRemoteViewsService.Companion = new X(null);
        GlanceRemoteViewsService.b = new p0();
    }

    public GlanceRemoteViewsService() {
        super();
    }

    @Override  // android.widget.RemoteViewsService
    public RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent0) {
        int v = intent0.getIntExtra("appWidgetId", -1);
        if(v == -1) {
            throw new IllegalStateException("No app widget id was present in the intent");
        }
        int v1 = intent0.getIntExtra("androidx.glance.widget.extra.view_id", -1);
        if(v1 == -1) {
            throw new IllegalStateException("No view id was present in the intent");
        }
        String s = intent0.getStringExtra("androidx.glance.widget.extra.size_info");
        if(s == null || s.length() == 0) {
            throw new IllegalStateException("No size info was present in the intent");
        }
        return new Y(this, v, v1, s);
    }
}


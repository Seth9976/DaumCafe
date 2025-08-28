package androidx.core.widget;

import android.content.Intent;
import android.widget.RemoteViewsService.RemoteViewsFactory;
import android.widget.RemoteViewsService;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0003\n\u000B\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Landroidx/core/widget/RemoteViewsCompatService;", "Landroid/widget/RemoteViewsService;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Landroid/widget/RemoteViewsService$RemoteViewsFactory;", "onGetViewFactory", "(Landroid/content/Intent;)Landroid/widget/RemoteViewsService$RemoteViewsFactory;", "Companion", "androidx/core/widget/D", "RemoteViewsCompatServiceData", "androidx/core/widget/F", "core-remoteviews_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class RemoteViewsCompatService extends RemoteViewsService {
    public static final D Companion;

    static {
        RemoteViewsCompatService.Companion = new D(null);
    }

    public RemoteViewsCompatService() {
        super();
    }

    @Override  // android.widget.RemoteViewsService
    public RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent0) {
        A.checkNotNullParameter(intent0, "intent");
        int v = intent0.getIntExtra("appWidgetId", -1);
        if(v == -1) {
            throw new IllegalStateException("No app widget id was present in the intent");
        }
        int v1 = intent0.getIntExtra("androidx.core.widget.extra.view_id", -1);
        if(v1 == -1) {
            throw new IllegalStateException("No view id was present in the intent");
        }
        return new F(this, v, v1);
    }
}


package androidx.core.widget;

import android.widget.RemoteViews.RemoteCollectionItems.Builder;
import android.widget.RemoteViews.RemoteCollectionItems;
import android.widget.RemoteViews;
import kotlin.jvm.internal.A;

public final class z {
    public static final z INSTANCE;

    static {
        z.INSTANCE = new z();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private final RemoteViews.RemoteCollectionItems a(B b0) {
        RemoteViews.RemoteCollectionItems.Builder remoteViews$RemoteCollectionItems$Builder0 = new RemoteViews.RemoteCollectionItems.Builder().setHasStableIds(b0.hasStableIds()).setViewTypeCount(b0.getViewTypeCount());
        int v = b0.getItemCount();
        for(int v1 = 0; v1 < v; ++v1) {
            remoteViews$RemoteCollectionItems$Builder0.addItem(b0.getItemId(v1), b0.getItemView(v1));
        }
        RemoteViews.RemoteCollectionItems remoteViews$RemoteCollectionItems0 = remoteViews$RemoteCollectionItems$Builder0.build();
        A.checkNotNullExpressionValue(remoteViews$RemoteCollectionItems0, "Builder()\n              …\n                .build()");
        return remoteViews$RemoteCollectionItems0;
    }

    public final void setRemoteAdapter(RemoteViews remoteViews0, int v, B b0) {
        A.checkNotNullParameter(remoteViews0, "remoteViews");
        A.checkNotNullParameter(b0, "items");
        remoteViews0.setRemoteAdapter(v, this.a(b0));
    }
}


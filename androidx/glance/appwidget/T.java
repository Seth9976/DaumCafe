package androidx.glance.appwidget;

import android.widget.RemoteViews.RemoteCollectionItems.Builder;
import android.widget.RemoteViews.RemoteCollectionItems;
import android.widget.RemoteViews;

public final class t {
    public static final t INSTANCE;

    static {
        t.INSTANCE = new t();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void setRemoteAdapter(RemoteViews remoteViews0, int v, o0 o00) {
        remoteViews0.setRemoteAdapter(v, this.toPlatformCollectionItems(o00));
    }

    public final RemoteViews.RemoteCollectionItems toPlatformCollectionItems(o0 o00) {
        RemoteViews.RemoteCollectionItems.Builder remoteViews$RemoteCollectionItems$Builder0 = new RemoteViews.RemoteCollectionItems.Builder().setHasStableIds(o00.hasStableIds()).setViewTypeCount(o00.getViewTypeCount());
        int v = o00.getItemCount();
        for(int v1 = 0; v1 < v; ++v1) {
            remoteViews$RemoteCollectionItems$Builder0.addItem(o00.getItemId(v1), o00.getItemView(v1));
        }
        return remoteViews$RemoteCollectionItems$Builder0.build();
    }
}


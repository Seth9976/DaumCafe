package android.support.v4.media;

import android.media.browse.MediaBrowser.SubscriptionCallback;
import android.os.Bundle;
import java.util.Collections;
import java.util.List;

public abstract class x extends MediaBrowser.SubscriptionCallback {
    public final z a;

    public x(z z0) {
        this.a = z0;
        super();
    }

    @Override  // android.media.browse.MediaBrowser$SubscriptionCallback
    public void onChildrenLoaded(String s, List list0) {
        List list4;
        z z0 = this.a;
        w w0 = z0.c == null ? null : ((w)z0.c.get());
        if(w0 == null) {
            z0.onChildrenLoaded(s, MediaBrowserCompat.MediaItem.fromMediaItemList(list0));
            return;
        }
        List list1 = MediaBrowserCompat.MediaItem.fromMediaItemList(list0);
        List list2 = w0.getCallbacks();
        List list3 = w0.getOptionsList();
        for(int v = 0; v < list2.size(); ++v) {
            Bundle bundle0 = (Bundle)list3.get(v);
            if(bundle0 == null) {
                z0.onChildrenLoaded(s, list1);
            }
            else {
                if(list1 == null) {
                    list4 = null;
                }
                else {
                    int v1 = bundle0.getInt("android.media.browse.extra.PAGE", -1);
                    int v2 = bundle0.getInt("android.media.browse.extra.PAGE_SIZE", -1);
                    if(v1 != -1 || v2 != -1) {
                        int v3 = v2 * v1;
                        int v4 = v3 + v2;
                        if(v1 < 0 || v2 < 1 || v3 >= list1.size()) {
                            list4 = Collections.emptyList();
                        }
                        else {
                            if(v4 > list1.size()) {
                                v4 = list1.size();
                            }
                            list4 = list1.subList(v3, v4);
                        }
                    }
                    else {
                        list4 = list1;
                    }
                }
                z0.onChildrenLoaded(s, list4, bundle0);
            }
        }
    }

    @Override  // android.media.browse.MediaBrowser$SubscriptionCallback
    public void onError(String s) {
        this.a.onError(s);
    }
}


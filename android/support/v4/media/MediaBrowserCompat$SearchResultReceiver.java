package android.support.v4.media;

import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.support.v4.media.session.E;
import android.support.v4.os.ResultReceiver;
import java.util.ArrayList;

class MediaBrowserCompat.SearchResultReceiver extends ResultReceiver {
    public final String e;
    public final Bundle f;
    public final u g;

    public MediaBrowserCompat.SearchResultReceiver(String s, Bundle bundle0, u u0, Handler handler0) {
        super(handler0);
        this.e = s;
        this.f = bundle0;
        this.g = u0;
    }

    @Override  // android.support.v4.os.ResultReceiver
    public final void a(int v, Bundle bundle0) {
        if(bundle0 != null) {
            bundle0 = E.unparcelWithClassLoader(bundle0);
        }
        Bundle bundle1 = this.f;
        String s = this.e;
        u u0 = this.g;
        if(v == 0 && bundle0 != null && bundle0.containsKey("search_results")) {
            Parcelable[] arr_parcelable = bundle0.getParcelableArray("search_results");
            if(arr_parcelable != null) {
                ArrayList arrayList0 = new ArrayList();
                for(int v1 = 0; v1 < arr_parcelable.length; ++v1) {
                    arrayList0.add(((MediaBrowserCompat.MediaItem)arr_parcelable[v1]));
                }
                u0.onSearchResult(s, bundle1, arrayList0);
                return;
            }
            u0.onError(s, bundle1);
            return;
        }
        u0.onError(s, bundle1);
    }
}


package androidx.compose.foundation.content.internal;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import androidx.compose.ui.draganddrop.b;
import androidx.compose.ui.draganddrop.i;
import androidx.compose.ui.node.j;
import androidx.compose.ui.node.l;
import androidx.compose.ui.v;
import androidx.core.view.x;
import kotlin.jvm.internal.A;

public abstract class a {
    public static final void dragAndDropRequestPermission(j j0, b b0) {
        Activity activity0;
        ClipData clipData0 = i.toAndroidDragEvent(b0).getClipData();
        int v = clipData0.getItemCount();
        for(int v1 = 0; v1 < v; ++v1) {
            Uri uri0 = clipData0.getItemAt(v1).getUri();
            if(uri0 != null && A.areEqual(uri0.getScheme(), "content")) {
                if(((v)j0).getNode().isAttached()) {
                    for(Context context0 = l.requireView(((v)j0)).getContext(); true; context0 = ((ContextWrapper)context0).getBaseContext()) {
                        activity0 = null;
                        if(!(context0 instanceof ContextWrapper)) {
                            break;
                        }
                        if(context0 instanceof Activity) {
                            activity0 = (Activity)context0;
                            break;
                        }
                    }
                    if(activity0 == null) {
                        return;
                    }
                    x.request(activity0, i.toAndroidDragEvent(b0));
                }
                return;
            }
        }
    }
}


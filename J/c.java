package j;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class c {
    public c(s s0) {
        super();
    }

    public final List getClipDataUris$activity_release(Intent intent0) {
        A.checkNotNullParameter(intent0, "<this>");
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        Uri uri0 = intent0.getData();
        if(uri0 != null) {
            linkedHashSet0.add(uri0);
        }
        ClipData clipData0 = intent0.getClipData();
        if(clipData0 == null && linkedHashSet0.isEmpty()) {
            return h0.emptyList();
        }
        if(clipData0 != null) {
            int v = clipData0.getItemCount();
            for(int v1 = 0; v1 < v; ++v1) {
                Uri uri1 = clipData0.getItemAt(v1).getUri();
                if(uri1 != null) {
                    linkedHashSet0.add(uri1);
                }
            }
        }
        return new ArrayList(linkedHashSet0);
    }
}


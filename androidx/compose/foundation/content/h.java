package androidx.compose.foundation.content;

import U7.l;
import android.content.ClipData.Item;
import android.content.ClipData;
import android.content.ClipDescription;
import androidx.compose.ui.platform.r;
import androidx.compose.ui.platform.v0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public abstract class h {
    public static final g consume(g g0, l l0) {
        ClipData clipData0 = g0.getClipEntry().getClipData();
        if(clipData0.getItemCount() == 1) {
            return ((Boolean)l0.invoke(clipData0.getItemAt(0))).booleanValue() ? null : g0;
        }
        int v2 = clipData0.getItemCount();
        Collection collection0 = null;
        for(int v = 0; v < v2; ++v) {
            ClipData.Item clipData$Item0 = clipData0.getItemAt(v);
            if(!((Boolean)l0.invoke(clipData$Item0)).booleanValue()) {
                if(collection0 == null) {
                    collection0 = new ArrayList();
                }
                ((List)collection0).add(clipData$Item0);
            }
        }
        if(collection0 != null && !collection0.isEmpty()) {
            if(((List)collection0).size() == clipData0.getItemCount()) {
                return g0;
            }
            ClipDescription clipDescription0 = new ClipDescription(g0.getClipMetadata().getClipDescription());
            ClipData clipData1 = new ClipData(clipDescription0, ((ClipData.Item)s0.first(((List)collection0))));
            int v3 = ((List)collection0).size();
            for(int v1 = 1; v1 < v3; ++v1) {
                clipData1.addItem(((ClipData.Item)((List)collection0).get(v1)));
            }
            return new g(r.toClipEntry(clipData1), r.toClipMetadata(clipDescription0), g0.getSource-kB6V9T0(), g0.getPlatformTransferableContent(), null);
        }
        return null;
    }

    public static final boolean hasMediaType(g g0, b b0) {
        return g0.getClipMetadata().getClipDescription().hasMimeType(b0.getRepresentation());
    }

    public static final String readPlainText(v0 v00) {
        int v = v00.getClipData().getItemCount();
        boolean z = false;
        for(int v2 = 0; v2 < v; ++v2) {
            z = z || v00.getClipData().getItemAt(v2).getText() != null;
        }
        if(z) {
            StringBuilder stringBuilder0 = new StringBuilder();
            int v3 = v00.getClipData().getItemCount();
            boolean z1 = false;
            for(int v1 = 0; v1 < v3; ++v1) {
                CharSequence charSequence0 = v00.getClipData().getItemAt(v1).getText();
                if(charSequence0 != null) {
                    if(z1) {
                        stringBuilder0.append("\n");
                    }
                    stringBuilder0.append(charSequence0);
                    z1 = true;
                }
            }
            String s = stringBuilder0.toString();
            A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
            return s;
        }
        return null;
    }
}


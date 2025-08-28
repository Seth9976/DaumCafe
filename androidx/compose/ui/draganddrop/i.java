package androidx.compose.ui.draganddrop;

import O.j;
import android.content.ClipDescription;
import android.view.DragEvent;
import java.util.Set;
import kotlin.collections.S0;
import kotlin.collections.T0;

public abstract class i {
    public static final long getPositionInRoot(b b0) {
        return j.Offset(b0.getDragEvent$ui_release().getX(), b0.getDragEvent$ui_release().getY());
    }

    public static final Set mimeTypes(b b0) {
        ClipDescription clipDescription0 = b0.getDragEvent$ui_release().getClipDescription();
        if(clipDescription0 == null) {
            return T0.emptySet();
        }
        Set set0 = S0.createSetBuilder(clipDescription0.getMimeTypeCount());
        int v = clipDescription0.getMimeTypeCount();
        for(int v1 = 0; v1 < v; ++v1) {
            set0.add(clipDescription0.getMimeType(v1));
        }
        return S0.build(set0);
    }

    public static final DragEvent toAndroidDragEvent(b b0) {
        return b0.getDragEvent$ui_release();
    }
}


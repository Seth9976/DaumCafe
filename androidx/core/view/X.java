package androidx.core.view;

import android.app.Activity;
import android.view.DragAndDropPermissions;
import android.view.DragEvent;

public final class x {
    public final DragAndDropPermissions a;

    public x(DragAndDropPermissions dragAndDropPermissions0) {
        super();
        this.a = dragAndDropPermissions0;
    }

    public void release() {
        w.a(this.a);
    }

    public static x request(Activity activity0, DragEvent dragEvent0) {
        DragAndDropPermissions dragAndDropPermissions0 = w.b(activity0, dragEvent0);
        return dragAndDropPermissions0 == null ? null : new x(dragAndDropPermissions0);
    }
}


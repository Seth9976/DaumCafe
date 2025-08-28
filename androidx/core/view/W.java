package androidx.core.view;

import android.app.Activity;
import android.view.DragAndDropPermissions;
import android.view.DragEvent;

public abstract class w {
    public static void a(DragAndDropPermissions dragAndDropPermissions0) {
        dragAndDropPermissions0.release();
    }

    public static DragAndDropPermissions b(Activity activity0, DragEvent dragEvent0) {
        return activity0.requestDragAndDropPermissions(dragEvent0);
    }
}


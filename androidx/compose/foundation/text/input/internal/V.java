package androidx.compose.foundation.text.input.internal;

import android.graphics.RectF;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import java.util.List;
import java.util.Set;

public abstract class v {
    public static boolean A(Object object0) {
        return object0 instanceof RemoveSpaceGesture;
    }

    public static Class B() {
        return InsertGesture.class;
    }

    public static boolean C(Object object0) {
        return object0 instanceof JoinOrSplitGesture;
    }

    public static Class D() {
        return RemoveSpaceGesture.class;
    }

    public static int a(DeleteGesture deleteGesture0) {
        return deleteGesture0.getGranularity();
    }

    public static int b(SelectGesture selectGesture0) {
        return selectGesture0.getGranularity();
    }

    public static RectF c(DeleteGesture deleteGesture0) {
        return deleteGesture0.getDeletionArea();
    }

    public static RectF d(SelectGesture selectGesture0) {
        return selectGesture0.getSelectionArea();
    }

    public static RectF e(SelectRangeGesture selectRangeGesture0) {
        return selectRangeGesture0.getSelectionStartArea();
    }

    public static DeleteGesture f(Object object0) [...] // Inlined contents

    public static DeleteRangeGesture g(Object object0) [...] // Inlined contents

    public static InsertGesture h(Object object0) [...] // Inlined contents

    public static JoinOrSplitGesture i(Object object0) [...] // Inlined contents

    public static RemoveSpaceGesture j(Object object0) [...] // Inlined contents

    public static SelectRangeGesture k(Object object0) [...] // Inlined contents

    public static Class l() {
        return SelectGesture.class;
    }

    public static void n(EditorInfo editorInfo0, List list0) {
        editorInfo0.setSupportedHandwritingGestures(list0);
    }

    public static void o(EditorInfo editorInfo0, Set set0) {
        editorInfo0.setSupportedHandwritingGesturePreviews(set0);
    }

    public static boolean q(Object object0) {
        return object0 instanceof DeleteGesture;
    }

    public static RectF r(SelectRangeGesture selectRangeGesture0) {
        return selectRangeGesture0.getSelectionEndArea();
    }

    public static Class s() {
        return SelectRangeGesture.class;
    }

    public static boolean u(Object object0) {
        return object0 instanceof SelectRangeGesture;
    }

    public static Class v() {
        return DeleteRangeGesture.class;
    }

    public static boolean w(Object object0) {
        return object0 instanceof DeleteRangeGesture;
    }

    public static Class x() {
        return DeleteGesture.class;
    }

    public static boolean y(Object object0) {
        return object0 instanceof InsertGesture;
    }

    public static Class z() {
        return JoinOrSplitGesture.class;
    }
}


package androidx.core.view;

import android.view.View;
import android.view.autofill.AutofillId;
import java.util.Collection;

public abstract class y0 {
    public static void a(View view0, Collection collection0, int v) {
        view0.addKeyboardNavigationClusters(collection0, v);
    }

    public static int b(View view0) {
        return view0.getImportantForAutofill();
    }

    public static int c(View view0) {
        return view0.getNextClusterForwardId();
    }

    public static boolean d(View view0) {
        return view0.hasExplicitFocusable();
    }

    public static boolean e(View view0) {
        return view0.isFocusedByDefault();
    }

    public static boolean f(View view0) {
        return view0.isImportantForAutofill();
    }

    public static boolean g(View view0) {
        return view0.isKeyboardNavigationCluster();
    }

    public static AutofillId getAutofillId(View view0) {
        return view0.getAutofillId();
    }

    public static View h(View view0, View view1, int v) {
        return view0.keyboardNavigationClusterSearch(view1, v);
    }

    public static boolean i(View view0) {
        return view0.restoreDefaultFocus();
    }

    public static void j(View view0, String[] arr_s) {
        view0.setAutofillHints(arr_s);
    }

    public static void k(View view0, boolean z) {
        view0.setFocusedByDefault(z);
    }

    public static void l(View view0, int v) {
        view0.setImportantForAutofill(v);
    }

    public static void m(View view0, boolean z) {
        view0.setKeyboardNavigationCluster(z);
    }

    public static void n(View view0, int v) {
        view0.setNextClusterForwardId(v);
    }

    public static void o(View view0, CharSequence charSequence0) {
        view0.setTooltipText(charSequence0);
    }
}


package Z0;

import Bd.e;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.A0;
import androidx.fragment.app.J;
import androidx.fragment.app.strictmode.FragmentReuseViolation;
import androidx.fragment.app.strictmode.FragmentStrictMode.Flag;
import androidx.fragment.app.strictmode.FragmentTagUsageViolation;
import androidx.fragment.app.strictmode.GetRetainInstanceUsageViolation;
import androidx.fragment.app.strictmode.GetTargetFragmentRequestCodeUsageViolation;
import androidx.fragment.app.strictmode.GetTargetFragmentUsageViolation;
import androidx.fragment.app.strictmode.SetRetainInstanceUsageViolation;
import androidx.fragment.app.strictmode.SetTargetFragmentUsageViolation;
import androidx.fragment.app.strictmode.SetUserVisibleHintViolation;
import androidx.fragment.app.strictmode.Violation;
import androidx.fragment.app.strictmode.WrongFragmentContainerViolation;
import androidx.fragment.app.strictmode.WrongNestedHierarchyViolation;
import java.util.Set;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public final class d {
    public static final d INSTANCE;
    public static c a;

    static {
        d.INSTANCE = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
        d.a = c.LAX;
    }

    public static c a(J j0) {
        while(j0 != null) {
            if(j0.isAdded()) {
                A0 a00 = j0.getParentFragmentManager();
                A.checkNotNullExpressionValue(a00, "declaringFragment.parentFragmentManager");
                if(a00.getStrictModePolicy() != null) {
                    c c0 = a00.getStrictModePolicy();
                    A.checkNotNull(c0);
                    return c0;
                }
            }
            j0 = j0.getParentFragment();
        }
        return d.a;
    }

    public static void b(c c0, Violation violation0) {
        J j0 = violation0.getFragment();
        String s = j0.getClass().getName();
        if(c0.getFlags$fragment_release().contains(FragmentStrictMode.Flag.PENALTY_LOG)) {
            Log.d("FragmentStrictMode", "Policy violation in " + s, violation0);
        }
        if(c0.getFlags$fragment_release().contains(FragmentStrictMode.Flag.PENALTY_DEATH)) {
            e e0 = new e(s, violation0);
            if(j0.isAdded()) {
                Handler handler0 = j0.getParentFragmentManager().getHost().getHandler();
                if(!A.areEqual(handler0.getLooper(), Looper.myLooper())) {
                    handler0.post(e0);
                    return;
                }
                e0.run();
                throw null;
            }
            e0.run();
            throw null;
        }
    }

    public static void c(Violation violation0) {
        if(A0.isLoggingEnabled(3)) {
            Log.d("FragmentManager", "StrictMode violation in " + violation0.getFragment().getClass().getName(), violation0);
        }
    }

    public static boolean d(c c0, Class class0, Class class1) {
        Set set0 = (Set)c0.getMAllowedViolations$fragment_release().get(class0.getName());
        if(set0 == null) {
            return true;
        }
        return A.areEqual(class1.getSuperclass(), Violation.class) || !s0.contains(set0, class1.getSuperclass()) ? !set0.contains(class1) : false;
    }

    public final c getDefaultPolicy() {
        return d.a;
    }

    public static final void onFragmentReuse(J j0, String s) {
        A.checkNotNullParameter(j0, "fragment");
        A.checkNotNullParameter(s, "previousFragmentId");
        FragmentReuseViolation fragmentReuseViolation0 = new FragmentReuseViolation(j0, s);
        d.INSTANCE.getClass();
        d.c(fragmentReuseViolation0);
        c c0 = d.a(j0);
        if(c0.getFlags$fragment_release().contains(FragmentStrictMode.Flag.DETECT_FRAGMENT_REUSE) && d.d(c0, j0.getClass(), FragmentReuseViolation.class)) {
            d.b(c0, fragmentReuseViolation0);
        }
    }

    public static final void onFragmentTagUsage(J j0, ViewGroup viewGroup0) {
        A.checkNotNullParameter(j0, "fragment");
        FragmentTagUsageViolation fragmentTagUsageViolation0 = new FragmentTagUsageViolation(j0, viewGroup0);
        d.INSTANCE.getClass();
        d.c(fragmentTagUsageViolation0);
        c c0 = d.a(j0);
        if(c0.getFlags$fragment_release().contains(FragmentStrictMode.Flag.DETECT_FRAGMENT_TAG_USAGE) && d.d(c0, j0.getClass(), FragmentTagUsageViolation.class)) {
            d.b(c0, fragmentTagUsageViolation0);
        }
    }

    public static final void onGetRetainInstanceUsage(J j0) {
        A.checkNotNullParameter(j0, "fragment");
        GetRetainInstanceUsageViolation getRetainInstanceUsageViolation0 = new GetRetainInstanceUsageViolation(j0);
        d.INSTANCE.getClass();
        d.c(getRetainInstanceUsageViolation0);
        c c0 = d.a(j0);
        if(c0.getFlags$fragment_release().contains(FragmentStrictMode.Flag.DETECT_RETAIN_INSTANCE_USAGE) && d.d(c0, j0.getClass(), GetRetainInstanceUsageViolation.class)) {
            d.b(c0, getRetainInstanceUsageViolation0);
        }
    }

    public static final void onGetTargetFragmentRequestCodeUsage(J j0) {
        A.checkNotNullParameter(j0, "fragment");
        GetTargetFragmentRequestCodeUsageViolation getTargetFragmentRequestCodeUsageViolation0 = new GetTargetFragmentRequestCodeUsageViolation(j0);
        d.INSTANCE.getClass();
        d.c(getTargetFragmentRequestCodeUsageViolation0);
        c c0 = d.a(j0);
        if(c0.getFlags$fragment_release().contains(FragmentStrictMode.Flag.DETECT_TARGET_FRAGMENT_USAGE) && d.d(c0, j0.getClass(), GetTargetFragmentRequestCodeUsageViolation.class)) {
            d.b(c0, getTargetFragmentRequestCodeUsageViolation0);
        }
    }

    public static final void onGetTargetFragmentUsage(J j0) {
        A.checkNotNullParameter(j0, "fragment");
        GetTargetFragmentUsageViolation getTargetFragmentUsageViolation0 = new GetTargetFragmentUsageViolation(j0);
        d.INSTANCE.getClass();
        d.c(getTargetFragmentUsageViolation0);
        c c0 = d.a(j0);
        if(c0.getFlags$fragment_release().contains(FragmentStrictMode.Flag.DETECT_TARGET_FRAGMENT_USAGE) && d.d(c0, j0.getClass(), GetTargetFragmentUsageViolation.class)) {
            d.b(c0, getTargetFragmentUsageViolation0);
        }
    }

    public final void onPolicyViolation(Violation violation0) {
        A.checkNotNullParameter(violation0, "violation");
        d.c(violation0);
        J j0 = violation0.getFragment();
        c c0 = d.a(j0);
        if(d.d(c0, j0.getClass(), violation0.getClass())) {
            d.b(c0, violation0);
        }
    }

    public static final void onSetRetainInstanceUsage(J j0) {
        A.checkNotNullParameter(j0, "fragment");
        SetRetainInstanceUsageViolation setRetainInstanceUsageViolation0 = new SetRetainInstanceUsageViolation(j0);
        d.INSTANCE.getClass();
        d.c(setRetainInstanceUsageViolation0);
        c c0 = d.a(j0);
        if(c0.getFlags$fragment_release().contains(FragmentStrictMode.Flag.DETECT_RETAIN_INSTANCE_USAGE) && d.d(c0, j0.getClass(), SetRetainInstanceUsageViolation.class)) {
            d.b(c0, setRetainInstanceUsageViolation0);
        }
    }

    public static final void onSetTargetFragmentUsage(J j0, J j1, int v) {
        A.checkNotNullParameter(j0, "violatingFragment");
        A.checkNotNullParameter(j1, "targetFragment");
        SetTargetFragmentUsageViolation setTargetFragmentUsageViolation0 = new SetTargetFragmentUsageViolation(j0, j1, v);
        d.INSTANCE.getClass();
        d.c(setTargetFragmentUsageViolation0);
        c c0 = d.a(j0);
        if(c0.getFlags$fragment_release().contains(FragmentStrictMode.Flag.DETECT_TARGET_FRAGMENT_USAGE) && d.d(c0, j0.getClass(), SetTargetFragmentUsageViolation.class)) {
            d.b(c0, setTargetFragmentUsageViolation0);
        }
    }

    public static final void onSetUserVisibleHint(J j0, boolean z) {
        A.checkNotNullParameter(j0, "fragment");
        SetUserVisibleHintViolation setUserVisibleHintViolation0 = new SetUserVisibleHintViolation(j0, z);
        d.INSTANCE.getClass();
        d.c(setUserVisibleHintViolation0);
        c c0 = d.a(j0);
        if(c0.getFlags$fragment_release().contains(FragmentStrictMode.Flag.DETECT_SET_USER_VISIBLE_HINT) && d.d(c0, j0.getClass(), SetUserVisibleHintViolation.class)) {
            d.b(c0, setUserVisibleHintViolation0);
        }
    }

    public static final void onWrongFragmentContainer(J j0, ViewGroup viewGroup0) {
        A.checkNotNullParameter(j0, "fragment");
        A.checkNotNullParameter(viewGroup0, "container");
        WrongFragmentContainerViolation wrongFragmentContainerViolation0 = new WrongFragmentContainerViolation(j0, viewGroup0);
        d.INSTANCE.getClass();
        d.c(wrongFragmentContainerViolation0);
        c c0 = d.a(j0);
        if(c0.getFlags$fragment_release().contains(FragmentStrictMode.Flag.DETECT_WRONG_FRAGMENT_CONTAINER) && d.d(c0, j0.getClass(), WrongFragmentContainerViolation.class)) {
            d.b(c0, wrongFragmentContainerViolation0);
        }
    }

    public static final void onWrongNestedHierarchy(J j0, J j1, int v) {
        A.checkNotNullParameter(j0, "fragment");
        A.checkNotNullParameter(j1, "expectedParentFragment");
        WrongNestedHierarchyViolation wrongNestedHierarchyViolation0 = new WrongNestedHierarchyViolation(j0, j1, v);
        d.INSTANCE.getClass();
        d.c(wrongNestedHierarchyViolation0);
        c c0 = d.a(j0);
        if(c0.getFlags$fragment_release().contains(FragmentStrictMode.Flag.DETECT_WRONG_NESTED_HIERARCHY) && d.d(c0, j0.getClass(), WrongNestedHierarchyViolation.class)) {
            d.b(c0, wrongNestedHierarchyViolation0);
        }
    }

    public final void setDefaultPolicy(c c0) {
        A.checkNotNullParameter(c0, "<set-?>");
        d.a = c0;
    }
}


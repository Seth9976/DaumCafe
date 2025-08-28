package net.daum.android.cafe.extension;

import U7.l;
import android.content.Context;
import android.content.res.Resources.NotFoundException;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.CheckBox;
import androidx.core.view.N1;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.reflect.d;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.util.q0;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.v5.presentation.screen.view.CafeSwitchComposeView;

public abstract class j {
    public static final void applyAccessibilityInfo(View view0, d d0, l l0, String s, Integer integer0, List list0, Boolean boolean0) {
        A.checkNotNullParameter(view0, "<this>");
        A.checkNotNullParameter(d0, "kClazz");
        view0.setAccessibilityDelegate(new i(view0, d0, l0, s, integer0, list0, boolean0));
    }

    public static void applyAccessibilityInfo$default(View view0, d d0, l l0, String s, Integer integer0, List list0, Boolean boolean0, int v, Object object0) {
        if((v & 1) != 0) {
            d0 = G.getOrCreateKotlinClass(view0.getClass());
        }
        j.applyAccessibilityInfo(view0, d0, ((v & 2) == 0 ? l0 : null), ((v & 4) == 0 ? s : null), ((v & 8) == 0 ? integer0 : null), ((v & 16) == 0 ? list0 : null), ((v & 0x20) == 0 ? boolean0 : null));
    }

    public static final String getCheckedString(CheckBox checkBox0) {
        A.checkNotNullParameter(checkBox0, "<this>");
        String s = checkBox0.getContext().getString((checkBox0.isChecked() ? Z0.acc_selected : Z0.acc_not_selected));
        A.checkNotNullExpressionValue(s, "getString(...)");
        return s;
    }

    public static final String getCheckedString(CafeSwitchComposeView cafeSwitchComposeView0) {
        A.checkNotNullParameter(cafeSwitchComposeView0, "<this>");
        String s = cafeSwitchComposeView0.getContext().getString((cafeSwitchComposeView0.getChecked() ? Z0.acc_selected : Z0.acc_not_selected));
        A.checkNotNullExpressionValue(s, "getString(...)");
        return s;
    }

    public static final boolean isAccessibilityEnabled(Context context0) {
        A.checkNotNullParameter(context0, "<this>");
        Object object0 = context0.getSystemService("accessibility");
        AccessibilityManager accessibilityManager0 = object0 instanceof AccessibilityManager ? ((AccessibilityManager)object0) : null;
        if(accessibilityManager0 != null && accessibilityManager0.isEnabled()) {
            List list0 = accessibilityManager0.getEnabledAccessibilityServiceList(1);
            A.checkNotNull(list0);
            return !list0.isEmpty();
        }
        return false;
    }

    public static final void setContentDescriptionWith(View view0, int v, Object[] arr_object) {
        String s;
        A.checkNotNullParameter(view0, "<this>");
        A.checkNotNullParameter(arr_object, "args");
        try {
            s = "";
            s = view0.getResources().getString(v, Arrays.copyOf(arr_object, arr_object.length));
        }
        catch(Resources.NotFoundException unused_ex) {
        }
        A.checkNotNull(s);
        view0.setContentDescription(s);
    }

    public static final void setContentDescriptionWith(View view0, String s, Object[] arr_object) {
        String s1;
        A.checkNotNullParameter(view0, "<this>");
        A.checkNotNullParameter(s, "template");
        A.checkNotNullParameter(arr_object, "args");
        try {
            Object[] arr_object1 = Arrays.copyOf(arr_object, arr_object.length);
            s1 = String.format(s, Arrays.copyOf(arr_object1, arr_object1.length));
            A.checkNotNullExpressionValue(s1, "format(...)");
        }
        catch(Resources.NotFoundException unused_ex) {
            s1 = "";
        }
        view0.setContentDescription(s1);
    }

    public static final void showAccessibilityMessage(Context context0, String s) {
        A.checkNotNullParameter(context0, "<this>");
        A.checkNotNullParameter(s, "message");
        Object object0 = context0.getSystemService("accessibility");
        AccessibilityManager accessibilityManager0 = null;
        AccessibilityManager accessibilityManager1 = object0 instanceof AccessibilityManager ? ((AccessibilityManager)object0) : null;
        if(accessibilityManager1 != null) {
            if(accessibilityManager1.isEnabled()) {
                accessibilityManager0 = accessibilityManager1;
            }
            if(accessibilityManager0 != null) {
                AccessibilityEvent accessibilityEvent0 = q0.isROrAbove() ? N1.i() : AccessibilityEvent.obtain();
                accessibilityEvent0.setEventType(0x4000);
                accessibilityEvent0.getText().add(s);
                accessibilityManager0.sendAccessibilityEvent(accessibilityEvent0);
            }
        }
    }

    public static final void showToastForAccessibility(View view0, String s) {
        A.checkNotNullParameter(view0, "<this>");
        A.checkNotNullParameter(s, "msg");
        Context context0 = view0.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        if(j.isAccessibilityEnabled(context0)) {
            x0.showToast(view0.getContext(), s);
        }
    }
}


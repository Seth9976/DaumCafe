package net.daum.android.cafe.extension;

import U7.l;
import android.content.res.Resources.NotFoundException;
import android.os.Bundle;
import android.view.View.AccessibilityDelegate;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.d;

public final class i extends View.AccessibilityDelegate {
    public final d a;
    public final Boolean b;
    public final l c;
    public final String d;
    public final Integer e;
    public final List f;
    public final View g;

    public i(View view0, d d0, l l0, String s, Integer integer0, List list0, Boolean boolean0) {
        this.a = d0;
        this.b = boolean0;
        this.c = l0;
        this.d = s;
        this.e = integer0;
        this.f = list0;
        this.g = view0;
        super();
    }

    @Override  // android.view.View$AccessibilityDelegate
    public void onInitializeAccessibilityNodeInfo(View view0, AccessibilityNodeInfo accessibilityNodeInfo0) {
        A.checkNotNullParameter(view0, "host");
        A.checkNotNullParameter(accessibilityNodeInfo0, "info");
        super.onInitializeAccessibilityNodeInfo(view0, accessibilityNodeInfo0);
        accessibilityNodeInfo0.setClassName(this.a.getQualifiedName());
        if(A.areEqual(this.b, Boolean.FALSE)) {
            accessibilityNodeInfo0.setSelected(false);
        }
        l l0 = this.c;
        if(l0 != null) {
            accessibilityNodeInfo0.setText(((CharSequence)l0.invoke(view0)));
        }
        String s = this.d;
        if(s != null) {
            accessibilityNodeInfo0.setHintText(s);
        }
        View view1 = this.g;
        Integer integer0 = this.e;
        if(integer0 != null) {
            try {
                String s1 = view1.getResources().getString(((int)integer0));
                A.checkNotNullExpressionValue(s1, "getString(...)");
                accessibilityNodeInfo0.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, s1));
            }
            catch(Resources.NotFoundException resources$NotFoundException0) {
                resources$NotFoundException0.printStackTrace();
            }
        }
        List list0 = this.f;
        if(list0 != null) {
            for(Object object0: list0) {
                accessibilityNodeInfo0.addAction(new AccessibilityNodeInfo.AccessibilityAction(((net.daum.android.cafe.extension.l)object0).getActionIdRes(), view1.getContext().getString(((net.daum.android.cafe.extension.l)object0).getActionNameRes())));
            }
        }
    }

    @Override  // android.view.View$AccessibilityDelegate
    public boolean performAccessibilityAction(View view0, int v, Bundle bundle0) {
        A.checkNotNullParameter(view0, "host");
        List list0 = this.f;
        if(list0 != null) {
            Object object0 = null;
            for(Object object1: list0) {
                if(((net.daum.android.cafe.extension.l)object1).getActionIdRes() == v) {
                    object0 = object1;
                    break;
                }
            }
            if(((net.daum.android.cafe.extension.l)object0) != null) {
                ((net.daum.android.cafe.extension.l)object0).getAction().invoke();
                return true;
            }
        }
        return super.performAccessibilityAction(view0, v, bundle0);
    }
}


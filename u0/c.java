package U0;

import G0.m;
import G0.u;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.G0;
import androidx.core.view.b;
import androidx.drawerlayout.widget.DrawerLayout;
import java.util.List;

public final class c extends b {
    public final Rect d;
    public final DrawerLayout e;

    public c(DrawerLayout drawerLayout0) {
        this.e = drawerLayout0;
        super();
        this.d = new Rect();
    }

    @Override  // androidx.core.view.b
    public boolean dispatchPopulateAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
        if(accessibilityEvent0.getEventType() == 0x20) {
            List list0 = accessibilityEvent0.getText();
            DrawerLayout drawerLayout0 = this.e;
            View view1 = drawerLayout0.e();
            if(view1 != null) {
                CharSequence charSequence0 = drawerLayout0.getDrawerTitle(drawerLayout0.f(view1));
                if(charSequence0 != null) {
                    list0.add(charSequence0);
                }
            }
            return true;
        }
        return super.dispatchPopulateAccessibilityEvent(view0, accessibilityEvent0);
    }

    @Override  // androidx.core.view.b
    public void onInitializeAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
        super.onInitializeAccessibilityEvent(view0, accessibilityEvent0);
        accessibilityEvent0.setClassName("androidx.drawerlayout.widget.DrawerLayout");
    }

    @Override  // androidx.core.view.b
    public void onInitializeAccessibilityNodeInfo(View view0, u u0) {
        if(DrawerLayout.O) {
            super.onInitializeAccessibilityNodeInfo(view0, u0);
        }
        else {
            u u1 = u.obtain(u0);
            super.onInitializeAccessibilityNodeInfo(view0, u1);
            u0.setSource(view0);
            ViewParent viewParent0 = G0.getParentForAccessibility(view0);
            if(viewParent0 instanceof View) {
                u0.setParent(((View)viewParent0));
            }
            u1.getBoundsInScreen(this.d);
            u0.setBoundsInScreen(this.d);
            u0.setVisibleToUser(u1.isVisibleToUser());
            u0.setPackageName(u1.getPackageName());
            u0.setClassName(u1.getClassName());
            u0.setContentDescription(u1.getContentDescription());
            u0.setEnabled(u1.isEnabled());
            u0.setFocused(u1.isFocused());
            u0.setAccessibilityFocused(u1.isAccessibilityFocused());
            u0.setSelected(u1.isSelected());
            u0.addAction(u1.getActions());
            int v = ((ViewGroup)view0).getChildCount();
            for(int v1 = 0; v1 < v; ++v1) {
                View view1 = ((ViewGroup)view0).getChildAt(v1);
                if(DrawerLayout.h(view1)) {
                    u0.addChild(view1);
                }
            }
        }
        u0.setClassName("androidx.drawerlayout.widget.DrawerLayout");
        u0.setFocusable(false);
        u0.setFocused(false);
        u0.removeAction(m.ACTION_FOCUS);
        u0.removeAction(m.ACTION_CLEAR_FOCUS);
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.core.view.b
    public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup0, View view0, AccessibilityEvent accessibilityEvent0) {
        return DrawerLayout.O || DrawerLayout.h(view0) ? super.onRequestSendAccessibilityEvent(viewGroup0, view0, accessibilityEvent0) : false;
    }
}


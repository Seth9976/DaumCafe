package net.daum.android.cafe.activity.cafe;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public class CafeErrorActivity extends a {
    public CafeLayout r;
    public ErrorLayout s;
    public ErrorLayoutType t;
    public final W u;
    public static final int v;

    public CafeErrorActivity() {
        super();
        this.u = new W(this, 0);
    }

    public final void h() {
        this.r = (CafeLayout)this.findViewById(T0.fragment_inaccessible_cafe);
        this.s = (ErrorLayout)this.findViewById(T0.fragment_inaccessible_cafe_error_layout);
        this.r.setOnClickNavigationBarMenuListener(this.u);
        this.s.setOnButtonClickListener(new X(this));
        this.s.show(this.t);
    }

    public static Y intent(Context context0) {
        return new Y(context0);
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        Bundle bundle1 = this.getIntent().getExtras();
        if(bundle1 != null && bundle1.containsKey("ERRORLAYOUTTYPE")) {
            try {
                this.t = (ErrorLayoutType)bundle1.get("ERRORLAYOUTTYPE");
            }
            catch(ClassCastException classCastException0) {
                Log.e("CafeErrorActivity", "Could not cast extra to expected type, the field is left to its default value", classCastException0);
            }
        }
        this.setContentView(V0.fragment_inaccessible_cafe);
    }

    @Override  // l.w
    public void setContentView(int v) {
        super.setContentView(v);
        this.h();
    }

    @Override  // l.w
    public void setContentView(View view0) {
        super.setContentView(view0);
        this.h();
    }

    @Override  // l.w
    public void setContentView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        super.setContentView(view0, viewGroup$LayoutParams0);
        this.h();
    }
}


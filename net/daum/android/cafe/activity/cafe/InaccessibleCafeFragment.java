package net.daum.android.cafe.activity.cafe;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.N0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public class InaccessibleCafeFragment extends CafeBaseFragment {
    public static final String TAG = "InaccessibleCafeFragment";
    public Exception h;
    public CafeLayout i;
    public ErrorLayout j;
    public View k;
    public String l;
    public final W m;

    public InaccessibleCafeFragment() {
        super();
        this.l = "";
        this.m = new W(this, 2);
    }

    public View findViewById(int v) {
        return this.k == null ? null : this.k.findViewById(v);
    }

    // 去混淆评级： 低(20)
    public ExceptionCode getExceptionCode(Exception exception0) {
        return this.isPrivateCafe(exception0) ? ExceptionCode.MPRIVATE : ExceptionCode.getExceptionCode(exception0);
    }

    public boolean isPrivateCafe(Exception exception0) {
        if(exception0 instanceof NestedCafeException) {
            CafeInfo cafeInfo0 = ((NestedCafeException)exception0).getCafeInfo();
            return cafeInfo0 != null && z.isNotEmpty(cafeInfo0.getGrpcode()) && !cafeInfo0.getPublic();
        }
        return false;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        Bundle bundle1 = this.getArguments();
        if(bundle1 != null) {
            if(bundle1.containsKey("TYPE")) {
                this.h = (Exception)bundle1.getSerializable("TYPE");
            }
            if(bundle1.containsKey("NAVIGATION_TITLE")) {
                this.l = bundle1.getString("NAVIGATION_TITLE", "");
            }
        }
        super.onCreate(bundle0);
        net.daum.android.cafe.util.W.updateCafePageInfo(((O)new N0(this.requireActivity()).get(O.class)).getGrpCode());
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        View view0 = super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        this.k = view0;
        if(view0 == null) {
            this.k = layoutInflater0.inflate(V0.fragment_inaccessible_cafe, viewGroup0, false);
        }
        return this.k;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        ErrorLayoutType errorLayoutType0;
        super.onViewCreated(view0, bundle0);
        this.i = (CafeLayout)this.findViewById(T0.fragment_inaccessible_cafe);
        this.j = (ErrorLayout)this.findViewById(T0.fragment_inaccessible_cafe_error_layout);
        View view1 = this.i.findNavigationButtonByType_Java(NavigationButtonType.MENU);
        if(view1 != null) {
            view1.setEnabled(false);
        }
        if(this.h == null) {
            this.j();
        }
        this.i.setNavigationBarTitle(this.l);
        Exception exception0 = this.h;
        if(exception0 instanceof NestedCafeException && ((NestedCafeException)exception0).getCafeInfo() != null && z.isNotEmpty(((NestedCafeException)exception0).getCafeInfo().getEscapedName())) {
            this.i.setNavigationBarTitle(((NestedCafeException)exception0).getCafeInfo().getEscapedName());
        }
        this.i.hideNavigationBarWhenEmptyTitle();
        this.i.setOnClickNavigationBarMenuListener(this.m);
        this.j.setOnButtonClickListener(new e0(this));
        ErrorLayout errorLayout0 = this.j;
        ExceptionCode exceptionCode0 = this.getExceptionCode(this.h);
        this.i.showTabBar();
        if(exceptionCode0 == null || exceptionCode0.getErrorLayoutType() == null) {
            errorLayoutType0 = ErrorLayoutType.UNKNOWN;
        }
        else {
            if(exceptionCode0.isHideTabbarException()) {
                this.i.hideTabBar();
            }
            errorLayoutType0 = exceptionCode0.getErrorLayoutType();
        }
        errorLayout0.show(errorLayoutType0);
    }
}


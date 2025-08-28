package net.daum.android.cafe.activity.myhome;

import A7.g;
import com.kakao.adfit.ads.media.NativeAdLoader;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.model.FollowingUsers;
import za.q;

public final class z implements g {
    public final int b;
    public final E c;

    public z(E e0, int v) {
        this.b = v;
        this.c = e0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        q q0 = null;
        E e0 = this.c;
        if(this.b != 0) {
            q q1 = e0.h;
            if(q1 == null) {
                A.throwUninitializedPropertyAccessException("view");
                q1 = null;
            }
            q1.showErrorLayout(ExceptionCode.getErrorLayoutType(((Exception)(((Throwable)object0)))));
            q q2 = e0.h;
            if(q2 == null) {
                A.throwUninitializedPropertyAccessException("view");
            }
            else {
                q0 = q2;
            }
            q0.setRefresh(false);
            return;
        }
        A.checkNotNullParameter(((FollowingUsers)object0), "followingUsers");
        q q3 = e0.h;
        if(q3 == null) {
            A.throwUninitializedPropertyAccessException("view");
            q3 = null;
        }
        List list0 = ((FollowingUsers)object0).getList();
        A.checkNotNullExpressionValue(list0, "getList(...)");
        q3.onUpdateData(list0);
        q q4 = e0.h;
        if(q4 == null) {
            A.throwUninitializedPropertyAccessException("view");
            q4 = null;
        }
        q4.setRefresh(false);
        if(((FollowingUsers)object0).isShowBizBoard()) {
            NativeAdLoader nativeAdLoader0 = e0.j;
            if(nativeAdLoader0 == null) {
                A.throwUninitializedPropertyAccessException("nativeAdLoader");
            }
            else {
                q0 = nativeAdLoader0;
            }
            ((NativeAdLoader)q0).load(1, new C(e0));
            return;
        }
        q q5 = e0.h;
        if(q5 == null) {
            A.throwUninitializedPropertyAccessException("view");
        }
        else {
            q0 = q5;
        }
        q0.hideBizBoard();
    }
}


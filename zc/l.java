package zc;

import android.content.Context;
import net.daum.android.cafe.model.CafeInitialData;
import yc.f;

public interface l {
    CafeInitialData getCafeInitData();

    f getCafeScheme();

    boolean matches();

    void startScheme(Context arg1);

    boolean useNewActivity();
}


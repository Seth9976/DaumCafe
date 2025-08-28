package net.daum.android.cafe.v5.presentation.model;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\u0018\u0002\n\u0002\b\u0002\u001A\f\u0010\u0000\u001A\u00020\u0001*\u0004\u0018\u00010\u0002\u001A\f\u0010\u0003\u001A\u00020\u0001*\u0004\u0018\u00010\u0002¨\u0006\u0004"}, d2 = {"isNotEmpty", "", "Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "isEmpty", "app_prodRelease"}, k = 2, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeImageKt {
    public static final boolean isEmpty(OcafeImage ocafeImage0) {
        return ocafeImage0 == null || ocafeImage0.originOrEmpty().length() == 0;
    }

    public static final boolean isNotEmpty(OcafeImage ocafeImage0) {
        if(ocafeImage0 != null) {
            String s = ocafeImage0.getOrigin();
            return s != null && s.length() > 0;
        }
        return false;
    }
}


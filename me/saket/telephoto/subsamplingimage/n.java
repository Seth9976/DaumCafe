package me.saket.telephoto.subsamplingimage;

import android.net.Uri;
import java.util.List;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public abstract class n {
    public static final String asAssetPathOrNull(Uri uri0) {
        A.checkNotNullParameter(uri0, "<this>");
        if(A.areEqual(uri0.getScheme(), "file")) {
            List list0 = uri0.getPathSegments();
            A.checkNotNullExpressionValue(list0, "getPathSegments(...)");
            if(A.areEqual(s0.firstOrNull(list0), "android_asset")) {
                List list1 = uri0.getPathSegments();
                A.checkNotNullExpressionValue(list1, "getPathSegments(...)");
                return b.constructor-impl(s0.joinToString$default(s0.drop(list1, 1), "/", null, null, 0, null, null, 62, null));
            }
        }
        return null;
    }
}


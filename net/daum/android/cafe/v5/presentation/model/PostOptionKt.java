package net.daum.android.cafe.v5.presentation.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\u001A\u0016\u0010\u0000\u001A\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"toPostOptionList", "", "Lnet/daum/android/cafe/v5/presentation/model/PostOption;", "", "app_prodRelease"}, k = 2, mv = {2, 2, 0}, xi = 0x30)
public final class PostOptionKt {
    public static final List toPostOptionList(List list0) {
        A.checkNotNullParameter(list0, "<this>");
        List list1 = new ArrayList();
        for(Object object0: list0) {
            String s = (String)object0;
            for(Object object1: PostOption.getEntries()) {
                if(!A.areEqual(((PostOption)object1).name(), s)) {
                    continue;
                }
                goto label_12;
            }
            object1 = null;
        label_12:
            if(((PostOption)object1) != null) {
                list1.add(((PostOption)object1));
            }
        }
        return list1;
    }
}


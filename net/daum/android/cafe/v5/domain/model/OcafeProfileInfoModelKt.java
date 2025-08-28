package net.daum.android.cafe.v5.domain.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\u001A\u0012\u0010\u0000\u001A\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002\u001A\u0016\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0002¨\u0006\u0004"}, d2 = {"findPublic", "Lnet/daum/android/cafe/v5/domain/model/OcafeProfileModel;", "", "filterCertified", "app_prodRelease"}, k = 2, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfileInfoModelKt {
    public static final List filterCertified(List list0) {
        A.checkNotNullParameter(list0, "<this>");
        List list1 = new ArrayList();
        for(Object object0: list0) {
            if(((OcafeProfileModel)object0).getType() == ProfileTypeModel.CERTIFIED) {
                list1.add(object0);
            }
        }
        return list1;
    }

    public static final OcafeProfileModel findPublic(List list0) {
        A.checkNotNullParameter(list0, "<this>");
        for(Object object0: list0) {
            if(((OcafeProfileModel)object0).getType() == ProfileTypeModel.PUBLIC) {
                return (OcafeProfileModel)object0;
            }
            if(false) {
                break;
            }
        }
        return null;
    }
}


package Nb;

import com.kakao.keditor.plugin.attrs.item.ImageUploadable;
import com.kakao.keditor.plugin.itemspec.poll.PollSubItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;

public abstract class s {
    public static final List filterImageUploadable(List list0) {
        A.checkNotNullParameter(list0, "<this>");
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            if(object0 instanceof ImageUploadable) {
                arrayList0.add(object0);
            }
        }
        List list1 = new ArrayList();
        for(Object object1: arrayList0) {
            if(!(((ImageUploadable)object1) instanceof PollSubItem)) {
                list1.add(object1);
            }
        }
        return list1;
    }
}


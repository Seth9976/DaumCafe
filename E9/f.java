package e9;

import net.daum.android.cafe.activity.cafe.admin.view.ManageArticleEventType;

public abstract class f {
    public static final int[] a;

    static {
        int[] arr_v = new int[ManageArticleEventType.values().length];
        f.a = arr_v;
        try {
            arr_v[ManageArticleEventType.RemoveSpamArticleByManageView.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            f.a[ManageArticleEventType.UpdateArticleByManageView.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}


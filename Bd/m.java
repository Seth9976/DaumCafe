package Bd;

import net.daum.android.cafe.model.article.CommentEntityMetaType;

public abstract class m {
    public static final int[] a;

    static {
        int[] arr_v = new int[CommentEntityMetaType.values().length];
        m.a = arr_v;
        try {
            arr_v[CommentEntityMetaType.EDIT.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            m.a[CommentEntityMetaType.REPLY.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            m.a[CommentEntityMetaType.WRITE.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}


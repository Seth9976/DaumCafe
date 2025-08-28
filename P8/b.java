package P8;

import net.daum.android.cafe.activity.comment.menu.CommentMenu;

public abstract class b {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[CommentMenu.values().length];
        try {
            arr_v[CommentMenu.COPY.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CommentMenu.VIEW_PROFILE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CommentMenu.REPLY.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CommentMenu.EDIT.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CommentMenu.SPAM.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CommentMenu.DELETE.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CommentMenu.BLOCK.ordinal()] = 7;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CommentMenu.REPORT_SPAM.ordinal()] = 8;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CommentMenu.TIP_OFF.ordinal()] = 9;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        b.$EnumSwitchMapping$0 = arr_v;
    }
}


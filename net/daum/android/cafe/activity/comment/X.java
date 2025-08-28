package net.daum.android.cafe.activity.comment;

import net.daum.android.cafe.activity.comment.api.CommentsError.ActionType;
import net.daum.android.cafe.activity.comment.menu.CommentMenu;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

public abstract class x {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;
    public static final int[] $EnumSwitchMapping$2;

    static {
        int[] arr_v = new int[NavigationButtonType.values().length];
        try {
            arr_v[NavigationButtonType.BACK.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[NavigationButtonType.SEARCH.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        x.$EnumSwitchMapping$0 = arr_v;
        int[] arr_v1 = new int[CommentsError.ActionType.values().length];
        try {
            arr_v1[CommentsError.ActionType.BACK.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[CommentsError.ActionType.REFRESH.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[CommentsError.ActionType.JOin.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        x.$EnumSwitchMapping$1 = arr_v1;
        int[] arr_v2 = new int[CommentMenu.values().length];
        try {
            arr_v2[CommentMenu.REPLY.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v2[CommentMenu.COPY.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v2[CommentMenu.EDIT.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v2[CommentMenu.SPAM.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v2[CommentMenu.DELETE.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v2[CommentMenu.VIEW_PROFILE.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v2[CommentMenu.BLOCK.ordinal()] = 7;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v2[CommentMenu.REPORT_SPAM.ordinal()] = 8;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v2[CommentMenu.TIP_OFF.ordinal()] = 9;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        x.$EnumSwitchMapping$2 = arr_v2;
    }
}


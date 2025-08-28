package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.composable;

import net.daum.android.cafe.v5.domain.model.AttachmentTypeModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.PostStatus;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.CommentStatus;

public abstract class c {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;
    public static final int[] $EnumSwitchMapping$2;

    static {
        int[] arr_v = new int[CommentStatus.values().length];
        try {
            arr_v[CommentStatus.NORMAL.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CommentStatus.TEMPORARY_RESTRICTED.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CommentStatus.ADMIN_DELETED.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CommentStatus.DELETED.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        c.$EnumSwitchMapping$0 = arr_v;
        int[] arr_v1 = new int[PostStatus.values().length];
        try {
            arr_v1[PostStatus.NORMAL.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[PostStatus.TEMPORARY_RESTRICTED.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[PostStatus.ADMIN_DELETED.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[PostStatus.DELETED.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        c.$EnumSwitchMapping$1 = arr_v1;
        int[] arr_v2 = new int[AttachmentTypeModel.values().length];
        try {
            arr_v2[AttachmentTypeModel.IMAGE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v2[AttachmentTypeModel.EMOTICON.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        c.$EnumSwitchMapping$2 = arr_v2;
    }
}


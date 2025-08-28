package net.daum.android.cafe.v5.data.local;

import net.daum.android.cafe.activity.notice.MyNoticeCafeActionSubTab;
import net.daum.android.cafe.activity.notice.MyNoticeChatSubTab;
import net.daum.android.cafe.model.push.PushGroup;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

public abstract class a {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;
    public static final int[] $EnumSwitchMapping$2;
    public static final int[] $EnumSwitchMapping$3;

    static {
        int[] arr_v = new int[MainTab.values().length];
        try {
            arr_v[MainTab.HOME.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[MainTab.MY_CAFE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[MainTab.OCAFE.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[MainTab.POPULAR.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[MainTab.MY_FEED.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[MainTab.MY_NOTICE.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        a.$EnumSwitchMapping$0 = arr_v;
        int[] arr_v1 = new int[PushGroup.values().length];
        try {
            arr_v1[PushGroup.CAFE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[PushGroup.NEW_COMMENT.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[PushGroup.CHAT.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        a.$EnumSwitchMapping$1 = arr_v1;
        int[] arr_v2 = new int[MyNoticeCafeActionSubTab.values().length];
        try {
            arr_v2[MyNoticeCafeActionSubTab.Action.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v2[MyNoticeCafeActionSubTab.NewComment.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        a.$EnumSwitchMapping$2 = arr_v2;
        int[] arr_v3 = new int[MyNoticeChatSubTab.values().length];
        try {
            arr_v3[MyNoticeChatSubTab.Chat.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v3[MyNoticeChatSubTab.CafeChat.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        a.$EnumSwitchMapping$3 = arr_v3;
    }
}


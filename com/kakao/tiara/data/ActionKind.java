package com.kakao.tiara.data;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ActionKind extends Enum {
    private static final ActionKind[] $VALUES;
    public static final enum ActionKind AddTalkChannel;
    public static final enum ActionKind AddToCart;
    public static final enum ActionKind AppExit;
    public static final enum ActionKind AppInstall;
    public static final enum ActionKind AppLaunch;
    public static final enum ActionKind AppUpdate;
    public static final enum ActionKind BeginCheckout;
    public static final enum ActionKind BeginEvent;
    public static final enum ActionKind ClickContent;
    public static final enum ActionKind CompleteEvent;
    public static final enum ActionKind CompleteRegistration;
    public static final enum ActionKind Follow;
    public static final enum ActionKind JoinGroup;
    public static final enum ActionKind Like;
    public static final enum ActionKind Location;
    public static final enum ActionKind Login;
    public static final enum ActionKind PlayAudio;
    public static final enum ActionKind PlayMusic;
    public static final enum ActionKind PlayVideo;
    public static final enum ActionKind Purchase;
    public static final enum ActionKind PurchaseCancel;
    public static final enum ActionKind Rate;
    public static final enum ActionKind Search;
    public static final enum ActionKind Share;
    public static final enum ActionKind UsagePage;
    public static final enum ActionKind ViewCart;
    public static final enum ActionKind ViewContent;
    public static final enum ActionKind ViewContentList;
    public static final enum ActionKind ViewReview;
    public static final enum ActionKind ViewSearchResults;
    public static final enum ActionKind Write;
    public static final enum ActionKind WriteComment;
    public static final enum ActionKind WriteReview;

    static {
        ActionKind.BeginCheckout = new ActionKind("BeginCheckout", 0);
        ActionKind.Purchase = new ActionKind("Purchase", 1);
        ActionKind.PurchaseCancel = new ActionKind("PurchaseCancel", 2);
        ActionKind.AddToCart = new ActionKind("AddToCart", 3);
        ActionKind.ViewCart = new ActionKind("ViewCart", 4);
        ActionKind.ViewContent = new ActionKind("ViewContent", 5);
        ActionKind.ViewContentList = new ActionKind("ViewContentList", 6);
        ActionKind.ViewReview = new ActionKind("ViewReview", 7);
        ActionKind.ClickContent = new ActionKind("ClickContent", 8);
        ActionKind.Like = new ActionKind("Like", 9);
        ActionKind.Share = new ActionKind("Share", 10);
        ActionKind.Rate = new ActionKind("Rate", 11);
        ActionKind.Write = new ActionKind("Write", 12);
        ActionKind.WriteReview = new ActionKind("WriteReview", 13);
        ActionKind.WriteComment = new ActionKind("WriteComment", 14);
        ActionKind.Follow = new ActionKind("Follow", 15);
        ActionKind.AddTalkChannel = new ActionKind("AddTalkChannel", 16);
        ActionKind.Search = new ActionKind("Search", 17);
        ActionKind.ViewSearchResults = new ActionKind("ViewSearchResults", 18);
        ActionKind.CompleteRegistration = new ActionKind("CompleteRegistration", 19);
        ActionKind.Login = new ActionKind("Login", 20);
        ActionKind.JoinGroup = new ActionKind("JoinGroup", 21);
        ActionKind.PlayVideo = new ActionKind("PlayVideo", 22);
        ActionKind.PlayMusic = new ActionKind("PlayMusic", 23);
        ActionKind.PlayAudio = new ActionKind("PlayAudio", 24);
        ActionKind.UsagePage = new ActionKind("UsagePage", 25);
        ActionKind.Location = new ActionKind("Location", 26);
        ActionKind.BeginEvent = new ActionKind("BeginEvent", 27);
        ActionKind.CompleteEvent = new ActionKind("CompleteEvent", 28);
        ActionKind.AppInstall = new ActionKind("AppInstall", 29);
        ActionKind.AppUpdate = new ActionKind("AppUpdate", 30);
        ActionKind.AppLaunch = new ActionKind("AppLaunch", 0x1F);
        ActionKind.AppExit = new ActionKind("AppExit", 0x20);
        ActionKind.$VALUES = new ActionKind[]{ActionKind.BeginCheckout, ActionKind.Purchase, ActionKind.PurchaseCancel, ActionKind.AddToCart, ActionKind.ViewCart, ActionKind.ViewContent, ActionKind.ViewContentList, ActionKind.ViewReview, ActionKind.ClickContent, ActionKind.Like, ActionKind.Share, ActionKind.Rate, ActionKind.Write, ActionKind.WriteReview, ActionKind.WriteComment, ActionKind.Follow, ActionKind.AddTalkChannel, ActionKind.Search, ActionKind.ViewSearchResults, ActionKind.CompleteRegistration, ActionKind.Login, ActionKind.JoinGroup, ActionKind.PlayVideo, ActionKind.PlayMusic, ActionKind.PlayAudio, ActionKind.UsagePage, ActionKind.Location, ActionKind.BeginEvent, ActionKind.CompleteEvent, ActionKind.AppInstall, ActionKind.AppUpdate, ActionKind.AppLaunch, ActionKind.AppExit};
    }

    private ActionKind(String s, int v) {
        super(s, v);
    }

    public static ActionKind valueOf(String s) {
        return (ActionKind)Enum.valueOf(ActionKind.class, s);
    }

    public static ActionKind[] values() {
        return (ActionKind[])ActionKind.$VALUES.clone();
    }
}


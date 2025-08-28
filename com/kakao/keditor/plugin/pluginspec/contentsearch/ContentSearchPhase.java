package com.kakao.keditor.plugin.pluginspec.contentsearch;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000F\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/contentsearch/ContentSearchPhase;", "", "host", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getHost", "()Ljava/lang/String;", "SANDBOX", "CBT", "PRODUCTION", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ContentSearchPhase extends Enum {
    private static final a $ENTRIES;
    private static final ContentSearchPhase[] $VALUES;
    public static final enum ContentSearchPhase CBT;
    public static final enum ContentSearchPhase PRODUCTION;
    public static final enum ContentSearchPhase SANDBOX;
    private final String host;

    private static final ContentSearchPhase[] $values() [...] // Inlined contents

    static {
        ContentSearchPhase.SANDBOX = new ContentSearchPhase("SANDBOX", 0, "ke-cs-sandbox.devel.kakao.com");
        ContentSearchPhase.CBT = new ContentSearchPhase("CBT", 1, "ke-cs-cbt.devel.kakao.com");
        ContentSearchPhase.PRODUCTION = new ContentSearchPhase("PRODUCTION", 2, "ke-content-search.kakao.com");
        ContentSearchPhase[] arr_contentSearchPhase = {ContentSearchPhase.SANDBOX, ContentSearchPhase.CBT, ContentSearchPhase.PRODUCTION};
        ContentSearchPhase.$VALUES = arr_contentSearchPhase;
        A.checkNotNullParameter(arr_contentSearchPhase, "entries");
        ContentSearchPhase.$ENTRIES = new EnumEntriesList(arr_contentSearchPhase);
    }

    private ContentSearchPhase(String s, int v, String s1) {
        super(s, v);
        this.host = s1;
    }

    public static a getEntries() {
        return ContentSearchPhase.$ENTRIES;
    }

    public final String getHost() {
        return this.host;
    }

    public static ContentSearchPhase valueOf(String s) {
        return (ContentSearchPhase)Enum.valueOf(ContentSearchPhase.class, s);
    }

    public static ContentSearchPhase[] values() {
        return (ContentSearchPhase[])ContentSearchPhase.$VALUES.clone();
    }
}


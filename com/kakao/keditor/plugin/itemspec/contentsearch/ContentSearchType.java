package com.kakao.keditor.plugin.itemspec.contentsearch;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u000F2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000FB\u000F\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000E¨\u0006\u0010"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/contentsearch/ContentSearchType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "MUSIC", "VIDEO", "MOVIE", "BOOK", "TV", "PLAY", "EXHIBITION", "PERSON", "Companion", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ContentSearchType extends Enum {
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004¨\u0006\u0006"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/contentsearch/ContentSearchType$Companion;", "", "()V", "all", "", "Lcom/kakao/keditor/plugin/itemspec/contentsearch/ContentSearchType;", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final List all() {
            return b0.toList(ContentSearchType.values());
        }
    }

    private static final a $ENTRIES;
    private static final ContentSearchType[] $VALUES;
    public static final enum ContentSearchType BOOK;
    public static final Companion Companion;
    public static final enum ContentSearchType EXHIBITION;
    public static final enum ContentSearchType MOVIE;
    public static final enum ContentSearchType MUSIC;
    public static final enum ContentSearchType PERSON;
    public static final enum ContentSearchType PLAY;
    public static final enum ContentSearchType TV;
    public static final enum ContentSearchType VIDEO;
    private final String value;

    private static final ContentSearchType[] $values() [...] // Inlined contents

    static {
        ContentSearchType.MUSIC = new ContentSearchType("MUSIC", 0, "music");
        ContentSearchType.VIDEO = new ContentSearchType("VIDEO", 1, "video");
        ContentSearchType.MOVIE = new ContentSearchType("MOVIE", 2, "movie");
        ContentSearchType.BOOK = new ContentSearchType("BOOK", 3, "book");
        ContentSearchType.TV = new ContentSearchType("TV", 4, "tv");
        ContentSearchType.PLAY = new ContentSearchType("PLAY", 5, "play");
        ContentSearchType.EXHIBITION = new ContentSearchType("EXHIBITION", 6, "exhibition");
        ContentSearchType.PERSON = new ContentSearchType("PERSON", 7, "person");
        ContentSearchType[] arr_contentSearchType = {ContentSearchType.MUSIC, ContentSearchType.VIDEO, ContentSearchType.MOVIE, ContentSearchType.BOOK, ContentSearchType.TV, ContentSearchType.PLAY, ContentSearchType.EXHIBITION, ContentSearchType.PERSON};
        ContentSearchType.$VALUES = arr_contentSearchType;
        A.checkNotNullParameter(arr_contentSearchType, "entries");
        ContentSearchType.$ENTRIES = new EnumEntriesList(arr_contentSearchType);
        ContentSearchType.Companion = new Companion(null);
    }

    private ContentSearchType(String s, int v, String s1) {
        super(s, v);
        this.value = s1;
    }

    public static a getEntries() {
        return ContentSearchType.$ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ContentSearchType valueOf(String s) {
        return (ContentSearchType)Enum.valueOf(ContentSearchType.class, s);
    }

    public static ContentSearchType[] values() {
        return (ContentSearchType[])ContentSearchType.$VALUES.clone();
    }
}


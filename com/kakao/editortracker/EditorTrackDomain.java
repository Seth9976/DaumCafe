package com.kakao.editortracker;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u000F\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/kakao/editortracker/EditorTrackDomain;", "", "url", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "DEV", "PRODUCTION", "Companion", "editortracker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class EditorTrackDomain extends Enum {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000E\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/editortracker/EditorTrackDomain$Companion;", "", "()V", "from", "Lcom/kakao/editortracker/EditorTrackDomain;", "debug", "", "editortracker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        // 去混淆评级： 低(20)
        public final EditorTrackDomain from(boolean z) {
            return z ? EditorTrackDomain.DEV : EditorTrackDomain.PRODUCTION;
        }
    }

    private static final a $ENTRIES;
    private static final EditorTrackDomain[] $VALUES;
    public static final Companion Companion;
    public static final enum EditorTrackDomain DEV;
    public static final enum EditorTrackDomain PRODUCTION;
    private final String url;

    private static final EditorTrackDomain[] $values() [...] // Inlined contents

    static {
        EditorTrackDomain.DEV = new EditorTrackDomain("DEV", 0, "https://kelog.devel.kakao.com/api/event");
        EditorTrackDomain.PRODUCTION = new EditorTrackDomain("PRODUCTION", 1, "https://kelog.kakao.com/api/event");
        EditorTrackDomain[] arr_editorTrackDomain = {EditorTrackDomain.DEV, EditorTrackDomain.PRODUCTION};
        EditorTrackDomain.$VALUES = arr_editorTrackDomain;
        A.checkNotNullParameter(arr_editorTrackDomain, "entries");
        EditorTrackDomain.$ENTRIES = new EnumEntriesList(arr_editorTrackDomain);
        EditorTrackDomain.Companion = new Companion(null);
    }

    private EditorTrackDomain(String s, int v, String s1) {
        super(s, v);
        this.url = s1;
    }

    public static a getEntries() {
        return EditorTrackDomain.$ENTRIES;
    }

    public final String getUrl() {
        return this.url;
    }

    public static EditorTrackDomain valueOf(String s) {
        return (EditorTrackDomain)Enum.valueOf(EditorTrackDomain.class, s);
    }

    public static EditorTrackDomain[] values() {
        return (EditorTrackDomain[])EditorTrackDomain.$VALUES.clone();
    }
}


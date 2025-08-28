package com.kakao.tv.player.external;

import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0001\u0019J\u000F\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J=\u0010\u000B\u001A\u00020\n2\u0006\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0006\u001A\u00020\u00022\u0006\u0010\u0007\u001A\u00020\u00022\u0014\u0010\t\u001A\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\bH&¢\u0006\u0004\b\u000B\u0010\fJe\u0010\u0010\u001A\u00020\n2\u0006\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0006\u001A\u00020\u00022\u0006\u0010\u0007\u001A\u00020\u00022\u0006\u0010\r\u001A\u00020\u00022\b\u0010\u000E\u001A\u0004\u0018\u00010\u00022\u0014\u0010\t\u001A\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b2\u0014\u0010\u000F\u001A\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\bH&¢\u0006\u0004\b\u0010\u0010\u0011Je\u0010\u0015\u001A\u00020\n2\u0006\u0010\u0006\u001A\u00020\u00022\u0006\u0010\u0007\u001A\u00020\u00022.\u0010\u0014\u001A*\u0012\u0010\u0012\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b0\u0012j\u0014\u0012\u0010\u0012\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b`\u00132\u0014\u0010\t\u001A\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\bH&¢\u0006\u0004\b\u0015\u0010\u0016J=\u0010\u0018\u001A\u00020\n2\u0006\u0010\u0006\u001A\u00020\u00022\u0006\u0010\u0007\u001A\u00020\u00022\u0006\u0010\u0017\u001A\u00020\u00022\u0014\u0010\t\u001A\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\bH&¢\u0006\u0004\b\u0018\u0010\f¨\u0006\u001A"}, d2 = {"Lcom/kakao/tv/player/external/ExternalTiaraTracker;", "", "", "getUUID", "()Ljava/lang/String;", "actionName", "section", "pageName", "", "customProps", "Lkotlin/L;", "pageView", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "layer1", "ordNum", "eventMeta", "click", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "viewImpContents", "viewImp", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/Map;)V", "duration", "usage", "Factory", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public interface ExternalTiaraTracker {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/kakao/tv/player/external/ExternalTiaraTracker$Factory;", "", "create", "Lcom/kakao/tv/player/external/ExternalTiaraTracker;", "svcDomain", "", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public interface Factory {
        ExternalTiaraTracker create(String arg1);
    }

    void click(String arg1, String arg2, String arg3, String arg4, String arg5, Map arg6, Map arg7);

    String getUUID();

    void pageView(String arg1, String arg2, String arg3, Map arg4);

    void usage(String arg1, String arg2, String arg3, Map arg4);

    void viewImp(String arg1, String arg2, ArrayList arg3, Map arg4);
}


package com.kakao.emoticon.net;

import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.d;
import re.c;
import re.f;
import re.o;
import re.s;
import re.t;
import re.u;
import re.y;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001D\u0010\u0005\u001A\u00020\u00042\b\b\u0001\u0010\u0003\u001A\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\b\u001A\u00020\u0007H§@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u001D\u0010\f\u001A\u00020\u000B2\b\b\u0001\u0010\n\u001A\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u0006J\u001D\u0010\u000F\u001A\u00020\u000E2\b\b\u0001\u0010\r\u001A\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\u000F\u0010\u0006J\u001D\u0010\u0012\u001A\u00020\u00112\b\b\u0001\u0010\u0010\u001A\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0006J5\u0010\u0015\u001A\u00020\u00112\b\b\u0001\u0010\u0010\u001A\u00020\u00022\u0016\b\u0003\u0010\u0014\u001A\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0013H§@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, d2 = {"Lcom/kakao/emoticon/net/e;", "", "", "include", "Lcom/kakao/emoticon/net/response/MyItems;", "getMyItem", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/kakao/emoticon/net/response/EmoticonConfig;", "getConfig", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "logs", "Lkotlin/L;", "sendEmoticonLog", "itemId", "Lcom/kakao/emoticon/net/response/EmoticonInfo;", "getEmoticonInfo", "url", "Lokhttp3/H0;", "downloadFileWithDynamicUrl", "", "authQuery", "downloadEmoticonResource", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/d;)Ljava/lang/Object;", "kakaoemoticon-sdk-lib_release"}, k = 1, mv = {1, 4, 0})
public interface e {
    @f
    Object downloadEmoticonResource(@y String arg1, @u Map arg2, d arg3);

    @f
    Object downloadFileWithDynamicUrl(@y String arg1, d arg2);

    @k
    @f("api/sdk/config")
    Object getConfig(d arg1);

    @k
    @f("api/sdk/store/items/{itemId}")
    Object getEmoticonInfo(@s("itemId") String arg1, d arg2);

    @k
    @f("api/sdk/items")
    Object getMyItem(@t("include") String arg1, d arg2);

    @k
    @re.e
    @o("api/sdk/logs")
    Object sendEmoticonLog(@c("logs") String arg1, d arg2);
}


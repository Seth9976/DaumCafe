package com.kakao.tv.player.external;

import U7.l;
import android.content.Context;
import android.widget.ImageView;
import kotlin.Metadata;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0011JO\u0010\u000F\u001A\u00020\r2\u0006\u0010\u0004\u001A\u00020\u00032\u0006\u0010\u0006\u001A\u00020\u00052\b\b\u0001\u0010\b\u001A\u00020\u00072\b\b\u0001\u0010\t\u001A\u00020\u00072\u001A\u0010\u000E\u001A\u0016\u0012\f\u0012\n\u0018\u00010\u000Bj\u0004\u0018\u0001`\f\u0012\u0004\u0012\u00020\r0\nH&¢\u0006\u0004\b\u000F\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/kakao/tv/player/external/ExternalImageLoader;", "Loader", "", "", "url", "Landroid/widget/ImageView;", "target", "", "defaultDrawableRes", "failedDrawableRes", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lkotlin/L;", "onFailedListener", "load", "(Ljava/lang/String;Landroid/widget/ImageView;IILU7/l;)V", "Factory", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public interface ExternalImageLoader {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001A\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001A\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/kakao/tv/player/external/ExternalImageLoader$Factory;", "", "create", "Lcom/kakao/tv/player/external/ExternalImageLoader;", "context", "Landroid/content/Context;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public interface Factory {
        ExternalImageLoader create(Context arg1);
    }

    void load(String arg1, ImageView arg2, int arg3, int arg4, l arg5);
}


package com.kakao.tv.player.factory;

import android.content.Context;
import android.view.View;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0015\u0010\u0005\u001A\u00028\u00002\u0006\u0010\u0006\u001A\u00020\u0007H&¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/tv/player/factory/ViewFactory;", "VIEW", "Landroid/view/View;", "Lcom/kakao/tv/player/factory/IFactory;", "()V", "create", "context", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/view/View;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public abstract class ViewFactory implements IFactory {
    public ViewFactory() {
        super();
    }

    public abstract View create(Context arg1);
}


package com.kakao.tv.player.widget.list;

import android.view.ViewGroup;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import com.kakao.tv.player.models.impression.ClipLink;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001BB\u000F\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001F\u0010\u000B\u001A\u00020\u00022\u0006\u0010\b\u001A\u00020\u00072\u0006\u0010\n\u001A\u00020\tH\u0016¢\u0006\u0004\b\u000B\u0010\fJ\u001F\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\r\u001A\u00020\u00022\u0006\u0010\u000E\u001A\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000F\u0010\u0012\u001A\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001B\u0010\u0017\u001A\u00020\u000F2\f\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u001C\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0014\u0010\u0004\u001A\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001A¨\u0006\u001C"}, d2 = {"Lcom/kakao/tv/player/widget/list/KTVRecommendListAdapter;", "Landroidx/recyclerview/widget/Q0;", "Lcom/kakao/tv/player/widget/list/KTVRecommendViewHolder;", "Lcom/kakao/tv/player/widget/list/KTVRecommendListAdapter$Listener;", "listener", "<init>", "(Lcom/kakao/tv/player/widget/list/KTVRecommendListAdapter$Listener;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/kakao/tv/player/widget/list/KTVRecommendViewHolder;", "holder", "position", "Lkotlin/L;", "onBindViewHolder", "(Lcom/kakao/tv/player/widget/list/KTVRecommendViewHolder;I)V", "getItemCount", "()I", "", "Lcom/kakao/tv/player/models/impression/ClipLink;", "items", "setItems", "(Ljava/util/List;)V", "Ljava/util/List;", "Lcom/kakao/tv/player/widget/list/KTVRecommendListAdapter$Listener;", "Listener", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KTVRecommendListAdapter extends Q0 {
    @Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001A\u00020\u00042\b\u0010\u0003\u001A\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001A\u00020\u00042\u0006\u0010\b\u001A\u00020\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/tv/player/widget/list/KTVRecommendListAdapter$Listener;", "", "Lcom/kakao/tv/player/models/impression/ClipLink;", "clipLink", "Lkotlin/L;", "onClickRecommend", "(Lcom/kakao/tv/player/models/impression/ClipLink;)V", "", "url", "onItemViewableImpression", "(Ljava/lang/String;)V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public interface Listener {
        void onClickRecommend(ClipLink arg1);

        void onItemViewableImpression(String arg1);
    }

    private List items;
    private final Listener listener;

    public KTVRecommendListAdapter(Listener kTVRecommendListAdapter$Listener0) {
        A.checkNotNullParameter(kTVRecommendListAdapter$Listener0, "listener");
        super();
        this.listener = kTVRecommendListAdapter$Listener0;
        this.items = h0.emptyList();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.items.size();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        this.onBindViewHolder(((KTVRecommendViewHolder)z10), v);
    }

    public void onBindViewHolder(KTVRecommendViewHolder kTVRecommendViewHolder0, int v) {
        A.checkNotNullParameter(kTVRecommendViewHolder0, "holder");
        kTVRecommendViewHolder0.bind(((ClipLink)this.items.get(v)));
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        return this.onCreateViewHolder(viewGroup0, v);
    }

    public KTVRecommendViewHolder onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        return KTVRecommendViewHolder.Companion.create(viewGroup0, this.listener);
    }

    public final void setItems(List list0) {
        A.checkNotNullParameter(list0, "items");
        this.items = list0;
        this.notifyDataSetChanged();
    }
}


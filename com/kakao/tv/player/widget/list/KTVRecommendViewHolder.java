package com.kakao.tv.player.widget.list;

import U7.l;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.z1;
import com.kakao.tv.player.R.id;
import com.kakao.tv.player.R.layout;
import com.kakao.tv.player.models.impression.Clip;
import com.kakao.tv.player.models.impression.ClipLink;
import com.kakao.tv.player.utils.AccessibilityUtils;
import com.kakao.tv.player.utils.ImageUtil;
import com.kakao.tv.player.utils.KotlinUtils;
import com.kakao.tv.player.utils.PlayerLog;
import com.kakao.tv.player.utils.TimeUtil;
import com.kakao.tv.player.widget.image.KTVImageView;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000B\u001A\u00020\n2\u0006\u0010\t\u001A\u00020\b¢\u0006\u0004\b\u000B\u0010\fR\u0018\u0010\t\u001A\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\t\u0010\rR\u0014\u0010\u000F\u001A\u00020\u000E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000F\u0010\u0010R\u0014\u0010\u0012\u001A\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001A\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0005\u001A\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/kakao/tv/player/widget/list/KTVRecommendViewHolder;", "Landroidx/recyclerview/widget/z1;", "Landroid/view/View;", "itemView", "Lcom/kakao/tv/player/widget/list/KTVRecommendListAdapter$Listener;", "listener", "<init>", "(Landroid/view/View;Lcom/kakao/tv/player/widget/list/KTVRecommendListAdapter$Listener;)V", "Lcom/kakao/tv/player/models/impression/ClipLink;", "clipLink", "Lkotlin/L;", "bind", "(Lcom/kakao/tv/player/models/impression/ClipLink;)V", "Lcom/kakao/tv/player/models/impression/ClipLink;", "Lcom/kakao/tv/player/widget/image/KTVImageView;", "imageView", "Lcom/kakao/tv/player/widget/image/KTVImageView;", "Landroid/widget/TextView;", "textView", "Landroid/widget/TextView;", "textDuration", "Lcom/kakao/tv/player/widget/list/KTVRecommendListAdapter$Listener;", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KTVRecommendViewHolder extends z1 {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00062\u0006\u0010\u0007\u001A\u00020\bH\u0007¨\u0006\t"}, d2 = {"Lcom/kakao/tv/player/widget/list/KTVRecommendViewHolder$Companion;", "", "()V", "create", "Lcom/kakao/tv/player/widget/list/KTVRecommendViewHolder;", "parent", "Landroid/view/ViewGroup;", "listener", "Lcom/kakao/tv/player/widget/list/KTVRecommendListAdapter$Listener;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final KTVRecommendViewHolder create(ViewGroup viewGroup0, Listener kTVRecommendListAdapter$Listener0) {
            A.checkNotNullParameter(viewGroup0, "parent");
            A.checkNotNullParameter(kTVRecommendListAdapter$Listener0, "listener");
            View view0 = LayoutInflater.from(viewGroup0.getContext()).inflate(layout.ktv_player_recommend_item_viewholder, viewGroup0, false);
            A.checkNotNullExpressionValue(view0, "view");
            return new KTVRecommendViewHolder(view0, kTVRecommendListAdapter$Listener0);
        }
    }

    public static final Companion Companion;
    private ClipLink clipLink;
    private final KTVImageView imageView;
    private final Listener listener;
    private final TextView textDuration;
    private final TextView textView;

    static {
        KTVRecommendViewHolder.Companion = new Companion(null);
    }

    public KTVRecommendViewHolder(View view0, Listener kTVRecommendListAdapter$Listener0) {
        A.checkNotNullParameter(view0, "itemView");
        A.checkNotNullParameter(kTVRecommendListAdapter$Listener0, "listener");
        super(view0);
        this.listener = kTVRecommendListAdapter$Listener0;
        KotlinUtils.clickWithDebounce$default(view0, 0L, new l() {
            {
                KTVRecommendViewHolder.this = kTVRecommendViewHolder0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                KTVRecommendViewHolder.access$getListener$p(KTVRecommendViewHolder.this).onClickRecommend(KTVRecommendViewHolder.access$getClipLink$p(KTVRecommendViewHolder.this));
            }
        }, 1, null);
        View view1 = view0.findViewById(id.kakaotv_recommend_thumb_image);
        A.checkNotNullExpressionValue(view1, "itemView.findViewById(R.…tv_recommend_thumb_image)");
        this.imageView = (KTVImageView)view1;
        View view2 = view0.findViewById(id.kakaotv_recommend_title_text);
        A.checkNotNullExpressionValue(view2, "itemView.findViewById(R.…otv_recommend_title_text)");
        this.textView = (TextView)view2;
        View view3 = view0.findViewById(id.ktv_text_play_duration);
        A.checkNotNullExpressionValue(view3, "itemView.findViewById(R.id.ktv_text_play_duration)");
        this.textDuration = (TextView)view3;
    }

    public static final ClipLink access$getClipLink$p(KTVRecommendViewHolder kTVRecommendViewHolder0) {
        return kTVRecommendViewHolder0.clipLink;
    }

    public static final Listener access$getListener$p(KTVRecommendViewHolder kTVRecommendViewHolder0) {
        return kTVRecommendViewHolder0.listener;
    }

    public static final void access$setClipLink$p(KTVRecommendViewHolder kTVRecommendViewHolder0, ClipLink clipLink0) {
        kTVRecommendViewHolder0.clipLink = clipLink0;
    }

    public final void bind(ClipLink clipLink0) {
        A.checkNotNullParameter(clipLink0, "clipLink");
        boolean z = false;
        PlayerLog.d(("bind: " + clipLink0.getClipId()), new Object[0]);
        this.clipLink = clipLink0;
        KTVImageView kTVImageView0 = this.imageView;
        ImageUtil imageUtil0 = ImageUtil.INSTANCE;
        Clip clip0 = clipLink0.getClip();
        String s = clip0 == null ? null : clip0.getThumbnailUrl();
        Clip clip1 = clipLink0.getClip();
        if(clip1 != null && clip1.getAdultThumbnail()) {
            z = true;
        }
        KTVImageView.loadImage$default(kTVImageView0, imageUtil0.makeAlvoloThumbnail(s, "C399x225", z), false, null, 6, null);
        this.textView.setText(clipLink0.getDisplayTitle());
        A.checkNotNullExpressionValue(this.itemView, "itemView");
        A.checkNotNullExpressionValue(this.itemView, "itemView");
        String s1 = AccessibilityUtils.getAccessibilityButtonDescription(this.itemView.getContext(), clipLink0.getDisplayTitle());
        this.itemView.setContentDescription(s1);
        Clip clip2 = clipLink0.getClip();
        this.textDuration.setText(TimeUtil.timeToString((clip2 == null ? 0L : clip2.getDuration()) * 1000L));
        String s2 = clipLink0.getViewableImpressionUrl();
        if(s2 != null) {
            clipLink0.setViewableImpressionUrl(null);
            this.listener.onItemViewableImpression(s2);
        }
    }

    public static final KTVRecommendViewHolder create(ViewGroup viewGroup0, Listener kTVRecommendListAdapter$Listener0) {
        return KTVRecommendViewHolder.Companion.create(viewGroup0, kTVRecommendListAdapter$Listener0);
    }
}


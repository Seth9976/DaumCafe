package com.kakao.kemoticon;

import L1.n;
import U7.a;
import U7.l;
import U7.p;
import U7.s;
import android.content.Context;
import android.content.res.Resources.NotFoundException;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.StateSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f1;
import androidx.recyclerview.widget.z1;
import androidx.viewpager.widget.ViewPager;
import com.bumptech.glide.c;
import com.bumptech.glide.q;
import com.kakao.kemoticon.widget.ContentDescriptionKt;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\u0010\b\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000F\u0018\u00002\u00020\u0001:\u0003,-.B}\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012*\u0010\b\u001A&\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0018\u0010\n\u001A\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\t\u0012\u000E\u0010\f\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000B\u0012\n\b\u0002\u0010\u000E\u001A\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000F\u001A\u00020\u0006\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u000F\u0010\u0013\u001A\u00020\u0012H\u0002\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u000F\u0010\u0015\u001A\u00020\u0012H\u0014\u00A2\u0006\u0004\b\u0015\u0010\u0014J\u0015\u0010\u0018\u001A\u00020\u00122\u0006\u0010\u0017\u001A\u00020\u0016\u00A2\u0006\u0004\b\u0018\u0010\u0019R*\u0010\u001A\u001A\u0016\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\t8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u001A\u0010\u001BR*\u0010\u001C\u001A\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0012\u0018\u00010\t8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u001C\u0010\u001BR\u0014\u0010\u001E\u001A\u00020\u001D8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u001E\u0010\u001FR\u0014\u0010!\u001A\u00020 8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b!\u0010\"RL\u0010(\u001A\u0016\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\t2\u001A\u0010#\u001A\u0016\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\t8G@FX\u0086\u000E\u00A2\u0006\f\u001A\u0004\b$\u0010%\"\u0004\b&\u0010\'RL\u0010+\u001A\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0012\u0018\u00010\t2\u001A\u0010#\u001A\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0012\u0018\u00010\t8G@FX\u0086\u000E\u00A2\u0006\f\u001A\u0004\b)\u0010%\"\u0004\b*\u0010\'\u00A8\u0006/"}, d2 = {"Lcom/kakao/kemoticon/EmoticonKeyboard;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Lkotlin/Function5;", "", "", "", "resourceUrlLookup", "Lkotlin/Function2;", "iconResourceUrlLookup", "", "emoticonPackIds", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;LU7/s;LU7/p;Ljava/util/List;Landroid/util/AttributeSet;I)V", "Lkotlin/L;", "initAdapters", "()V", "onAttachedToWindow", "Lcom/kakao/kemoticon/Emoticon;", "emoticon", "pushToHistory", "(Lcom/kakao/kemoticon/Emoticon;)V", "_emoticonClickListener", "LU7/p;", "_toolbarClickListener", "Lcom/kakao/kemoticon/EmoticonKeyboard$KeyboardContext;", "kc", "Lcom/kakao/kemoticon/EmoticonKeyboard$KeyboardContext;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "sendEventAfterInit", "Ljava/util/concurrent/atomic/AtomicBoolean;", "value", "getEmoticonClickListener", "()LU7/p;", "setEmoticonClickListener", "(LU7/p;)V", "emoticonClickListener", "getToolbarClickListener", "setToolbarClickListener", "toolbarClickListener", "KeyboardContext", "PagesAdapter", "TabsAdapter", "kemoticon_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class EmoticonKeyboard extends FrameLayout {
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\u0010\b\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012*\u0010\b\u001A&\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0018\u0010\n\u001A\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\t\u0012\u000E\u0010\f\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000B\u00A2\u0006\u0004\b\r\u0010\u000EJ\u0013\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00050\u000B\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u0017\u0010\u0013\u001A\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001A\u00020\u0005\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001A\u00020\u00072\u0006\u0010\u0011\u001A\u00020\u0005\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u001B\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\u00170\u000B2\u0006\u0010\u0011\u001A\u00020\u0005\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001A\u001A\u00020\u00052\u0006\u0010\u0011\u001A\u00020\u0005\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u001D\u0010\u001E\u001A\u00020\u00052\u0006\u0010\u001C\u001A\u00020\u00052\u0006\u0010\u001D\u001A\u00020\u0005\u00A2\u0006\u0004\b\u001E\u0010\u001FJ#\u0010#\u001A\u00020!2\u0006\u0010\u0011\u001A\u00020\u00052\f\u0010\"\u001A\b\u0012\u0004\u0012\u00020!0 \u00A2\u0006\u0004\b#\u0010$J\u001D\u0010%\u001A\u00020\u00052\u0006\u0010\u001C\u001A\u00020\u00052\u0006\u0010\u001D\u001A\u00020\u0005\u00A2\u0006\u0004\b%\u0010\u001FJ\u0015\u0010\'\u001A\u00020!2\u0006\u0010&\u001A\u00020\u0017\u00A2\u0006\u0004\b\'\u0010(J\u0015\u0010)\u001A\u00020!2\u0006\u0010&\u001A\u00020\u0017\u00A2\u0006\u0004\b)\u0010(R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0003\u0010*R\u0014\u0010+\u001A\u00020\u00058\u0002X\u0082D\u00A2\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001A\u00020-8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b.\u0010/R\u001A\u00100\u001A\b\u0012\u0004\u0012\u00020\u00050\u000B8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b0\u00101R\u0014\u00103\u001A\u0002028\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b3\u00104\u00A8\u00065"}, d2 = {"Lcom/kakao/kemoticon/EmoticonKeyboard$KeyboardContext;", "", "Lcom/kakao/kemoticon/EmoticonKeyboard;", "keyboard", "Lkotlin/Function5;", "", "", "", "resourceUrlLookup", "Lkotlin/Function2;", "iconResourceUrlLookup", "", "emoticonPackIds", "<init>", "(Lcom/kakao/kemoticon/EmoticonKeyboard;LU7/s;LU7/p;Ljava/util/List;)V", "getEmoticonSetIds", "()Ljava/util/List;", "setId", "Landroid/graphics/drawable/Drawable;", "getEmoticonSetIcon", "(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;", "getEmoticonIsLarge", "(Ljava/lang/String;)Z", "Lcom/kakao/kemoticon/Emoticon;", "getEmoticons", "(Ljava/lang/String;)Ljava/util/List;", "getSetDescription", "(Ljava/lang/String;)Ljava/lang/String;", "packId", "id", "getEmoticonDescription", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function0;", "Lkotlin/L;", "listener", "registerEmoticonsChangeListener", "(Ljava/lang/String;LU7/a;)V", "getEmoticonThumbnailUrl", "emoticon", "onEmoticonClick", "(Lcom/kakao/kemoticon/Emoticon;)V", "pushToHistory", "Lcom/kakao/kemoticon/EmoticonKeyboard;", "historySetId", "Ljava/lang/String;", "Lcom/kakao/kemoticon/EmoticonRepository;", "repository", "Lcom/kakao/kemoticon/EmoticonRepository;", "keyboardPackIds", "Ljava/util/List;", "Lcom/kakao/kemoticon/EmoticonHistory;", "history", "Lcom/kakao/kemoticon/EmoticonHistory;", "kemoticon_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    static final class KeyboardContext {
        private final EmoticonHistory history;
        private final String historySetId;
        private final EmoticonKeyboard keyboard;
        private final List keyboardPackIds;
        private final EmoticonRepository repository;

        public KeyboardContext(EmoticonKeyboard emoticonKeyboard0, s s0, p p0, List list0) {
            A.checkNotNullParameter(emoticonKeyboard0, "keyboard");
            A.checkNotNullParameter(s0, "resourceUrlLookup");
            A.checkNotNullParameter(p0, "iconResourceUrlLookup");
            super();
            this.keyboard = emoticonKeyboard0;
            this.historySetId = ".history";
            EmoticonRepository emoticonRepository0 = new EmoticonRepository(s0, p0);
            this.repository = emoticonRepository0;
            if(list0 == null) {
                list0 = emoticonRepository0.getDefaultPackIds();
            }
            this.keyboardPackIds = list0;
            Context context0 = emoticonKeyboard0.getContext();
            A.checkNotNullExpressionValue(context0, "getContext(...)");
            this.history = new EmoticonHistory(context0, emoticonRepository0);
            for(Object object0: list0) {
                String s1 = (String)object0;
                if(!this.repository.getValidPackIds().contains(s1)) {
                    throw new Exception(s1 + " is not a valid emoticon pack");
                }
                if(false) {
                    break;
                }
            }
        }

        public final String getEmoticonDescription(String s, String s1) {
            String s2;
            A.checkNotNullParameter(s, "packId");
            A.checkNotNullParameter(s1, "id");
            Resources resources0 = this.keyboard.getContext().getResources();
            int v = resources0.getIdentifier("cd_" + s + "_" + s1, "string", this.keyboard.getContext().getPackageName());
            try {
                s2 = resources0.getString(v);
                A.checkNotNull(s2);
            }
            catch(Resources.NotFoundException unused_ex) {
                s2 = resources0.getString(string.cd_unknown);
                A.checkNotNull(s2);
            }
            return s2;
        }

        public final boolean getEmoticonIsLarge(String s) {
            A.checkNotNullParameter(s, "setId");
            return A.areEqual(s, this.historySetId) || A.areEqual(this.repository.getEmoticonPackSizeType(s), "large");
        }

        public final Drawable getEmoticonSetIcon(String s) {
            A.checkNotNullParameter(s, "setId");
            Context context0 = this.keyboard.getContext();
            if(A.areEqual(s, this.historySetId)) {
                return context0.getDrawable(drawable.kemoticon_keyboard_history_icon);
            }
            StateListDrawable stateListDrawable0 = new StateListDrawable();
            String s1 = this.repository.getEmoticonIconUri(s, true);
            A.checkNotNull(context0);
            Drawable drawable0 = EmoticonRepositoryKt.toDrawable(s1, context0);
            stateListDrawable0.addState(new int[]{0x10100A1}, drawable0);
            stateListDrawable0.addState(StateSet.WILD_CARD, EmoticonRepositoryKt.toDrawable(this.repository.getEmoticonIconUri(s, false), context0));
            return stateListDrawable0;
        }

        public final List getEmoticonSetIds() {
            return s0.plus(f0.listOf(this.historySetId), this.keyboardPackIds);
        }

        public final String getEmoticonThumbnailUrl(String s, String s1) {
            A.checkNotNullParameter(s, "packId");
            A.checkNotNullParameter(s1, "id");
            return this.repository.getEmoticonThumbnailUrl(s, s1);
        }

        public final List getEmoticons(String s) {
            A.checkNotNullParameter(s, "setId");
            if(A.areEqual(s, this.historySetId)) {
                Iterable iterable0 = this.history.get();
                List list0 = new ArrayList();
                for(Object object0: iterable0) {
                    if(this.keyboardPackIds.contains(((Emoticon)object0).getPackId())) {
                        list0.add(object0);
                    }
                }
                return list0;
            }
            Iterable iterable1 = this.repository.getEmoticonIds(s);
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable1, 10));
            for(Object object1: iterable1) {
                arrayList0.add(new Emoticon(s, ((String)object1), this.repository.getEmoticonResourceUrl(s, ((String)object1))));
            }
            return arrayList0;
        }

        public final String getSetDescription(String s) {
            String s2;
            A.checkNotNullParameter(s, "setId");
            if(A.areEqual(s, this.historySetId)) {
                String s1 = this.keyboard.getContext().getString(string.cd_emoticon_set_history);
                A.checkNotNull(s1);
                return s1;
            }
            Resources resources0 = this.keyboard.getContext().getResources();
            int v = resources0.getIdentifier("cd_" + s + "_pack", "string", this.keyboard.getContext().getPackageName());
            try {
                s2 = resources0.getString(v);
                A.checkNotNull(s2);
            }
            catch(Resources.NotFoundException unused_ex) {
                s2 = resources0.getString(string.cd_unknown);
                A.checkNotNull(s2);
            }
            return s2;
        }

        public final void onEmoticonClick(Emoticon emoticon0) {
            A.checkNotNullParameter(emoticon0, "emoticon");
            p p0 = this.keyboard._emoticonClickListener;
            if(p0 != null) {
                p0.invoke(this.keyboard, emoticon0);
            }
        }

        public final void pushToHistory(Emoticon emoticon0) {
            A.checkNotNullParameter(emoticon0, "emoticon");
            this.history.push(emoticon0);
        }

        public final void registerEmoticonsChangeListener(String s, a a0) {
            A.checkNotNullParameter(s, "setId");
            A.checkNotNullParameter(a0, "listener");
            if(A.areEqual(s, this.historySetId)) {
                this.history.setChangeListener(a0);
            }
        }
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000E\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001DB\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000F\u0010\u0007\u001A\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001F\u0010\r\u001A\u00020\f2\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\u000B\u001A\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000EJ\'\u0010\u0011\u001A\u00020\u00102\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\u000B\u001A\u00020\u00062\u0006\u0010\u000F\u001A\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001F\u0010\u0016\u001A\u00020\u00152\u0006\u0010\u0014\u001A\u00020\u00132\u0006\u0010\u000F\u001A\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u001A\u0010\u001B\u001A\b\u0012\u0004\u0012\u00020\u001A0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001B\u0010\u001C¨\u0006\u001E"}, d2 = {"Lcom/kakao/kemoticon/EmoticonKeyboard$PagesAdapter;", "LL1/a;", "Lcom/kakao/kemoticon/EmoticonKeyboard$KeyboardContext;", "kc", "<init>", "(Lcom/kakao/kemoticon/EmoticonKeyboard$KeyboardContext;)V", "", "getCount", "()I", "Landroid/view/ViewGroup;", "container", "position", "", "instantiateItem", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "obj", "Lkotlin/L;", "destroyItem", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "Landroid/view/View;", "view", "", "isViewFromObject", "(Landroid/view/View;Ljava/lang/Object;)Z", "Lcom/kakao/kemoticon/EmoticonKeyboard$KeyboardContext;", "", "", "setIds", "Ljava/util/List;", "ThumbnailsAdapter", "kemoticon_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    static final class PagesAdapter extends L1.a {
        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B+\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0012\u0010\n\u001A\u000E\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\u000E\u001A\u00020\rH\u0016¢\u0006\u0004\b\u000E\u0010\u000FJ\u001F\u0010\u0013\u001A\u00020\u00022\u0006\u0010\u0011\u001A\u00020\u00102\u0006\u0010\u0012\u001A\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001F\u0010\u0017\u001A\u00020\t2\u0006\u0010\u0015\u001A\u00020\u00022\u0006\u0010\u0016\u001A\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0004\u001A\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0019R \u0010\n\u001A\u000E\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001AR0\u0010\u001E\u001A\b\u0012\u0004\u0012\u00020\u001C0\u001B2\f\u0010\u001D\u001A\b\u0012\u0004\u0012\u00020\u001C0\u001B8\u0002@BX\u0082\u000E¢\u0006\f\n\u0004\b\u001E\u0010\u001F\"\u0004\b \u0010!R\u0014\u0010\"\u001A\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/kakao/kemoticon/EmoticonKeyboard$PagesAdapter$ThumbnailsAdapter;", "Landroidx/recyclerview/widget/Q0;", "Lcom/kakao/kemoticon/EmoticonKeyboard$PagesAdapter$ThumbnailsAdapter$ViewHolder;", "Lcom/kakao/kemoticon/EmoticonKeyboard$KeyboardContext;", "kc", "", "setId", "Lkotlin/Function1;", "", "Lkotlin/L;", "itemIsEmptyListener", "<init>", "(Lcom/kakao/kemoticon/EmoticonKeyboard$KeyboardContext;Ljava/lang/String;LU7/l;)V", "", "getItemCount", "()I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/kakao/kemoticon/EmoticonKeyboard$PagesAdapter$ThumbnailsAdapter$ViewHolder;", "holder", "position", "onBindViewHolder", "(Lcom/kakao/kemoticon/EmoticonKeyboard$PagesAdapter$ThumbnailsAdapter$ViewHolder;I)V", "Lcom/kakao/kemoticon/EmoticonKeyboard$KeyboardContext;", "LU7/l;", "", "Lcom/kakao/kemoticon/Emoticon;", "value", "emoticons", "Ljava/util/List;", "setEmoticons", "(Ljava/util/List;)V", "emoticonIsLarge", "Z", "ViewHolder", "kemoticon_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
        static final class ThumbnailsAdapter extends Q0 {
            @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001A\u00020\f2\u0006\u0010\u000B\u001A\u00020\n¢\u0006\u0004\b\r\u0010\u000ER\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000FR\u0017\u0010\u0011\u001A\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/kakao/kemoticon/EmoticonKeyboard$PagesAdapter$ThumbnailsAdapter$ViewHolder;", "Landroidx/recyclerview/widget/z1;", "Lcom/kakao/kemoticon/EmoticonKeyboard$KeyboardContext;", "kc", "Landroid/view/ViewGroup;", "parent", "", "emoticonIsLarge", "<init>", "(Lcom/kakao/kemoticon/EmoticonKeyboard$KeyboardContext;Landroid/view/ViewGroup;Z)V", "Lcom/kakao/kemoticon/Emoticon;", "emoticon", "Lkotlin/L;", "bind", "(Lcom/kakao/kemoticon/Emoticon;)V", "Lcom/kakao/kemoticon/EmoticonKeyboard$KeyboardContext;", "Landroid/widget/ImageView;", "thumbnailView", "Landroid/widget/ImageView;", "getThumbnailView", "()Landroid/widget/ImageView;", "kemoticon_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
            static final class ViewHolder extends z1 {
                private final KeyboardContext kc;
                private final ImageView thumbnailView;

                public ViewHolder(KeyboardContext emoticonKeyboard$KeyboardContext0, ViewGroup viewGroup0, boolean z) {
                    A.checkNotNullParameter(emoticonKeyboard$KeyboardContext0, "kc");
                    A.checkNotNullParameter(viewGroup0, "parent");
                    View view0 = EmoticonKeyboardKt.inflate$default(viewGroup0, (z ? layout.kemoticon_keyboard_thumbnail_large_item : layout.kemoticon_keyboard_thumbnail_small_item), false, 2, null);
                    ContentDescriptionKt.applyAccessibilityInfo$default(view0, G.getOrCreateKotlinClass(Button.class), null, null, null, 14, null);
                    super(view0);
                    this.kc = emoticonKeyboard$KeyboardContext0;
                    View view1 = this.itemView.findViewById(id.kemoticon_keyboard_thumbnail);
                    A.checkNotNullExpressionValue(view1, "findViewById(...)");
                    this.thumbnailView = (ImageView)view1;
                }

                public final void bind(Emoticon emoticon0) {
                    A.checkNotNullParameter(emoticon0, "emoticon");
                    ((q)c.with(this.thumbnailView.getContext()).load(this.kc.getEmoticonThumbnailUrl(emoticon0.getPackId(), emoticon0.getId())).placeholder(null)).into(this.thumbnailView);
                    b b0 = new b(this, emoticon0);
                    this.itemView.setOnClickListener(b0);
                    A.checkNotNullExpressionValue(this.itemView, "itemView");
                    int v = string.cd_select_emoticon;
                    Object[] arr_object = {this.kc.getEmoticonDescription(emoticon0.getPackId(), emoticon0.getId())};
                    ContentDescriptionKt.setContentDescriptionWith(this.itemView, v, arr_object);
                }

                private static final void bind$lambda$1(ViewHolder emoticonKeyboard$PagesAdapter$ThumbnailsAdapter$ViewHolder0, Emoticon emoticon0, View view0) {
                    A.checkNotNullParameter(emoticonKeyboard$PagesAdapter$ThumbnailsAdapter$ViewHolder0, "this$0");
                    A.checkNotNullParameter(emoticon0, "$emoticon");
                    emoticonKeyboard$PagesAdapter$ThumbnailsAdapter$ViewHolder0.kc.onEmoticonClick(emoticon0);
                }

                public final ImageView getThumbnailView() {
                    return this.thumbnailView;
                }
            }

            private final boolean emoticonIsLarge;
            private List emoticons;
            private final l itemIsEmptyListener;
            private final KeyboardContext kc;

            public ThumbnailsAdapter(KeyboardContext emoticonKeyboard$KeyboardContext0, String s, l l0) {
                A.checkNotNullParameter(emoticonKeyboard$KeyboardContext0, "kc");
                A.checkNotNullParameter(s, "setId");
                A.checkNotNullParameter(l0, "itemIsEmptyListener");
                super();
                this.kc = emoticonKeyboard$KeyboardContext0;
                this.itemIsEmptyListener = l0;
                this.emoticons = h0.emptyList();
                this.emoticonIsLarge = emoticonKeyboard$KeyboardContext0.getEmoticonIsLarge(s);
                emoticonKeyboard$KeyboardContext0.registerEmoticonsChangeListener(s, new a(s) {
                    final String $setId;

                    {
                        ThumbnailsAdapter.this = emoticonKeyboard$PagesAdapter$ThumbnailsAdapter0;
                        this.$setId = s;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        List list0 = ThumbnailsAdapter.access$getKc$p(ThumbnailsAdapter.this).getEmoticons(this.$setId);
                        ThumbnailsAdapter.access$setEmoticons(ThumbnailsAdapter.this, list0);
                        ThumbnailsAdapter.access$getItemIsEmptyListener$p(ThumbnailsAdapter.this).invoke(Boolean.valueOf(ThumbnailsAdapter.access$getEmoticons$p(ThumbnailsAdapter.this).isEmpty()));
                        ThumbnailsAdapter.this.notifyDataSetChanged();
                    }
                });
                this.setEmoticons(emoticonKeyboard$KeyboardContext0.getEmoticons(s));
            }

            public static final List access$getEmoticons$p(ThumbnailsAdapter emoticonKeyboard$PagesAdapter$ThumbnailsAdapter0) {
                return emoticonKeyboard$PagesAdapter$ThumbnailsAdapter0.emoticons;
            }

            public static final l access$getItemIsEmptyListener$p(ThumbnailsAdapter emoticonKeyboard$PagesAdapter$ThumbnailsAdapter0) {
                return emoticonKeyboard$PagesAdapter$ThumbnailsAdapter0.itemIsEmptyListener;
            }

            public static final KeyboardContext access$getKc$p(ThumbnailsAdapter emoticonKeyboard$PagesAdapter$ThumbnailsAdapter0) {
                return emoticonKeyboard$PagesAdapter$ThumbnailsAdapter0.kc;
            }

            public static final void access$setEmoticons(ThumbnailsAdapter emoticonKeyboard$PagesAdapter$ThumbnailsAdapter0, List list0) {
                emoticonKeyboard$PagesAdapter$ThumbnailsAdapter0.setEmoticons(list0);
            }

            @Override  // androidx.recyclerview.widget.Q0
            public int getItemCount() {
                return this.emoticons.size();
            }

            @Override  // androidx.recyclerview.widget.Q0
            public void onBindViewHolder(z1 z10, int v) {
                this.onBindViewHolder(((ViewHolder)z10), v);
            }

            public void onBindViewHolder(ViewHolder emoticonKeyboard$PagesAdapter$ThumbnailsAdapter$ViewHolder0, int v) {
                A.checkNotNullParameter(emoticonKeyboard$PagesAdapter$ThumbnailsAdapter$ViewHolder0, "holder");
                emoticonKeyboard$PagesAdapter$ThumbnailsAdapter$ViewHolder0.bind(((Emoticon)this.emoticons.get(v)));
            }

            @Override  // androidx.recyclerview.widget.Q0
            public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
                return this.onCreateViewHolder(viewGroup0, v);
            }

            public ViewHolder onCreateViewHolder(ViewGroup viewGroup0, int v) {
                A.checkNotNullParameter(viewGroup0, "parent");
                return new ViewHolder(this.kc, viewGroup0, this.emoticonIsLarge);
            }

            private final void setEmoticons(List list0) {
                this.itemIsEmptyListener.invoke(Boolean.valueOf(list0.isEmpty()));
                this.emoticons = list0;
            }
        }

        private final KeyboardContext kc;
        private final List setIds;

        public PagesAdapter(KeyboardContext emoticonKeyboard$KeyboardContext0) {
            A.checkNotNullParameter(emoticonKeyboard$KeyboardContext0, "kc");
            super();
            this.kc = emoticonKeyboard$KeyboardContext0;
            this.setIds = emoticonKeyboard$KeyboardContext0.getEmoticonSetIds();
        }

        @Override  // L1.a
        public void destroyItem(ViewGroup viewGroup0, int v, Object object0) {
            A.checkNotNullParameter(viewGroup0, "container");
            A.checkNotNullParameter(object0, "obj");
            viewGroup0.removeView(((View)object0));
        }

        @Override  // L1.a
        public int getCount() {
            return this.setIds.size();
        }

        @Override  // L1.a
        public Object instantiateItem(ViewGroup viewGroup0, int v) {
            A.checkNotNullParameter(viewGroup0, "container");
            Object object0 = EmoticonKeyboardKt.inflate$default(viewGroup0, layout.kemoticon_keyboard_page_item, false, 2, null);
            TextView textView0 = (TextView)((View)object0).findViewById(id.kemoticon_keyboard_empty);
            textView0.setVisibility(8);
            RecyclerView recyclerView0 = (RecyclerView)((View)object0).findViewById(id.kemoticon_keyboard_thumbnails);
            f1 f10 = recyclerView0.getLayoutManager();
            A.checkNotNull(f10, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
            Resources resources0 = recyclerView0.getContext().getResources();
            String s = (String)this.setIds.get(v);
            ((GridLayoutManager)f10).setSpanCount(resources0.getInteger((this.kc.getEmoticonIsLarge(s) ? integer.ke_emoticon_span_count_large : integer.ke_emoticon_span_count_small)));
            String s1 = (String)this.setIds.get(v);
            com.kakao.kemoticon.EmoticonKeyboard.PagesAdapter.instantiateItem.pageView.1.1.1 emoticonKeyboard$PagesAdapter$instantiateItem$pageView$1$1$10 = new l() {
                final TextView $emptyLayout;

                {
                    this.$emptyLayout = textView0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Boolean)object0).booleanValue());
                    return L.INSTANCE;
                }

                public final void invoke(boolean z) {
                    this.$emptyLayout.setVisibility((z ? 0 : 8));
                }
            };
            recyclerView0.setAdapter(new ThumbnailsAdapter(this.kc, s1, emoticonKeyboard$PagesAdapter$instantiateItem$pageView$1$1$10));
            viewGroup0.addView(((View)object0));
            return object0;
        }

        @Override  // L1.a
        public boolean isViewFromObject(View view0, Object object0) {
            A.checkNotNullParameter(view0, "view");
            A.checkNotNullParameter(object0, "obj");
            return A.areEqual(view0, object0);
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\u000E\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(B\u000F\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000F\u0010\b\u001A\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001A\u00020\u000B2\u0006\u0010\n\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001F\u0010\u0011\u001A\u00020\u00022\u0006\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\u0010\u001A\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001F\u0010\u0014\u001A\u00020\u000B2\u0006\u0010\n\u001A\u00020\u00022\u0006\u0010\u0013\u001A\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001A\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0016R\u001A\u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001AR*\u0010\u001C\u001A\u00020\u00072\u0006\u0010\u001B\u001A\u00020\u00078\u0006@FX\u0086\u000E¢\u0006\u0012\n\u0004\b\u001C\u0010\u001D\u001A\u0004\b\u001E\u0010\t\"\u0004\b\u001F\u0010 R.\u0010\"\u001A\u000E\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000B0!8\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\"\u0010#\u001A\u0004\b$\u0010%\"\u0004\b&\u0010\'¨\u0006)"}, d2 = {"Lcom/kakao/kemoticon/EmoticonKeyboard$TabsAdapter;", "Landroidx/recyclerview/widget/Q0;", "Lcom/kakao/kemoticon/EmoticonKeyboard$TabsAdapter$ViewHolder;", "Lcom/kakao/kemoticon/EmoticonKeyboard$KeyboardContext;", "kc", "<init>", "(Lcom/kakao/kemoticon/EmoticonKeyboard$KeyboardContext;)V", "", "getItemCount", "()I", "holder", "Lkotlin/L;", "onViewAttachedToWindow", "(Lcom/kakao/kemoticon/EmoticonKeyboard$TabsAdapter$ViewHolder;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/kakao/kemoticon/EmoticonKeyboard$TabsAdapter$ViewHolder;", "position", "onBindViewHolder", "(Lcom/kakao/kemoticon/EmoticonKeyboard$TabsAdapter$ViewHolder;I)V", "Lcom/kakao/kemoticon/EmoticonKeyboard$KeyboardContext;", "", "", "setIds", "Ljava/util/List;", "newPosition", "selectedPosition", "I", "getSelectedPosition", "setSelectedPosition", "(I)V", "Lkotlin/Function1;", "selectedPositionChangeListener", "LU7/l;", "getSelectedPositionChangeListener", "()LU7/l;", "setSelectedPositionChangeListener", "(LU7/l;)V", "ViewHolder", "kemoticon_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    static final class TabsAdapter extends Q0 {
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000F\u001A\u00020\r2\u0006\u0010\t\u001A\u00020\b2\u0006\u0010\u000B\u001A\u00020\n2\f\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000F\u0010\u0010R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0017\u0010\u0013\u001A\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001A\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/kakao/kemoticon/EmoticonKeyboard$TabsAdapter$ViewHolder;", "Landroidx/recyclerview/widget/z1;", "Lcom/kakao/kemoticon/EmoticonKeyboard$KeyboardContext;", "kc", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/kakao/kemoticon/EmoticonKeyboard$KeyboardContext;Landroid/view/ViewGroup;)V", "", "setId", "", "selected", "Lkotlin/Function0;", "Lkotlin/L;", "clickListener", "bind", "(Ljava/lang/String;ZLU7/a;)V", "Lcom/kakao/kemoticon/EmoticonKeyboard$KeyboardContext;", "Landroid/widget/ImageView;", "iconView", "Landroid/widget/ImageView;", "getIconView", "()Landroid/widget/ImageView;", "kemoticon_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
        static final class com.kakao.kemoticon.EmoticonKeyboard.TabsAdapter.ViewHolder extends z1 {
            private final ImageView iconView;
            private final KeyboardContext kc;

            public com.kakao.kemoticon.EmoticonKeyboard.TabsAdapter.ViewHolder(KeyboardContext emoticonKeyboard$KeyboardContext0, ViewGroup viewGroup0) {
                A.checkNotNullParameter(emoticonKeyboard$KeyboardContext0, "kc");
                A.checkNotNullParameter(viewGroup0, "parent");
                super(EmoticonKeyboardKt.inflate$default(viewGroup0, layout.kemoticon_keyboard_tab_item, false, 2, null));
                this.kc = emoticonKeyboard$KeyboardContext0;
                View view0 = this.itemView.findViewById(id.kemoticon_keyboard_tab_icon);
                A.checkNotNullExpressionValue(view0, "findViewById(...)");
                this.iconView = (ImageView)view0;
            }

            public final void bind(String s, boolean z, a a0) {
                A.checkNotNullParameter(s, "setId");
                A.checkNotNullParameter(a0, "clickListener");
                Drawable drawable0 = this.kc.getEmoticonSetIcon(s);
                this.iconView.setImageDrawable(drawable0);
                this.itemView.setSelected(z);
                d d0 = new d(a0);
                this.itemView.setOnClickListener(d0);
                A.checkNotNull(this.itemView);
                int v = string.cd_select_emoticon_set;
                Object[] arr_object = {this.kc.getSetDescription(s)};
                ContentDescriptionKt.setContentDescriptionWith(this.itemView, v, arr_object);
            }

            private static final void bind$lambda$1$lambda$0(a a0, View view0) {
                A.checkNotNullParameter(a0, "$clickListener");
                a0.invoke();
            }

            public final ImageView getIconView() {
                return this.iconView;
            }
        }

        private final KeyboardContext kc;
        private int selectedPosition;
        private l selectedPositionChangeListener;
        private final List setIds;

        public TabsAdapter(KeyboardContext emoticonKeyboard$KeyboardContext0) {
            A.checkNotNullParameter(emoticonKeyboard$KeyboardContext0, "kc");
            super();
            this.kc = emoticonKeyboard$KeyboardContext0;
            this.setIds = emoticonKeyboard$KeyboardContext0.getEmoticonSetIds();
            this.selectedPositionChangeListener = com.kakao.kemoticon.EmoticonKeyboard.TabsAdapter.selectedPositionChangeListener.1.INSTANCE;

            @Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "<anonymous parameter 0>", "Lkotlin/L;", "invoke", "(I)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
            final class com.kakao.kemoticon.EmoticonKeyboard.TabsAdapter.selectedPositionChangeListener.1 extends Lambda implements l {
                public static final com.kakao.kemoticon.EmoticonKeyboard.TabsAdapter.selectedPositionChangeListener.1 INSTANCE;

                static {
                    com.kakao.kemoticon.EmoticonKeyboard.TabsAdapter.selectedPositionChangeListener.1.INSTANCE = new com.kakao.kemoticon.EmoticonKeyboard.TabsAdapter.selectedPositionChangeListener.1();
                }

                public com.kakao.kemoticon.EmoticonKeyboard.TabsAdapter.selectedPositionChangeListener.1() {
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Number)object0).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(int v) {
                }
            }

        }

        @Override  // androidx.recyclerview.widget.Q0
        public int getItemCount() {
            return this.setIds.size();
        }

        public final int getSelectedPosition() {
            return this.selectedPosition;
        }

        public final l getSelectedPositionChangeListener() {
            return this.selectedPositionChangeListener;
        }

        @Override  // androidx.recyclerview.widget.Q0
        public void onBindViewHolder(z1 z10, int v) {
            this.onBindViewHolder(((com.kakao.kemoticon.EmoticonKeyboard.TabsAdapter.ViewHolder)z10), v);
        }

        public void onBindViewHolder(com.kakao.kemoticon.EmoticonKeyboard.TabsAdapter.ViewHolder emoticonKeyboard$TabsAdapter$ViewHolder0, int v) {
            A.checkNotNullParameter(emoticonKeyboard$TabsAdapter$ViewHolder0, "holder");
            emoticonKeyboard$TabsAdapter$ViewHolder0.bind(((String)this.setIds.get(v)), v == this.selectedPosition, new a(v) {
                final int $position;

                {
                    TabsAdapter.this = emoticonKeyboard$TabsAdapter0;
                    this.$position = v;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    TabsAdapter.this.setSelectedPosition(this.$position);
                }
            });
        }

        @Override  // androidx.recyclerview.widget.Q0
        public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
            return this.onCreateViewHolder(viewGroup0, v);
        }

        public com.kakao.kemoticon.EmoticonKeyboard.TabsAdapter.ViewHolder onCreateViewHolder(ViewGroup viewGroup0, int v) {
            A.checkNotNullParameter(viewGroup0, "parent");
            return new com.kakao.kemoticon.EmoticonKeyboard.TabsAdapter.ViewHolder(this.kc, viewGroup0);
        }

        @Override  // androidx.recyclerview.widget.Q0
        public void onViewAttachedToWindow(z1 z10) {
            this.onViewAttachedToWindow(((com.kakao.kemoticon.EmoticonKeyboard.TabsAdapter.ViewHolder)z10));
        }

        public void onViewAttachedToWindow(com.kakao.kemoticon.EmoticonKeyboard.TabsAdapter.ViewHolder emoticonKeyboard$TabsAdapter$ViewHolder0) {
            A.checkNotNullParameter(emoticonKeyboard$TabsAdapter$ViewHolder0, "holder");
            if(emoticonKeyboard$TabsAdapter$ViewHolder0.getAdapterPosition() == 0) {
                com.kakao.kemoticon.c c0 = new com.kakao.kemoticon.c(emoticonKeyboard$TabsAdapter$ViewHolder0.itemView);
                emoticonKeyboard$TabsAdapter$ViewHolder0.itemView.post(c0);
            }
        }

        private static final void onViewAttachedToWindow$lambda$1$lambda$0(View view0) {
            A.checkNotNullParameter(view0, "$this_run");
            view0.performAccessibilityAction(0x40, null);
            view0.sendAccessibilityEvent(8);
        }

        public final void setSelectedPosition(int v) {
            int v1 = this.selectedPosition;
            if(v == v1) {
                return;
            }
            this.selectedPosition = v;
            this.notifyItemChanged(v1);
            this.notifyItemChanged(v);
            this.selectedPositionChangeListener.invoke(v);
        }

        public final void setSelectedPositionChangeListener(l l0) {
            A.checkNotNullParameter(l0, "<set-?>");
            this.selectedPositionChangeListener = l0;
        }
    }

    private p _emoticonClickListener;
    private p _toolbarClickListener;
    private final KeyboardContext kc;
    private final AtomicBoolean sendEventAfterInit;

    public EmoticonKeyboard(Context context0, s s0, p p0, List list0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s0, "resourceUrlLookup");
        A.checkNotNullParameter(p0, "iconResourceUrlLookup");
        this(context0, s0, p0, list0, null, 0, 0x30, null);
    }

    public EmoticonKeyboard(Context context0, s s0, p p0, List list0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s0, "resourceUrlLookup");
        A.checkNotNullParameter(p0, "iconResourceUrlLookup");
        this(context0, s0, p0, list0, attributeSet0, 0, 0x20, null);
    }

    public EmoticonKeyboard(Context context0, s s0, p p0, List list0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s0, "resourceUrlLookup");
        A.checkNotNullParameter(p0, "iconResourceUrlLookup");
        super(context0, attributeSet0, v);
        this.kc = new KeyboardContext(this, s0, p0, list0);
        this.sendEventAfterInit = new AtomicBoolean(false);
        EmoticonKeyboardKt.access$inflate(this, layout.kemoticon_keyboard, true);
    }

    public EmoticonKeyboard(Context context0, s s0, p p0, List list0, AttributeSet attributeSet0, int v, int v1, kotlin.jvm.internal.s s1) {
        if((v1 & 16) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 0x20) != 0) {
            v = 0;
        }
        this(context0, s0, p0, list0, attributeSet0, v);
    }

    @f
    public final p getEmoticonClickListener() {
        throw new UnsupportedOperationException();
    }

    @f
    public final p getToolbarClickListener() {
        throw new UnsupportedOperationException();
    }

    private final void initAdapters() {
        RecyclerView recyclerView0 = (RecyclerView)this.findViewById(id.kemoticon_keyboard_tabs);
        TabsAdapter emoticonKeyboard$TabsAdapter0 = null;
        recyclerView0.setItemAnimator(null);
        recyclerView0.setAdapter(new TabsAdapter(this.kc));
        ViewPager viewPager0 = (ViewPager)this.findViewById(id.kemoticon_keyboard_pages);
        viewPager0.setAdapter(new PagesAdapter(this.kc));
        Q0 q00 = recyclerView0.getAdapter();
        if(q00 instanceof TabsAdapter) {
            emoticonKeyboard$TabsAdapter0 = (TabsAdapter)q00;
        }
        if(emoticonKeyboard$TabsAdapter0 != null) {
            emoticonKeyboard$TabsAdapter0.setSelectedPositionChangeListener(new l(this) {
                final ViewPager $pagesView;

                {
                    this.$pagesView = viewPager0;
                    EmoticonKeyboard.this = emoticonKeyboard0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Number)object0).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(int v) {
                    this.$pagesView.setCurrentItem(v);
                    if(EmoticonKeyboard.this.sendEventAfterInit.getAndSet(true)) {
                        p p0 = EmoticonKeyboard.this._toolbarClickListener;
                        if(p0 != null) {
                            Integer integer0 = v;
                            String s = (String)s0.getOrNull(EmoticonKeyboard.this.kc.getEmoticonSetIds(), v);
                            if(s == null) {
                                s = "";
                            }
                            p0.invoke(integer0, s);
                        }
                    }
                }
            });
            viewPager0.clearOnPageChangeListeners();
            viewPager0.addOnPageChangeListener(new n() {
                final TabsAdapter $tabs;

                {
                    this.$tabs = emoticonKeyboard$TabsAdapter0;
                    super();
                }

                @Override  // L1.n
                public void onPageSelected(int v) {
                    this.$tabs.setSelectedPosition(v);
                }
            });
            emoticonKeyboard$TabsAdapter0.setSelectedPosition(1);
        }
    }

    @Override  // android.view.ViewGroup
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.initAdapters();
    }

    public final void pushToHistory(Emoticon emoticon0) {
        A.checkNotNullParameter(emoticon0, "emoticon");
        if(this.kc.getEmoticonIsLarge(emoticon0.getPackId())) {
            this.kc.pushToHistory(emoticon0);
        }
    }

    public final void setEmoticonClickListener(p p0) {
        this._emoticonClickListener = p0;
    }

    public final void setToolbarClickListener(p p0) {
        this._toolbarClickListener = p0;
    }
}


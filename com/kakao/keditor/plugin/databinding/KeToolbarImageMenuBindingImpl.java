package com.kakao.keditor.plugin.databinding;

import android.util.SparseIntArray;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.O;
import androidx.databinding.W;
import androidx.databinding.h;
import com.kakao.keditor.plugin.BR;
import com.kakao.keditor.plugin.R.id;
import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.attrs.Style;
import com.kakao.keditor.plugin.attrs.item.MobileStyle;
import com.kakao.keditor.plugin.generated.callback.OnClickListener.Listener;
import com.kakao.keditor.plugin.generated.callback.OnClickListener;
import com.kakao.keditor.plugin.itemspec.menulistener.MediaMenuClickListener;
import com.kakao.keditor.plugin.pluginspec.image.ImageItem;
import com.kakao.keditor.standard.BindingAdapters;
import java.util.List;

public class KeToolbarImageMenuBindingImpl extends KeToolbarImageMenuBinding implements Listener {
    private final View.OnClickListener mCallback39;
    private final View.OnClickListener mCallback40;
    private final View.OnClickListener mCallback41;
    private final View.OnClickListener mCallback42;
    private final View.OnClickListener mCallback43;
    private final View.OnClickListener mCallback44;
    private final View.OnClickListener mCallback45;
    private long mDirtyFlags;
    private final FrameLayout mboundView0;
    private static final O sIncludes;
    private static final SparseIntArray sViewsWithIds;

    static {
        SparseIntArray sparseIntArray0 = new SparseIntArray();
        KeToolbarImageMenuBindingImpl.sViewsWithIds = sparseIntArray0;
        sparseIntArray0.put(id.ke_menu_image_edit_layout, 8);
    }

    public KeToolbarImageMenuBindingImpl(h h0, View view0) {
        this(h0, view0, W.mapBindings(h0, view0, 9, KeToolbarImageMenuBindingImpl.sIncludes, KeToolbarImageMenuBindingImpl.sViewsWithIds));
    }

    private KeToolbarImageMenuBindingImpl(h h0, View view0, Object[] arr_object) {
        super(h0, view0, 0, ((ImageView)arr_object[4]), ((ImageView)arr_object[7]), ((ImageView)arr_object[5]), ((ImageView)arr_object[2]), ((ImageView)arr_object[3]), ((ImageView)arr_object[1]), ((ImageView)arr_object[6]), ((LinearLayout)arr_object[8]));
        this.mDirtyFlags = -1L;
        this.imageAlign.setTag(null);
        this.keBtnDelete.setTag(null);
        this.keBtnImageEdit.setTag(null);
        this.keBtnImageFitContent.setTag(null);
        this.keBtnImageMatchParent.setTag(null);
        this.keBtnImageOriginCenter.setTag(null);
        this.keBtnLink.setTag(null);
        this.mboundView0 = (FrameLayout)arr_object[0];
        ((FrameLayout)arr_object[0]).setTag(null);
        this.setRootTag(view0);
        this.mCallback39 = new OnClickListener(this, 1);
        this.mCallback43 = new OnClickListener(this, 5);
        this.mCallback42 = new OnClickListener(this, 4);
        this.mCallback44 = new OnClickListener(this, 6);
        this.mCallback45 = new OnClickListener(this, 7);
        this.mCallback40 = new OnClickListener(this, 2);
        this.mCallback41 = new OnClickListener(this, 3);
        this.invalidateAll();
    }

    @Override  // com.kakao.keditor.plugin.generated.callback.OnClickListener$Listener
    public final void _internalCallbackOnClick(int v, View view0) {
        switch(v) {
            case 1: {
                MediaMenuClickListener mediaMenuClickListener0 = this.mMediaMenuListener;
                if(mediaMenuClickListener0 != null) {
                    mediaMenuClickListener0.onMobileStyleChangeClicked(MobileStyle.Origin);
                    return;
                }
                break;
            }
            case 2: {
                MediaMenuClickListener mediaMenuClickListener1 = this.mMediaMenuListener;
                if(mediaMenuClickListener1 != null) {
                    mediaMenuClickListener1.onMobileStyleChangeClicked(MobileStyle.Content);
                    return;
                }
                break;
            }
            case 3: {
                MediaMenuClickListener mediaMenuClickListener2 = this.mMediaMenuListener;
                if(mediaMenuClickListener2 != null) {
                    mediaMenuClickListener2.onMobileStyleChangeClicked(MobileStyle.Full);
                    return;
                }
                break;
            }
            case 4: {
                ImageItem imageItem0 = this.mImageItem;
                MediaMenuClickListener mediaMenuClickListener3 = this.mMediaMenuListener;
                if(mediaMenuClickListener3 != null && imageItem0 != null) {
                    Style style0 = imageItem0.getStyle();
                    if(style0 != null) {
                        mediaMenuClickListener3.onAlignmentChanged(style0.toAlignment());
                        return;
                    }
                }
                break;
            }
            case 5: {
                MediaMenuClickListener mediaMenuClickListener4 = this.mMediaMenuListener;
                if(mediaMenuClickListener4 != null) {
                    mediaMenuClickListener4.onEditImageClicked();
                    return;
                }
                break;
            }
            case 6: {
                MediaMenuClickListener mediaMenuClickListener5 = this.mMediaMenuListener;
                if(mediaMenuClickListener5 != null) {
                    mediaMenuClickListener5.onLinkClicked();
                    return;
                }
                break;
            }
            case 7: {
                MediaMenuClickListener mediaMenuClickListener6 = this.mMediaMenuListener;
                if(mediaMenuClickListener6 != null) {
                    mediaMenuClickListener6.onRemoveMenuClicked();
                    return;
                }
                break;
            }
        }
    }

    @Override  // androidx.databinding.W
    public void executeBindings() {
        int v5;
        boolean z7;
        MobileStyle mobileStyle1;
        boolean z6;
        boolean z5;
        Alignment alignment1;
        boolean z4;
        boolean z3;
        Style style0;
        String s3;
        MobileStyle mobileStyle0;
        __monitor_enter(this);
        long v = this.mDirtyFlags;
        this.mDirtyFlags = 0L;
        __monitor_exit(this);
        boolean z = this.mIsEnableImageEdit;
        List list0 = this.mImageStyles;
        boolean z1 = this.mDisplayMenu;
        ImageItem imageItem0 = this.mImageItem;
        if(Long.compare(v & 0x30L, 0L) == 0) {
            z3 = false;
            mobileStyle1 = null;
            z6 = false;
            alignment1 = null;
            z4 = false;
            z5 = false;
        }
        else {
            String s = MobileStyle.Origin.getStr();
            String s1 = MobileStyle.Content.getStr();
            String s2 = MobileStyle.Full.getStr();
            if(imageItem0 == null) {
                mobileStyle0 = null;
                s3 = null;
                style0 = null;
            }
            else {
                mobileStyle0 = imageItem0.getMobileStyle();
                s3 = imageItem0.getLink();
                style0 = imageItem0.getStyle();
            }
            String s4 = mobileStyle0 == null ? null : mobileStyle0.getStr();
            Alignment alignment0 = style0 == null ? null : style0.toAlignment();
            boolean z2 = s2 == null ? false : s2.equals(s4);
            z3 = s == null ? false : s.equals(s4);
            if(s1 == null) {
                z6 = z2;
                mobileStyle1 = mobileStyle0;
                alignment1 = alignment0;
                z5 = s3 != null;
                z4 = false;
            }
            else {
                z4 = s1.equals(s4);
                alignment1 = alignment0;
                z5 = s3 != null;
                z6 = z2;
                mobileStyle1 = mobileStyle0;
            }
        }
        if(Long.compare(v & 49L, 0L) != 0) {
            v = z ? v | 0x800L : v | 0x400L;
        }
        if(Long.compare(v & 34L, 0L) == 0) {
            z7 = false;
        }
        else {
            z7 = (list0 == null ? 0 : list0.size()) > 1;
            v |= (z7 ? 0x2280L : 0x1140L);
        }
        int v1 = Long.compare(v & 36L, 0L);
        boolean z8 = (v & 0x2000L) == 0L || list0 == null ? false : list0.contains("full");
        boolean z9 = (v & 0x200L) == 0L || list0 == null ? false : list0.contains("content");
        int v2 = (v & 0x800L) == 0L ? 0 : !(imageItem0 == null ? false : imageItem0.isGif());
        boolean z10 = (v & 0x80L) == 0L || list0 == null ? false : list0.contains("origin");
        int v3 = Long.compare(v & 34L, 0L);
        if(v3 == 0) {
            z9 = false;
            z10 = false;
            z8 = false;
        }
        else {
            if(!z7) {
                z10 = false;
            }
            if(!z7) {
                z9 = false;
            }
            if(!z7) {
                z8 = false;
            }
        }
        int v4 = Long.compare(v & 49L, 0L);
        if(v4 == 0) {
            v5 = 0;
        }
        else if(z) {
            v5 = v2;
        }
        else {
            v5 = 0;
        }
        if((v & 0x30L) != 0L) {
            BindingAdapters.alignment(this.imageAlign, alignment1);
            BindingAdapters.setSelected(this.keBtnImageFitContent, z4);
            BindingAdapters.mobileStyleVisible(this.keBtnImageFitContent, mobileStyle1);
            BindingAdapters.setSelected(this.keBtnImageMatchParent, z6);
            BindingAdapters.mobileStyleVisible(this.keBtnImageMatchParent, mobileStyle1);
            BindingAdapters.setSelected(this.keBtnImageOriginCenter, z3);
            BindingAdapters.mobileStyleVisible(this.keBtnImageOriginCenter, mobileStyle1);
            BindingAdapters.setSelected(this.keBtnLink, z5);
        }
        if((v & 0x20L) != 0L) {
            this.imageAlign.setOnClickListener(this.mCallback42);
            this.keBtnDelete.setOnClickListener(this.mCallback45);
            this.keBtnImageEdit.setOnClickListener(this.mCallback43);
            this.keBtnImageFitContent.setOnClickListener(this.mCallback40);
            this.keBtnImageMatchParent.setOnClickListener(this.mCallback41);
            this.keBtnImageOriginCenter.setOnClickListener(this.mCallback39);
            this.keBtnLink.setOnClickListener(this.mCallback44);
        }
        if(v4 != 0) {
            BindingAdapters.goneUnless(this.keBtnImageEdit, Boolean.valueOf(((boolean)v5)));
        }
        if(v3 != 0) {
            BindingAdapters.goneUnless(this.keBtnImageFitContent, Boolean.valueOf(z9));
            BindingAdapters.goneUnless(this.keBtnImageMatchParent, Boolean.valueOf(z8));
            BindingAdapters.goneUnless(this.keBtnImageOriginCenter, Boolean.valueOf(z10));
        }
        if(v1 != 0) {
            BindingAdapters.goneUnless(this.mboundView0, Boolean.valueOf(z1));
        }
    }

    @Override  // androidx.databinding.W
    public boolean hasPendingBindings() {
        __monitor_enter(this);
        if(this.mDirtyFlags != 0L) {
            __monitor_exit(this);
            return true;
        }
        __monitor_exit(this);
        return false;
    }

    @Override  // androidx.databinding.W
    public void invalidateAll() {
        __monitor_enter(this);
        this.mDirtyFlags = 0x20L;
        __monitor_exit(this);
        this.requestRebind();
    }

    @Override  // androidx.databinding.W
    public boolean onFieldChange(int v, Object object0, int v1) {
        return false;
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeToolbarImageMenuBinding
    public void setDisplayMenu(boolean z) {
        this.mDisplayMenu = z;
        __monitor_enter(this);
        this.mDirtyFlags |= 4L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.displayMenu);
        super.requestRebind();
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeToolbarImageMenuBinding
    public void setImageItem(ImageItem imageItem0) {
        this.mImageItem = imageItem0;
        __monitor_enter(this);
        this.mDirtyFlags |= 16L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.imageItem);
        super.requestRebind();
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeToolbarImageMenuBinding
    public void setImageStyles(List list0) {
        this.mImageStyles = list0;
        __monitor_enter(this);
        this.mDirtyFlags |= 2L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.imageStyles);
        super.requestRebind();
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeToolbarImageMenuBinding
    public void setIsEnableImageEdit(boolean z) {
        this.mIsEnableImageEdit = z;
        __monitor_enter(this);
        this.mDirtyFlags |= 1L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.isEnableImageEdit);
        super.requestRebind();
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeToolbarImageMenuBinding
    public void setMediaMenuListener(MediaMenuClickListener mediaMenuClickListener0) {
        this.mMediaMenuListener = mediaMenuClickListener0;
        __monitor_enter(this);
        this.mDirtyFlags |= 8L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.mediaMenuListener);
        super.requestRebind();
    }

    @Override  // androidx.databinding.W
    public boolean setVariable(int v, Object object0) {
        if(BR.isEnableImageEdit == v) {
            this.setIsEnableImageEdit(((Boolean)object0).booleanValue());
            return true;
        }
        if(BR.imageStyles == v) {
            this.setImageStyles(((List)object0));
            return true;
        }
        if(BR.displayMenu == v) {
            this.setDisplayMenu(((Boolean)object0).booleanValue());
            return true;
        }
        if(BR.mediaMenuListener == v) {
            this.setMediaMenuListener(((MediaMenuClickListener)object0));
            return true;
        }
        if(BR.imageItem == v) {
            this.setImageItem(((ImageItem)object0));
            return true;
        }
        return false;
    }
}


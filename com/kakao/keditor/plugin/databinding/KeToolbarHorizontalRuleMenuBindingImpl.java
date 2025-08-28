package com.kakao.keditor.plugin.databinding;

import android.util.SparseIntArray;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.O;
import androidx.databinding.W;
import androidx.databinding.h;
import com.kakao.keditor.plugin.BR;
import com.kakao.keditor.plugin.R.id;
import com.kakao.keditor.plugin.generated.callback.OnClickListener.Listener;
import com.kakao.keditor.plugin.generated.callback.OnClickListener;
import com.kakao.keditor.plugin.itemspec.horizontalrule.HorizontalRuleItem;
import com.kakao.keditor.plugin.itemspec.horizontalrule.HorizontalRuleMenuClickListener;
import com.kakao.keditor.standard.BindingAdapters;
import com.kakao.keditor.toolbar.category.ToolbarCategory;

public class KeToolbarHorizontalRuleMenuBindingImpl extends KeToolbarHorizontalRuleMenuBinding implements Listener {
    private final View.OnClickListener mCallback15;
    private final View.OnClickListener mCallback16;
    private final View.OnClickListener mCallback17;
    private final View.OnClickListener mCallback18;
    private final View.OnClickListener mCallback19;
    private final View.OnClickListener mCallback20;
    private final View.OnClickListener mCallback21;
    private final View.OnClickListener mCallback22;
    private final View.OnClickListener mCallback23;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;
    private static final O sIncludes;
    private static final SparseIntArray sViewsWithIds;

    static {
        SparseIntArray sparseIntArray0 = new SparseIntArray();
        KeToolbarHorizontalRuleMenuBindingImpl.sViewsWithIds = sparseIntArray0;
        sparseIntArray0.put(id.ke_menu_horizontal_rule_scroll_view, 10);
    }

    public KeToolbarHorizontalRuleMenuBindingImpl(h h0, View view0) {
        this(h0, view0, W.mapBindings(h0, view0, 11, KeToolbarHorizontalRuleMenuBindingImpl.sIncludes, KeToolbarHorizontalRuleMenuBindingImpl.sViewsWithIds));
    }

    private KeToolbarHorizontalRuleMenuBindingImpl(h h0, View view0, Object[] arr_object) {
        super(h0, view0, 0, ((ImageView)arr_object[9]), ((HorizontalScrollView)arr_object[10]), ((ImageView)arr_object[1]), ((ImageView)arr_object[2]), ((ImageView)arr_object[3]), ((ImageView)arr_object[4]), ((ImageView)arr_object[5]), ((ImageView)arr_object[6]), ((ImageView)arr_object[7]), ((ImageView)arr_object[8]));
        this.mDirtyFlags = -1L;
        this.keBtnDelete.setTag(null);
        this.keMenuHorizontalRuleStyle1.setTag(null);
        this.keMenuHorizontalRuleStyle2.setTag(null);
        this.keMenuHorizontalRuleStyle3.setTag(null);
        this.keMenuHorizontalRuleStyle4.setTag(null);
        this.keMenuHorizontalRuleStyle5.setTag(null);
        this.keMenuHorizontalRuleStyle6.setTag(null);
        this.keMenuHorizontalRuleStyle7.setTag(null);
        this.keMenuHorizontalRuleStyle8.setTag(null);
        this.mboundView0 = (LinearLayout)arr_object[0];
        ((LinearLayout)arr_object[0]).setTag(null);
        this.setRootTag(view0);
        this.mCallback17 = new OnClickListener(this, 3);
        this.mCallback15 = new OnClickListener(this, 1);
        this.mCallback23 = new OnClickListener(this, 9);
        this.mCallback21 = new OnClickListener(this, 7);
        this.mCallback19 = new OnClickListener(this, 5);
        this.mCallback20 = new OnClickListener(this, 6);
        this.mCallback16 = new OnClickListener(this, 2);
        this.mCallback22 = new OnClickListener(this, 8);
        this.mCallback18 = new OnClickListener(this, 4);
        this.invalidateAll();
    }

    @Override  // com.kakao.keditor.plugin.generated.callback.OnClickListener$Listener
    public final void _internalCallbackOnClick(int v, View view0) {
        switch(v) {
            case 1: {
                HorizontalRuleItem horizontalRuleItem0 = this.mHorizontalRule;
                HorizontalRuleMenuClickListener horizontalRuleMenuClickListener0 = this.mListener;
                if(horizontalRuleMenuClickListener0 != null) {
                    horizontalRuleMenuClickListener0.setStyle(horizontalRuleItem0, "style1");
                    return;
                }
                break;
            }
            case 2: {
                HorizontalRuleItem horizontalRuleItem1 = this.mHorizontalRule;
                HorizontalRuleMenuClickListener horizontalRuleMenuClickListener1 = this.mListener;
                if(horizontalRuleMenuClickListener1 != null) {
                    horizontalRuleMenuClickListener1.setStyle(horizontalRuleItem1, "style2");
                    return;
                }
                break;
            }
            case 3: {
                HorizontalRuleItem horizontalRuleItem2 = this.mHorizontalRule;
                HorizontalRuleMenuClickListener horizontalRuleMenuClickListener2 = this.mListener;
                if(horizontalRuleMenuClickListener2 != null) {
                    horizontalRuleMenuClickListener2.setStyle(horizontalRuleItem2, "style3");
                    return;
                }
                break;
            }
            case 4: {
                HorizontalRuleItem horizontalRuleItem3 = this.mHorizontalRule;
                HorizontalRuleMenuClickListener horizontalRuleMenuClickListener3 = this.mListener;
                if(horizontalRuleMenuClickListener3 != null) {
                    horizontalRuleMenuClickListener3.setStyle(horizontalRuleItem3, "style4");
                    return;
                }
                break;
            }
            case 5: {
                HorizontalRuleItem horizontalRuleItem4 = this.mHorizontalRule;
                HorizontalRuleMenuClickListener horizontalRuleMenuClickListener4 = this.mListener;
                if(horizontalRuleMenuClickListener4 != null) {
                    horizontalRuleMenuClickListener4.setStyle(horizontalRuleItem4, "style5");
                    return;
                }
                break;
            }
            case 6: {
                HorizontalRuleItem horizontalRuleItem5 = this.mHorizontalRule;
                HorizontalRuleMenuClickListener horizontalRuleMenuClickListener5 = this.mListener;
                if(horizontalRuleMenuClickListener5 != null) {
                    horizontalRuleMenuClickListener5.setStyle(horizontalRuleItem5, "style6");
                    return;
                }
                break;
            }
            case 7: {
                HorizontalRuleItem horizontalRuleItem6 = this.mHorizontalRule;
                HorizontalRuleMenuClickListener horizontalRuleMenuClickListener6 = this.mListener;
                if(horizontalRuleMenuClickListener6 != null) {
                    horizontalRuleMenuClickListener6.setStyle(horizontalRuleItem6, "style7");
                    return;
                }
                break;
            }
            case 8: {
                HorizontalRuleItem horizontalRuleItem7 = this.mHorizontalRule;
                HorizontalRuleMenuClickListener horizontalRuleMenuClickListener7 = this.mListener;
                if(horizontalRuleMenuClickListener7 != null) {
                    horizontalRuleMenuClickListener7.setStyle(horizontalRuleItem7, "style8");
                    return;
                }
                break;
            }
            case 9: {
                HorizontalRuleMenuClickListener horizontalRuleMenuClickListener8 = this.mListener;
                if(horizontalRuleMenuClickListener8 != null) {
                    horizontalRuleMenuClickListener8.removeItem();
                    return;
                }
                break;
            }
        }
    }

    @Override  // androidx.databinding.W
    public void executeBindings() {
        boolean z8;
        boolean z7;
        boolean z6;
        boolean z5;
        boolean z4;
        boolean z3;
        boolean z2;
        boolean z1;
        __monitor_enter(this);
        long v = this.mDirtyFlags;
        this.mDirtyFlags = 0L;
        __monitor_exit(this);
        boolean z = this.mDisplayMenu;
        HorizontalRuleItem horizontalRuleItem0 = this.mHorizontalRule;
        int v1 = Long.compare(17L & v, 0L);
        int v2 = Long.compare(20L & v, 0L);
        if(v2 == 0 || horizontalRuleItem0 == null) {
            z1 = false;
            z8 = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
        }
        else {
            z1 = horizontalRuleItem0.equals(3);
            z2 = horizontalRuleItem0.equals(8);
            z3 = horizontalRuleItem0.equals(1);
            z4 = horizontalRuleItem0.equals(4);
            z5 = horizontalRuleItem0.equals(5);
            z6 = horizontalRuleItem0.equals(6);
            z7 = horizontalRuleItem0.equals(2);
            z8 = horizontalRuleItem0.equals(7);
        }
        if((v & 16L) != 0L) {
            this.keBtnDelete.setOnClickListener(this.mCallback23);
            this.keMenuHorizontalRuleStyle1.setOnClickListener(this.mCallback15);
            this.keMenuHorizontalRuleStyle2.setOnClickListener(this.mCallback16);
            this.keMenuHorizontalRuleStyle3.setOnClickListener(this.mCallback17);
            this.keMenuHorizontalRuleStyle4.setOnClickListener(this.mCallback18);
            this.keMenuHorizontalRuleStyle5.setOnClickListener(this.mCallback19);
            this.keMenuHorizontalRuleStyle6.setOnClickListener(this.mCallback20);
            this.keMenuHorizontalRuleStyle7.setOnClickListener(this.mCallback21);
            this.keMenuHorizontalRuleStyle8.setOnClickListener(this.mCallback22);
        }
        if(v2 != 0) {
            BindingAdapters.setSelected(this.keMenuHorizontalRuleStyle1, z3);
            BindingAdapters.setSelected(this.keMenuHorizontalRuleStyle2, z7);
            BindingAdapters.setSelected(this.keMenuHorizontalRuleStyle3, z1);
            BindingAdapters.setSelected(this.keMenuHorizontalRuleStyle4, z4);
            BindingAdapters.setSelected(this.keMenuHorizontalRuleStyle5, z5);
            BindingAdapters.setSelected(this.keMenuHorizontalRuleStyle6, z6);
            BindingAdapters.setSelected(this.keMenuHorizontalRuleStyle7, z8);
            BindingAdapters.setSelected(this.keMenuHorizontalRuleStyle8, z2);
        }
        if(v1 != 0) {
            BindingAdapters.goneUnless(this.mboundView0, Boolean.valueOf(z));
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
        this.mDirtyFlags = 16L;
        __monitor_exit(this);
        this.requestRebind();
    }

    @Override  // androidx.databinding.W
    public boolean onFieldChange(int v, Object object0, int v1) {
        return false;
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeToolbarHorizontalRuleMenuBinding
    public void setActiveCategory(ToolbarCategory toolbarCategory0) {
        this.mActiveCategory = toolbarCategory0;
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeToolbarHorizontalRuleMenuBinding
    public void setDisplayMenu(boolean z) {
        this.mDisplayMenu = z;
        __monitor_enter(this);
        this.mDirtyFlags |= 1L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.displayMenu);
        super.requestRebind();
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeToolbarHorizontalRuleMenuBinding
    public void setHorizontalRule(HorizontalRuleItem horizontalRuleItem0) {
        this.mHorizontalRule = horizontalRuleItem0;
        __monitor_enter(this);
        this.mDirtyFlags |= 4L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.horizontalRule);
        super.requestRebind();
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeToolbarHorizontalRuleMenuBinding
    public void setListener(HorizontalRuleMenuClickListener horizontalRuleMenuClickListener0) {
        this.mListener = horizontalRuleMenuClickListener0;
        __monitor_enter(this);
        this.mDirtyFlags |= 2L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override  // androidx.databinding.W
    public boolean setVariable(int v, Object object0) {
        if(BR.displayMenu == v) {
            this.setDisplayMenu(((Boolean)object0).booleanValue());
            return true;
        }
        if(BR.listener == v) {
            this.setListener(((HorizontalRuleMenuClickListener)object0));
            return true;
        }
        if(BR.horizontalRule == v) {
            this.setHorizontalRule(((HorizontalRuleItem)object0));
            return true;
        }
        if(BR.activeCategory == v) {
            this.setActiveCategory(((ToolbarCategory)object0));
            return true;
        }
        return false;
    }
}


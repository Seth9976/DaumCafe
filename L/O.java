package l;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface.OnKeyListener;
import android.content.DialogInterface.OnMultiChoiceClickListener;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.ListAdapter;
import android.widget.SimpleCursorAdapter;
import androidx.appcompat.app.AlertController.RecycleListView;

public final class o {
    public ListAdapter mAdapter;
    public boolean mCancelable;
    public int mCheckedItem;
    public boolean[] mCheckedItems;
    public final Context mContext;
    public Cursor mCursor;
    public View mCustomTitleView;
    public boolean mForceInverseBackground;
    public Drawable mIcon;
    public int mIconAttrId;
    public int mIconId;
    public final LayoutInflater mInflater;
    public String mIsCheckedColumn;
    public boolean mIsMultiChoice;
    public boolean mIsSingleChoice;
    public CharSequence[] mItems;
    public String mLabelColumn;
    public CharSequence mMessage;
    public Drawable mNegativeButtonIcon;
    public DialogInterface.OnClickListener mNegativeButtonListener;
    public CharSequence mNegativeButtonText;
    public Drawable mNeutralButtonIcon;
    public DialogInterface.OnClickListener mNeutralButtonListener;
    public CharSequence mNeutralButtonText;
    public DialogInterface.OnCancelListener mOnCancelListener;
    public DialogInterface.OnMultiChoiceClickListener mOnCheckboxClickListener;
    public DialogInterface.OnClickListener mOnClickListener;
    public DialogInterface.OnDismissListener mOnDismissListener;
    public AdapterView.OnItemSelectedListener mOnItemSelectedListener;
    public DialogInterface.OnKeyListener mOnKeyListener;
    public n mOnPrepareListViewListener;
    public Drawable mPositiveButtonIcon;
    public DialogInterface.OnClickListener mPositiveButtonListener;
    public CharSequence mPositiveButtonText;
    public boolean mRecycleOnMeasure;
    public CharSequence mTitle;
    public View mView;
    public int mViewLayoutResId;
    public int mViewSpacingBottom;
    public int mViewSpacingLeft;
    public int mViewSpacingRight;
    public boolean mViewSpacingSpecified;
    public int mViewSpacingTop;

    public o(Context context0) {
        super();
        this.mIconId = 0;
        this.mIconAttrId = 0;
        this.mViewSpacingSpecified = false;
        this.mCheckedItem = -1;
        this.mRecycleOnMeasure = true;
        this.mContext = context0;
        this.mCancelable = true;
        this.mInflater = (LayoutInflater)context0.getSystemService("layout_inflater");
    }

    public void apply(r r0) {
        ListAdapter listAdapter0;
        View view0 = this.mCustomTitleView;
        if(view0 == null) {
            CharSequence charSequence0 = this.mTitle;
            if(charSequence0 != null) {
                r0.setTitle(charSequence0);
            }
            Drawable drawable0 = this.mIcon;
            if(drawable0 != null) {
                r0.setIcon(drawable0);
            }
            int v = this.mIconId;
            if(v != 0) {
                r0.setIcon(v);
            }
            int v1 = this.mIconAttrId;
            if(v1 != 0) {
                r0.setIcon(r0.getIconAttributeResId(v1));
            }
        }
        else {
            r0.setCustomTitle(view0);
        }
        CharSequence charSequence1 = this.mMessage;
        if(charSequence1 != null) {
            r0.setMessage(charSequence1);
        }
        CharSequence charSequence2 = this.mPositiveButtonText;
        if(charSequence2 != null || this.mPositiveButtonIcon != null) {
            r0.setButton(-1, charSequence2, this.mPositiveButtonListener, null, this.mPositiveButtonIcon);
        }
        CharSequence charSequence3 = this.mNegativeButtonText;
        if(charSequence3 != null || this.mNegativeButtonIcon != null) {
            r0.setButton(-2, charSequence3, this.mNegativeButtonListener, null, this.mNegativeButtonIcon);
        }
        CharSequence charSequence4 = this.mNeutralButtonText;
        if(charSequence4 != null || this.mNeutralButtonIcon != null) {
            r0.setButton(-3, charSequence4, this.mNeutralButtonListener, null, this.mNeutralButtonIcon);
        }
        if(this.mItems != null || this.mCursor != null || this.mAdapter != null) {
            AlertController.RecycleListView alertController$RecycleListView0 = (AlertController.RecycleListView)this.mInflater.inflate(r0.L, null);
            if(!this.mIsMultiChoice) {
                int v2 = this.mIsSingleChoice ? r0.N : r0.O;
                if(this.mCursor == null) {
                    listAdapter0 = this.mAdapter;
                    if(listAdapter0 == null) {
                        listAdapter0 = new q(this.mContext, v2, 0x1020014, this.mItems);
                    }
                }
                else {
                    listAdapter0 = new SimpleCursorAdapter(this.mContext, v2, this.mCursor, new String[]{this.mLabelColumn}, new int[]{0x1020014});
                }
            }
            else if(this.mCursor == null) {
                listAdapter0 = new j(this, this.mContext, r0.M, this.mItems, alertController$RecycleListView0);
            }
            else {
                listAdapter0 = new k(this, this.mContext, this.mCursor, alertController$RecycleListView0, r0);
            }
            r0.H = listAdapter0;
            r0.I = this.mCheckedItem;
            if(this.mOnClickListener != null) {
                alertController$RecycleListView0.setOnItemClickListener(new l(this, r0));
            }
            else if(this.mOnCheckboxClickListener != null) {
                alertController$RecycleListView0.setOnItemClickListener(new m(this, alertController$RecycleListView0, r0));
            }
            AdapterView.OnItemSelectedListener adapterView$OnItemSelectedListener0 = this.mOnItemSelectedListener;
            if(adapterView$OnItemSelectedListener0 != null) {
                alertController$RecycleListView0.setOnItemSelectedListener(adapterView$OnItemSelectedListener0);
            }
            if(this.mIsSingleChoice) {
                alertController$RecycleListView0.setChoiceMode(1);
            }
            else if(this.mIsMultiChoice) {
                alertController$RecycleListView0.setChoiceMode(2);
            }
            r0.g = alertController$RecycleListView0;
        }
        View view1 = this.mView;
        if(view1 != null) {
            if(this.mViewSpacingSpecified) {
                r0.setView(view1, this.mViewSpacingLeft, this.mViewSpacingTop, this.mViewSpacingRight, this.mViewSpacingBottom);
                return;
            }
            r0.setView(view1);
            return;
        }
        int v3 = this.mViewLayoutResId;
        if(v3 != 0) {
            r0.setView(v3);
        }
    }
}


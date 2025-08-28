package com.kakao.keditor.plugin.extension;

import android.content.Context;
import android.content.res.Resources.NotFoundException;
import android.os.Bundle;
import android.view.View.AccessibilityDelegate;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.reflect.d;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001A3\u0010\u0007\u001A\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u00012\u0016\u0010\u0005\u001A\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u0003\"\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001A3\u0010\u0007\u001A\u00020\u0006*\u00020\u00002\u0006\u0010\n\u001A\u00020\t2\u0016\u0010\u0005\u001A\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u0003\"\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\u000B\u001A[\u0010\u0015\u001A\u00020\u0006*\u00020\u00002\u0010\b\u0002\u0010\r\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u00000\f2\n\b\u0002\u0010\u000E\u001A\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\u00012\u0010\b\u0002\u0010\u0012\u001A\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\n\b\u0002\u0010\u0014\u001A\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001A\u0013\u0010\u0018\u001A\u00020\u0013*\u00020\u0017H\u0000¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001A"}, d2 = {"Landroid/view/View;", "", "templateResId", "", "", "args", "Lkotlin/L;", "setContentDescriptionWith", "(Landroid/view/View;I[Ljava/lang/Object;)V", "", "template", "(Landroid/view/View;Ljava/lang/String;[Ljava/lang/Object;)V", "Lkotlin/reflect/d;", "kClazz", "hint", "clickActionRes", "", "Lcom/kakao/keditor/plugin/extension/CustomAction;", "customActions", "", "talkBackIsSelected", "applyAccessibilityInfo", "(Landroid/view/View;Lkotlin/reflect/d;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Boolean;)V", "Landroid/content/Context;", "isAccessibilityEnabled", "(Landroid/content/Context;)Z", "commonplugins_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class ContentDescriptionKt {
    public static final void applyAccessibilityInfo(View view0, d d0, String s, Integer integer0, List list0, Boolean boolean0) {
        A.checkNotNullParameter(view0, "<this>");
        A.checkNotNullParameter(d0, "kClazz");
        view0.setAccessibilityDelegate(new View.AccessibilityDelegate(d0, boolean0, s, integer0, list0, view0) {
            final Integer $clickActionRes;
            final List $customActions;
            final String $hint;
            final d $kClazz;
            final Boolean $talkBackIsSelected;
            final View $this_applyAccessibilityInfo;

            {
                this.$kClazz = d0;
                this.$talkBackIsSelected = boolean0;
                this.$hint = s;
                this.$clickActionRes = integer0;
                this.$customActions = list0;
                this.$this_applyAccessibilityInfo = view0;
                super();
            }

            @Override  // android.view.View$AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view0, AccessibilityNodeInfo accessibilityNodeInfo0) {
                A.checkNotNullParameter(view0, "host");
                A.checkNotNullParameter(accessibilityNodeInfo0, "info");
                super.onInitializeAccessibilityNodeInfo(view0, accessibilityNodeInfo0);
                accessibilityNodeInfo0.setClassName(this.$kClazz.getQualifiedName());
                if(A.areEqual(this.$talkBackIsSelected, Boolean.FALSE)) {
                    accessibilityNodeInfo0.setSelected(false);
                }
                String s = this.$hint;
                if(s != null) {
                    accessibilityNodeInfo0.setHintText(s);
                }
                Integer integer0 = this.$clickActionRes;
                if(integer0 != null) {
                    try {
                        String s1 = this.$this_applyAccessibilityInfo.getResources().getString(((int)integer0));
                        A.checkNotNullExpressionValue(s1, "getString(...)");
                        accessibilityNodeInfo0.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, s1));
                    }
                    catch(Resources.NotFoundException resources$NotFoundException0) {
                        resources$NotFoundException0.printStackTrace();
                    }
                }
                List list0 = this.$customActions;
                if(list0 != null) {
                    View view1 = this.$this_applyAccessibilityInfo;
                    for(Object object0: list0) {
                        accessibilityNodeInfo0.addAction(new AccessibilityNodeInfo.AccessibilityAction(((CustomAction)object0).getActionIdRes(), view1.getContext().getString(((CustomAction)object0).getActionNameRes())));
                    }
                }
            }

            @Override  // android.view.View$AccessibilityDelegate
            public boolean performAccessibilityAction(View view0, int v, Bundle bundle0) {
                A.checkNotNullParameter(view0, "host");
                List list0 = this.$customActions;
                if(list0 != null) {
                    Object object0 = null;
                    for(Object object1: list0) {
                        if(((CustomAction)object1).getActionIdRes() == v) {
                            object0 = object1;
                            break;
                        }
                    }
                    if(((CustomAction)object0) != null) {
                        ((CustomAction)object0).getAction().invoke();
                        return true;
                    }
                }
                return super.performAccessibilityAction(view0, v, bundle0);
            }
        });
    }

    public static void applyAccessibilityInfo$default(View view0, d d0, String s, Integer integer0, List list0, Boolean boolean0, int v, Object object0) {
        if((v & 1) != 0) {
            d0 = G.getOrCreateKotlinClass(view0.getClass());
        }
        ContentDescriptionKt.applyAccessibilityInfo(view0, d0, ((v & 2) == 0 ? s : null), ((v & 4) == 0 ? integer0 : null), ((v & 8) == 0 ? list0 : null), ((v & 16) == 0 ? boolean0 : null));
    }

    public static final boolean isAccessibilityEnabled(Context context0) {
        A.checkNotNullParameter(context0, "<this>");
        Object object0 = context0.getSystemService("accessibility");
        AccessibilityManager accessibilityManager0 = object0 instanceof AccessibilityManager ? ((AccessibilityManager)object0) : null;
        if(accessibilityManager0 != null && accessibilityManager0.isEnabled()) {
            List list0 = accessibilityManager0.getEnabledAccessibilityServiceList(1);
            A.checkNotNull(list0);
            return !list0.isEmpty();
        }
        return false;
    }

    public static final void setContentDescriptionWith(View view0, int v, Object[] arr_object) {
        String s;
        A.checkNotNullParameter(view0, "<this>");
        A.checkNotNullParameter(arr_object, "args");
        try {
            s = "";
            s = view0.getResources().getString(v, Arrays.copyOf(arr_object, arr_object.length));
        }
        catch(Resources.NotFoundException unused_ex) {
        }
        A.checkNotNull(s);
        view0.setContentDescription(s);
    }

    public static final void setContentDescriptionWith(View view0, String s, Object[] arr_object) {
        String s1;
        A.checkNotNullParameter(view0, "<this>");
        A.checkNotNullParameter(s, "template");
        A.checkNotNullParameter(arr_object, "args");
        try {
            Object[] arr_object1 = Arrays.copyOf(arr_object, arr_object.length);
            s1 = String.format(s, Arrays.copyOf(arr_object1, arr_object1.length));
            A.checkNotNullExpressionValue(s1, "format(...)");
        }
        catch(Resources.NotFoundException unused_ex) {
            s1 = "";
        }
        view0.setContentDescription(s1);
    }
}


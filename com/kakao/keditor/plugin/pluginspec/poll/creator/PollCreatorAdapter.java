package com.kakao.keditor.plugin.pluginspec.poll.creator;

import U7.a;
import U7.l;
import android.app.DatePickerDialog.OnDateSetListener;
import android.app.DatePickerDialog;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.attrs.item.Location;
import com.kakao.keditor.plugin.itemspec.poll.PollSubItem;
import com.kakao.keditor.plugin.pluginspec.poll.PollFooterItem;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import l.w;

@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0012\u0010\b\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0010\b\u0002\u0010\n\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t\u00A2\u0006\u0004\b\u000B\u0010\fJ\u001F\u0010\u0010\u001A\u00020\u00022\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u000F\u001A\u00020\u0006H\u0016\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001A\u00020\u00062\u0006\u0010\u0012\u001A\u00020\u0006H\u0016\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u000F\u0010\u0015\u001A\u00020\u0006H\u0016\u00A2\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001A\u00020\u0006\u00A2\u0006\u0004\b\u0017\u0010\u0016J\u001F\u0010\u0019\u001A\u00020\u00072\u0006\u0010\u0018\u001A\u00020\u00022\u0006\u0010\u0012\u001A\u00020\u0006H\u0016\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u0015\u0010\u001D\u001A\u00020\u00072\u0006\u0010\u001C\u001A\u00020\u001B\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u001B\u0010\"\u001A\u00020\u00072\f\u0010!\u001A\b\u0012\u0004\u0012\u00020 0\u001F\u00A2\u0006\u0004\b\"\u0010#J\r\u0010%\u001A\u00020$\u00A2\u0006\u0004\b%\u0010&J\u0013\u0010\'\u001A\b\u0012\u0004\u0012\u00020 0\u001F\u00A2\u0006\u0004\b\'\u0010(J\u001D\u0010+\u001A\u00020\u00072\u0006\u0010)\u001A\u00020\u00062\u0006\u0010*\u001A\u00020\u0006\u00A2\u0006\u0004\b+\u0010,J\u000F\u0010.\u001A\u00020-H\u0002\u00A2\u0006\u0004\b.\u0010/J\u0017\u00101\u001A\u00020\u00072\u0006\u00100\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b1\u00102J7\u0010:\u001A\u00020\u00072\u0006\u0010\u0004\u001A\u0002032\u0006\u00105\u001A\u0002042\u0006\u00107\u001A\u0002062\u0006\u00108\u001A\u0002062\u0006\u00109\u001A\u000206H\u0002\u00A2\u0006\u0004\b:\u0010;R\u0017\u0010\u0004\u001A\u00020\u00038\u0006\u00A2\u0006\f\n\u0004\b\u0004\u0010<\u001A\u0004\b=\u0010>R#\u0010\b\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0006\u00A2\u0006\f\n\u0004\b\b\u0010?\u001A\u0004\b@\u0010AR\u001C\u0010\n\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\n\u0010BR\u001D\u0010D\u001A\b\u0012\u0004\u0012\u00020 0C8\u0006\u00A2\u0006\f\n\u0004\bD\u0010E\u001A\u0004\bF\u0010(R\"\u0010G\u001A\u00020\u001B8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bG\u0010H\u001A\u0004\bI\u0010J\"\u0004\bK\u0010\u001ER\u0014\u0010L\u001A\u00020\u00068\u0002X\u0082D\u00A2\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010N\u001A\u00020\u00068\u0002X\u0082D\u00A2\u0006\u0006\n\u0004\bN\u0010MR\u0014\u0010O\u001A\u00020-8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bO\u0010PR$\u0010R\u001A\u0004\u0018\u00010Q8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bR\u0010S\u001A\u0004\bT\u0010U\"\u0004\bV\u0010WR0\u0010X\u001A\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00058\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bX\u0010?\u001A\u0004\bY\u0010A\"\u0004\bZ\u0010[R\"\u0010\\\u001A\u00020\u00068\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\\\u0010M\u001A\u0004\b]\u0010\u0016\"\u0004\b^\u00102R\u0016\u0010`\u001A\u0004\u0018\u00010_8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b`\u0010aR\u001C\u0010c\u001A\n b*\u0004\u0018\u000106068\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bc\u0010dR\u001C\u0010e\u001A\n b*\u0004\u0018\u000106068\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\be\u0010dR\u0017\u0010f\u001A\u0002068\u0006\u00A2\u0006\f\n\u0004\bf\u0010d\u001A\u0004\bg\u0010hR\"\u0010i\u001A\u0002068\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bi\u0010d\u001A\u0004\bj\u0010h\"\u0004\bk\u0010lR$\u0010m\u001A\u0004\u0018\u00010\u001B8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bm\u0010H\u001A\u0004\bn\u0010J\"\u0004\bo\u0010\u001ER$\u0010p\u001A\u0004\u0018\u00010\u001B8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bp\u0010H\u001A\u0004\bq\u0010J\"\u0004\br\u0010\u001ER\u0016\u0010s\u001A\u00020\u00068\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bs\u0010M\u00A8\u0006t"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollCreatorAdapter;", "Landroidx/recyclerview/widget/Q0;", "Landroidx/recyclerview/widget/z1;", "Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollCreatorActivity;", "activity", "Lkotlin/Function1;", "", "Lkotlin/L;", "onRemovePollImageClicked", "Lkotlin/Function0;", "onRequestAddPollImage", "<init>", "(Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollCreatorActivity;LU7/l;LU7/a;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/z1;", "position", "getItemViewType", "(I)I", "getItemCount", "()I", "getDataSize", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/z1;I)V", "", "path", "setPollImage", "(Ljava/lang/String;)V", "", "Lcom/kakao/keditor/plugin/itemspec/poll/PollSubItem;", "children", "setItems", "(Ljava/util/List;)V", "", "isInvalidItems", "()Z", "getValidItems", "()Ljava/util/List;", "from", "to", "onItemMove", "(II)V", "Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollItemListener;", "createPollItemListener", "()Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollItemListener;", "index", "requestPollImage", "(I)V", "Ll/w;", "Landroid/app/DatePickerDialog$OnDateSetListener;", "dateChangeListener", "Ljava/util/Calendar;", "showDate", "minimumDate", "maximumDate", "selectDatePicker", "(Ll/w;Landroid/app/DatePickerDialog$OnDateSetListener;Ljava/util/Calendar;Ljava/util/Calendar;Ljava/util/Calendar;)V", "Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollCreatorActivity;", "getActivity", "()Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollCreatorActivity;", "LU7/l;", "getOnRemovePollImageClicked", "()LU7/l;", "LU7/a;", "", "items", "Ljava/util/List;", "getItems", "pollId", "Ljava/lang/String;", "getPollId", "()Ljava/lang/String;", "setPollId", "validItemLimit", "I", "defaultItemCount", "itemListener", "Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollItemListener;", "Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollDataUpdateListener;", "pollDataUpdateListener", "Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollDataUpdateListener;", "getPollDataUpdateListener", "()Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollDataUpdateListener;", "setPollDataUpdateListener", "(Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollDataUpdateListener;)V", "onItemCountChangedListener", "getOnItemCountChangedListener", "setOnItemCountChangedListener", "(LU7/l;)V", "pickCount", "getPickCount", "setPickCount", "Landroid/graphics/Typeface;", "defaultTypeFace", "Landroid/graphics/Typeface;", "kotlin.jvm.PlatformType", "today", "Ljava/util/Calendar;", "pickerMaxDate", "startSelectedDate", "getStartSelectedDate", "()Ljava/util/Calendar;", "endSelectedDate", "getEndSelectedDate", "setEndSelectedDate", "(Ljava/util/Calendar;)V", "startDate", "getStartDate", "setStartDate", "endDate", "getEndDate", "setEndDate", "requestImageIndex", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class PollCreatorAdapter extends Q0 {
    private final PollCreatorActivity activity;
    private final int defaultItemCount;
    private final Typeface defaultTypeFace;
    private String endDate;
    private Calendar endSelectedDate;
    private final PollItemListener itemListener;
    private final List items;
    private l onItemCountChangedListener;
    private final l onRemovePollImageClicked;
    private final a onRequestAddPollImage;
    private int pickCount;
    private final Calendar pickerMaxDate;
    private PollDataUpdateListener pollDataUpdateListener;
    private String pollId;
    private int requestImageIndex;
    private String startDate;
    private final Calendar startSelectedDate;
    private final Calendar today;
    private final int validItemLimit;

    public PollCreatorAdapter(PollCreatorActivity pollCreatorActivity0, l l0, a a0) {
        A.checkNotNullParameter(pollCreatorActivity0, "activity");
        A.checkNotNullParameter(l0, "onRemovePollImageClicked");
        super();
        this.activity = pollCreatorActivity0;
        this.onRemovePollImageClicked = l0;
        this.onRequestAddPollImage = a0;
        this.items = new ArrayList();
        this.pollId = "";
        this.validItemLimit = 2;
        this.defaultItemCount = 3;
        this.itemListener = this.createPollItemListener();
        this.pickCount = 1;
        this.defaultTypeFace = Keditor.INSTANCE.getCustomFont();
        Calendar calendar0 = Calendar.getInstance();
        this.today = calendar0;
        Calendar calendar1 = Calendar.getInstance();
        calendar1.set(calendar0.get(1) + 4, 11, 0x1F);
        this.pickerMaxDate = calendar1;
        Object object0 = calendar0.clone();
        A.checkNotNull(object0, "null cannot be cast to non-null type java.util.Calendar");
        this.startSelectedDate = (Calendar)object0;
        Object object1 = ((Calendar)object0).clone();
        A.checkNotNull(object1, "null cannot be cast to non-null type java.util.Calendar");
        ((Calendar)object1).add(5, 6);
        this.endSelectedDate = (Calendar)object1;
        this.startDate = PollCreatorConstKt.getCalendarDateDisplayFormat().format(((Calendar)object0).getTime());
        this.endDate = PollCreatorConstKt.getCalendarDateDisplayFormat().format(this.endSelectedDate.getTime());
        this.requestImageIndex = -1;
        for(int v = 0; v < 3; ++v) {
            PollSubItem pollSubItem0 = new PollSubItem();
            this.items.add(pollSubItem0);
        }
    }

    public PollCreatorAdapter(PollCreatorActivity pollCreatorActivity0, l l0, a a0, int v, s s0) {
        if((v & 4) != 0) {
            a0 = null;
        }
        this(pollCreatorActivity0, l0, a0);
    }

    private final PollItemListener createPollItemListener() {
        return new PollItemListener() {
            {
                PollCreatorAdapter.this = pollCreatorAdapter0;
                super();
            }

            @Override  // com.kakao.keditor.plugin.pluginspec.poll.creator.PollItemListener
            public void add(int v) {
                PollCreatorAdapter.this.getItems().add(new PollSubItem());
                if(PollCreatorAdapter.this.getItems().size() < 20) {
                    PollCreatorAdapter.this.notifyItemInserted(PollCreatorAdapter.this.getItems().size() - 1);
                }
                else if(PollCreatorAdapter.this.getItems().size() == 20) {
                    int v1 = PollCreatorAdapter.this.getItemCount();
                    PollCreatorAdapter.this.notifyItemRangeChanged(PollCreatorAdapter.this.getItems().size() - 1, v1 - 1);
                }
                l l0 = PollCreatorAdapter.this.getOnItemCountChangedListener();
                if(l0 != null) {
                    l0.invoke(v);
                }
                Keditor.clickEvent$default(Keditor.INSTANCE, "kPoll", "addItem", null, 4, null);
            }

            @Override  // com.kakao.keditor.plugin.pluginspec.poll.creator.PollItemListener
            public void clickEndDate() {
                b b0 = new b(PollCreatorAdapter.this, 0);
                PollCreatorActivity pollCreatorActivity0 = PollCreatorAdapter.this.getActivity();
                Calendar calendar0 = PollCreatorAdapter.this.pickerMaxDate;
                A.checkNotNullExpressionValue(calendar0, "access$getPickerMaxDate$p(...)");
                PollCreatorAdapter.this.selectDatePicker(pollCreatorActivity0, b0, PollCreatorAdapter.this.getEndSelectedDate(), PollCreatorAdapter.this.getStartSelectedDate(), calendar0);
                Keditor.INSTANCE.clickEvent("kPoll", "calendar", "endDate");
            }

            private static final void clickEndDate$lambda$3(PollCreatorAdapter pollCreatorAdapter0, DatePicker datePicker0, int v, int v1, int v2) {
                A.checkNotNullParameter(pollCreatorAdapter0, "this$0");
                Calendar calendar0 = Calendar.getInstance();
                calendar0.set(v, v1, v2);
                A.checkNotNullExpressionValue(calendar0, "apply(...)");
                pollCreatorAdapter0.setEndSelectedDate(calendar0);
                pollCreatorAdapter0.setEndDate(PollCreatorConstKt.getCalendarDateDisplayFormat().format(pollCreatorAdapter0.getEndSelectedDate().getTime()));
                pollCreatorAdapter0.notifyItemChanged(pollCreatorAdapter0.getItemCount() - 1);
            }

            @Override  // com.kakao.keditor.plugin.pluginspec.poll.creator.PollItemListener
            public void clickImage(int v) {
                String s = ((PollSubItem)PollCreatorAdapter.this.getItems().get(v)).getImage();
                if(s != null && s.length() != 0) {
                    PollCreatorAdapter.this.getOnRemovePollImageClicked().invoke(v);
                    Keditor.clickEvent$default(Keditor.INSTANCE, "kPoll", "removeImage", null, 4, null);
                    return;
                }
                PollCreatorAdapter.this.requestPollImage(v);
                Keditor.clickEvent$default(Keditor.INSTANCE, "kPoll", "addImage", null, 4, null);
            }

            @Override  // com.kakao.keditor.plugin.pluginspec.poll.creator.PollItemListener
            public void clickStartDate() {
                b b0 = new b(PollCreatorAdapter.this, 1);
                Calendar calendar0 = PollCreatorAdapter.this.today;
                A.checkNotNullExpressionValue(calendar0, "access$getToday$p(...)");
                PollCreatorAdapter.this.selectDatePicker(PollCreatorAdapter.this.getActivity(), b0, PollCreatorAdapter.this.getStartSelectedDate(), calendar0, PollCreatorAdapter.this.getEndSelectedDate());
                Keditor.INSTANCE.clickEvent("kPoll", "calendar", "startDate");
            }

            private static final void clickStartDate$lambda$1(PollCreatorAdapter pollCreatorAdapter0, DatePicker datePicker0, int v, int v1, int v2) {
                A.checkNotNullParameter(pollCreatorAdapter0, "this$0");
                pollCreatorAdapter0.getStartSelectedDate().set(v, v1, v2);
                pollCreatorAdapter0.setStartDate(PollCreatorConstKt.getCalendarDateDisplayFormat().format(pollCreatorAdapter0.getStartSelectedDate().getTime()));
                pollCreatorAdapter0.notifyItemChanged(pollCreatorAdapter0.getItemCount() - 1);
            }

            @Override  // com.kakao.keditor.plugin.pluginspec.poll.creator.PollItemListener
            public void countDown() {
                if(PollCreatorAdapter.this.getPickCount() > 1) {
                    PollCreatorAdapter.this.setPickCount(PollCreatorAdapter.this.getPickCount() - 1);
                }
                else {
                    PollCreatorAdapter.this.setPickCount(1);
                }
                PollCreatorAdapter.this.notifyDataSetChanged();
                Keditor.clickEvent$default(Keditor.INSTANCE, "kPoll", "decreaseCount", null, 4, null);
            }

            @Override  // com.kakao.keditor.plugin.pluginspec.poll.creator.PollItemListener
            public void countUp() {
                int v = PollCreatorAdapter.this.getDataSize();
                if(PollCreatorAdapter.this.getPickCount() < v) {
                    PollCreatorAdapter.this.setPickCount(PollCreatorAdapter.this.getPickCount() + 1);
                }
                else {
                    int v1 = PollCreatorAdapter.this.getDataSize();
                    PollCreatorAdapter.this.setPickCount(v1);
                }
                PollCreatorAdapter.this.notifyDataSetChanged();
                Keditor.clickEvent$default(Keditor.INSTANCE, "kPoll", "increaseCount", null, 4, null);
            }

            @Override  // com.kakao.keditor.plugin.pluginspec.poll.creator.PollItemListener
            public void remove(int v, int v1) {
                if(v >= 0 && v <= PollCreatorAdapter.this.getItems().size() - 1) {
                    if(PollCreatorAdapter.this.getItems().size() > PollCreatorAdapter.this.validItemLimit) {
                        PollCreatorAdapter.this.getItems().remove(v);
                        int v2 = PollCreatorAdapter.this.getDataSize();
                        if(PollCreatorAdapter.this.getPickCount() > v2) {
                            int v3 = PollCreatorAdapter.this.getDataSize();
                            PollCreatorAdapter.this.setPickCount(v3);
                        }
                        if(PollCreatorAdapter.this.getItems().size() == 19) {
                            int v4 = PollCreatorAdapter.this.getItemCount();
                            PollCreatorAdapter.this.notifyItemChanged(v4 - 1);
                        }
                        else {
                            PollCreatorAdapter.this.notifyItemRemoved(v);
                            int v5 = PollCreatorAdapter.this.getItemCount();
                            PollCreatorAdapter.this.notifyItemRangeChanged(v, v5);
                        }
                    }
                    else {
                        PollSubItem pollSubItem0 = (PollSubItem)PollCreatorAdapter.this.getItems().get(v);
                        pollSubItem0.setTitle("");
                        pollSubItem0.setImage("");
                        PollCreatorAdapter.this.notifyItemChanged(v);
                    }
                    PollDataUpdateListener pollDataUpdateListener0 = PollCreatorAdapter.this.getPollDataUpdateListener();
                    if(pollDataUpdateListener0 != null) {
                        pollDataUpdateListener0.notifyItemRemoved();
                    }
                    l l0 = PollCreatorAdapter.this.getOnItemCountChangedListener();
                    if(l0 != null) {
                        l0.invoke(((int)(-v1)));
                    }
                    Keditor.clickEvent$default(Keditor.INSTANCE, "kPoll", "removeItem", null, 4, null);
                }
            }

            @Override  // com.kakao.keditor.plugin.pluginspec.poll.creator.PollItemListener
            public void updateText(String s, int v) {
                A.checkNotNullParameter(s, "text");
                ((PollSubItem)PollCreatorAdapter.this.getItems().get(v)).setTitle(s);
            }
        };
    }

    public final PollCreatorActivity getActivity() {
        return this.activity;
    }

    public final int getDataSize() {
        return this.items.size();
    }

    public final String getEndDate() {
        return this.endDate;
    }

    public final Calendar getEndSelectedDate() {
        return this.endSelectedDate;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        int v = this.items.size();
        return v >= 20 ? v + 1 : v + 2;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        if(this.items.size() < 20) {
            if(v < this.items.size()) {
                return 0;
            }
            return v == this.items.size() ? 1 : 2;
        }
        return v < this.items.size() ? 0 : 2;
    }

    public final List getItems() {
        return this.items;
    }

    public final l getOnItemCountChangedListener() {
        return this.onItemCountChangedListener;
    }

    public final l getOnRemovePollImageClicked() {
        return this.onRemovePollImageClicked;
    }

    public final int getPickCount() {
        return this.pickCount;
    }

    public final PollDataUpdateListener getPollDataUpdateListener() {
        return this.pollDataUpdateListener;
    }

    public final String getPollId() {
        return this.pollId;
    }

    public final String getStartDate() {
        return this.startDate;
    }

    public final Calendar getStartSelectedDate() {
        return this.startSelectedDate;
    }

    public final List getValidItems() {
        List list0 = new ArrayList();
        for(Object object0: this.items) {
            if(((PollSubItem)object0).getTitle().length() > 0) {
                list0.add(object0);
            }
        }
        return list0;
    }

    public final boolean isInvalidItems() {
        return this.getValidItems().size() < this.validItemLimit;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        A.checkNotNullParameter(z10, "holder");
        if(z10 instanceof PollItemViewHolder) {
            ((PollItemViewHolder)z10).bind(((PollSubItem)this.items.get(v)));
            ((PollItemViewHolder)z10).updateAccessibilityDescriptions(v, ((PollSubItem)this.items.get(v)));
            return;
        }
        if(z10 instanceof PollFooterViewHolder) {
            ((PollFooterViewHolder)z10).bind(new PollFooterItem(this.startDate, this.endDate, this.pickCount, this.getDataSize()));
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        LayoutInflater layoutInflater0 = LayoutInflater.from(viewGroup0.getContext());
        switch(v) {
            case 0: {
                View view1 = layoutInflater0.inflate(layout.ke_item_poll_create_sub, viewGroup0, false);
                A.checkNotNullExpressionValue(view1, "inflate(...)");
                return new PollItemViewHolder(view1, this.defaultTypeFace, this.itemListener);
            }
            case 1: {
                View view2 = layoutInflater0.inflate(layout.ke_item_poll_create_sub_add, viewGroup0, false);
                A.checkNotNullExpressionValue(view2, "inflate(...)");
                return new PollAddItemViewHolder(view2, this.defaultTypeFace, this.itemListener);
            }
            default: {
                View view0 = layoutInflater0.inflate(layout.ke_item_poll_create_footer, viewGroup0, false);
                A.checkNotNullExpressionValue(view0, "inflate(...)");
                return new PollFooterViewHolder(view0, this.defaultTypeFace, this.itemListener);
            }
        }
    }

    public final void onItemMove(int v, int v1) {
        if(v < v1) {
            for(int v2 = v; v2 < v1; ++v2) {
                Collections.swap(this.items, v2, v2 + 1);
            }
        }
        else if(v1 + 1 <= v) {
            for(int v3 = v; true; --v3) {
                Collections.swap(this.items, v3, v3 - 1);
                if(v3 == v1 + 1) {
                    break;
                }
            }
        }
        this.notifyItemMoved(v, v1);
    }

    private final void requestPollImage(int v) {
        this.requestImageIndex = v;
        a a0 = this.onRequestAddPollImage;
        if(a0 != null) {
            a0.invoke();
        }
    }

    private final void selectDatePicker(w w0, DatePickerDialog.OnDateSetListener datePickerDialog$OnDateSetListener0, Calendar calendar0, Calendar calendar1, Calendar calendar2) {
        DatePickerDialog datePickerDialog0 = new DatePickerDialog(w0, 0, datePickerDialog$OnDateSetListener0, calendar0.get(1), calendar0.get(2), calendar0.get(5));
        DatePicker datePicker0 = datePickerDialog0.getDatePicker();
        datePicker0.setMinDate(calendar1.getTimeInMillis());
        datePicker0.setMaxDate(calendar2.getTimeInMillis());
        datePickerDialog0.show();
    }

    public final void setEndDate(String s) {
        this.endDate = s;
    }

    public final void setEndSelectedDate(Calendar calendar0) {
        A.checkNotNullParameter(calendar0, "<set-?>");
        this.endSelectedDate = calendar0;
    }

    public final void setItems(List list0) {
        A.checkNotNullParameter(list0, "children");
        this.items.clear();
        this.items.addAll(list0);
    }

    public final void setOnItemCountChangedListener(l l0) {
        this.onItemCountChangedListener = l0;
    }

    public final void setPickCount(int v) {
        this.pickCount = v;
    }

    public final void setPollDataUpdateListener(PollDataUpdateListener pollDataUpdateListener0) {
        this.pollDataUpdateListener = pollDataUpdateListener0;
    }

    public final void setPollId(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.pollId = s;
    }

    public final void setPollImage(String s) {
        A.checkNotNullParameter(s, "path");
        int v = this.requestImageIndex;
        if(v > -1) {
            PollSubItem pollSubItem0 = (PollSubItem)this.items.get(v);
            pollSubItem0.setImage(s);
            pollSubItem0.setLocation(Location.LOCAL);
            this.notifyItemChanged(this.requestImageIndex);
            this.requestImageIndex = -1;
        }
    }

    public final void setStartDate(String s) {
        this.startDate = s;
    }
}


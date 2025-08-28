package com.kakao.keditor.event;

import U7.l;
import com.kakao.keditor.Keditor;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001B\u0012\u0012\u0010\u0004\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001F\u0010\f\u001A\u00020\u000B2\u0006\u0010\b\u001A\u00020\u00072\b\u0010\n\u001A\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ%\u0010\f\u001A\u00020\u000B2\u0006\u0010\b\u001A\u00020\u00072\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\u000E\u001A\u00020\t¢\u0006\u0004\b\f\u0010\u000FJ\u0015\u0010\u0011\u001A\u00020\u000B2\u0006\u0010\u0010\u001A\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0013\u001A\u00020\u000B2\u0012\u0010\u0004\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0006J\u0015\u0010\u0015\u001A\u00020\u000B2\u0006\u0010\u0014\u001A\u00020\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001A\u00020\u000B¢\u0006\u0004\b\u0017\u0010\u0018R\u001C\u0010\u001A\u001A\b\u0012\u0004\u0012\u00020\u00030\u00198\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u001A\u0010\u001B¨\u0006\u001C"}, d2 = {"Lcom/kakao/keditor/event/EventFlow;", "Ljava/io/Serializable;", "", "Lcom/kakao/keditor/event/Participant;", "participants", "<init>", "([Lcom/kakao/keditor/event/Participant;)V", "", "condition", "Lcom/kakao/keditor/event/Event;", "event1", "Lkotlin/L;", "postIf", "(ZLcom/kakao/keditor/event/Event;)V", "event2", "(ZLcom/kakao/keditor/event/Event;Lcom/kakao/keditor/event/Event;)V", "event", "post", "(Lcom/kakao/keditor/event/Event;)V", "addParticipant", "participant", "removeParticipant", "(Lcom/kakao/keditor/event/Participant;)V", "clearParticipant", "()V", "", "participants_", "Ljava/util/List;", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class EventFlow implements Serializable {
    private List participants_;

    public EventFlow(Participant[] arr_participant) {
        A.checkNotNullParameter(arr_participant, "participants");
        super();
        this.participants_ = new ArrayList();
        this.addParticipant(((Participant[])Arrays.copyOf(arr_participant, arr_participant.length)));
    }

    public final void addParticipant(Participant[] arr_participant) {
        A.checkNotNullParameter(arr_participant, "participants");
        this.participants_.addAll(b0.toList(arr_participant));
    }

    public final void clearParticipant() {
        this.participants_.clear();
    }

    public final void post(Event event0) {
        A.checkNotNullParameter(event0, "event");
        Keditor.INSTANCE.log(this, this + " posted " + event0);
        Iterable iterable0 = this.participants_;
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            if(object0 instanceof Subscriber) {
                arrayList0.add(object0);
            }
        }
        for(Object object1: arrayList0) {
            Subscriber subscriber0 = (Subscriber)object1;
            subscriber0.onEvent(event0);
            l l0 = event0.pendingEvent();
            if(l0 != null) {
                l0.invoke(subscriber0);
            }
        }
    }

    public final void postIf(boolean z, Event event0) {
        if(z && event0 != null) {
            this.post(event0);
        }
    }

    public final void postIf(boolean z, Event event0, Event event1) {
        A.checkNotNullParameter(event0, "event1");
        A.checkNotNullParameter(event1, "event2");
        if(!z) {
            event0 = event1;
        }
        this.post(event0);
    }

    public final void removeParticipant(Participant participant0) {
        A.checkNotNullParameter(participant0, "participant");
        this.participants_.remove(participant0);
    }
}


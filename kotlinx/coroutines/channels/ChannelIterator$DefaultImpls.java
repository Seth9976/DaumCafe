package kotlinx.coroutines.channels;

import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.f;
import kotlin.r;

public abstract class ChannelIterator.DefaultImpls {
    @f
    public static Object next(m m0, d d0) {
        m m1;
        ChannelIterator.next0.1 channelIterator$next0$10;
        if(d0 instanceof ChannelIterator.next0.1) {
            channelIterator$next0$10 = (ChannelIterator.next0.1)d0;
            int v = channelIterator$next0$10.label;
            if((v & 0x80000000) == 0) {
                channelIterator$next0$10 = new ChannelIterator.next0.1(d0);
            }
            else {
                channelIterator$next0$10.label = v ^ 0x80000000;
            }
        }
        else {
            channelIterator$next0$10 = new ChannelIterator.next0.1(d0);
        }
        Object object0 = channelIterator$next0$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(channelIterator$next0$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                channelIterator$next0$10.L$0 = m0;
                channelIterator$next0$10.label = 1;
                m1 = (g)m0;
                object0 = ((g)m1).hasNext(channelIterator$next0$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                m1 = (m)channelIterator$next0$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(!((Boolean)object0).booleanValue()) {
            throw new ClosedReceiveChannelException("Channel was closed");
        }
        return ((g)m1).next();
    }
}


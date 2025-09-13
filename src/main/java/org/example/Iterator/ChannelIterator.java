package org.example.Iterator;

import java.util.ArrayList;
import java.util.List;

public interface ChannelIterator {

     boolean hasNext();
     Channel next();
}
interface ChannelCollection {
    ChannelIterator createIterator();
}

class Channel{
    String name;
    public Channel(String name){
    this.name = name;
    }
    public String getName() {
        return this.name;
    }

    @Override
    public String toString() {
        return "Channel{" +
                "name='" + name + '\'' +
                '}';
    }
}

class ChannelList implements ChannelCollection{

    List<Channel> customChannelList= new ArrayList<>();

    void addChannel(Channel channel) {
        this.customChannelList.add(channel);
    }

    public List<Channel> getCustomChannelList() {
        return customChannelList;
    }

    public void setCustomChannelList(List<Channel> customChannelList) {
        this.customChannelList = customChannelList;
    }

    @Override
    public ChannelIterator createIterator() {
        return new ChannelListIterator(customChannelList) ;
    }
}

class ChannelListIterator implements  ChannelIterator {
    List<Channel> list;
    Integer position = 0;

    public ChannelListIterator(List<Channel> list) {
        this.list=list;
    }

    @Override
    public boolean hasNext() {
        return position < list.size();
    }

    @Override
    public Channel next() {
        return list.get(position++);
    }
}

class ChannelReverseIterator implements  ChannelIterator
{
    List<Channel> list;
    Integer position;

    public ChannelReverseIterator(List<Channel> list) {
        this.list = list;
        this.position=list.size()-1;
    }

    @Override
    public boolean hasNext() {
        return position>-1;
    }

    @Override
    public Channel next() {
        return list.get(position--);
    }
}
class IteratorPatternMain{
    public static void main(String[] args) {
        ChannelList channelCollection = new ChannelList();
        channelCollection.addChannel(new Channel("HBO"));
        channelCollection.addChannel(new Channel("Discovery"));
        channelCollection.addChannel(new Channel("History TV18"));
        channelCollection.addChannel(new Channel("POGO"));

//        ChannelIterator iterator = channelCollection.createIterator();
//        while(iterator.hasNext()) {
//            System.out.println( iterator.next());
//        }
        ChannelReverseIterator channelReverseIterator = new ChannelReverseIterator(channelCollection.getCustomChannelList());

        while(channelReverseIterator.hasNext()) {
            System.out.println( channelReverseIterator.next());
        }

        List<Integer> list  = new ArrayList<>();
//        list.iterator()
        System.out.println();

    }
}

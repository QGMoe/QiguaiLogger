package top.qiguaideaaaa.log.list;

import top.qiguaideaaaa.log.cell.LogCell;
import top.qiguaideaaaa.log.LogLevel;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class ArrayLogList extends ArrayList<LogCell> implements LogList {

    @Override
    public boolean add(LogCell cell) {
        if(cell == null) return false;
        return super.add(cell);
    }

    @Override
    public void add(int index, LogCell cell) {
        if(cell == null) return;
        super.add(index,cell);
    }

    @Override
    public boolean addAll(Collection<? extends LogCell> c) {
        Iterator<? extends LogCell> iterator = c.iterator();
        Collection<LogCell> newC = new ArrayList<>();
        while (iterator.hasNext()){
            LogCell cell = iterator.next();
            newC.add(cell);
        }
        return super.addAll(newC);
    }

    /**
     * 将某个位置的日志单元替换
     * @param index index of the element to replace
     * @param element element to be stored at the specified position
     * @return 如果成功，则返回旧的日志单元。如果失败，则返回Null
     */
    @Override
    public LogCell set(int index, LogCell element) {
        if(element == null) return null;
        return super.set(index,element);
    }

}

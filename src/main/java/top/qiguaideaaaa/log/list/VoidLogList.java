package top.qiguaideaaaa.log.list;

import top.qiguaideaaaa.log.cell.LogCell;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * 啥也不做的LogList,仅仅作为一个占位符,不能存储信息
 */
public class VoidLogList implements LogList{
    List<LogCell> emptyList = new ArrayList<>();

    @Override
    public boolean add(LogCell cell) {
        return cell != null;
    }

    @Override
    public void clear() {
    }

    @Override
    public Iterator<LogCell> iterator() {
        return emptyList.iterator();
    }
}

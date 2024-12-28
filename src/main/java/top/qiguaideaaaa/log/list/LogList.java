package top.qiguaideaaaa.log.list;

import top.qiguaideaaaa.log.cell.LogCell;
import top.qiguaideaaaa.log.LogLevel;

public interface LogList extends Iterable<LogCell>{
    /**
     * 将一条日志记录下来
     * @param cell 日志
     * @return 是否成功记录
     */
    boolean add(LogCell cell);

    /**
     * 清除列表
     */
    void clear();
}

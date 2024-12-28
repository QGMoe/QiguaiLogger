package top.qiguaideaaaa.log.panel;

import top.qiguaideaaaa.log.LogLevel;
import top.qiguaideaaaa.log.prefix.LogPrefix;
import top.qiguaideaaaa.log.cell.LogCell;
import top.qiguaideaaaa.log.list.LogList;

public interface LogPanel {
    /**
     * 添加一条日志
     * @param cell 日志
     * @return 是否添加成功
     */
    boolean add(LogCell cell);

    /**
     * 清除面板
     */
    void clear();

    /**
     * 获取记录的日志列表
     * @return 日志列表
     */
    LogList getList();

    /**
     * 获取记录的日志等级
     * @param recordLogLevel 日志等级
     */
    void refresh(LogLevel recordLogLevel);
    LogPrefix.PrefixType[] getHidePrefixTypes();
    LogPrefix.PrefixType[] getDisplayPrefixTypes();
    void hidePrefixes(LogPrefix.PrefixType... types);
    void displayPrefixes(LogPrefix.PrefixType... types);
    boolean isDisplayPrefix(LogPrefix.PrefixType type);
}

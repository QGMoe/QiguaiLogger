package top.qiguaideaaaa.log.logger;

import top.qiguaideaaaa.log.LogLevel;
import top.qiguaideaaaa.log.cell.LogCell;
import top.qiguaideaaaa.log.panel.LogPanel;
import top.qiguaideaaaa.log.prefix.LogPrefix;

import java.util.Iterator;

public interface Logger {
    /**
     * 获取当前记录的日志等级
     * @return 日志等级
     */
    LogLevel getRecordLogLevel();

    /**
     * 设置当前记录的日志等级
     * @param level 新日志等级
     * @return 设置是否成功
     */
    boolean setRecordLogLevel(LogLevel level);

    /**
     * 添加一个日志面板
     * @param panel 面板
     */
    void addLogPanel(LogPanel panel);

    /**
     * 获得已添加的日志面板
     * @return 一个面板的迭代器
     */
    Iterator<LogPanel> getLogPanels();
    /**
     * 移除一个日志面板
     * @param panel 面板
     * @return 是否成功移除
     */
    boolean removeLogPanel(LogPanel panel);

    /**
     * 获得当前日志的前缀
     * @return 一个前缀
     */
    LogPrefix getLogPrefix();

    /**
     * 显示指定的前缀
     * @param types 前缀类型
     */
    void displayPrefixForAllPanel(LogPrefix.PrefixType... types);

    /**
     * 隐藏指定的前缀
     * @param types 前缀类型
     */
    void hidePrefixForAllPanel(LogPrefix.PrefixType... types);
    /**
     * 清除当前已记录的日志
     * @return 是否成功
     */
    boolean clear();
    /**
     * 记录日志
     * @param msg 日志内容
     * @param level 日志等级
     * @return 对象索引
     */
    Logger log(String msg, LogLevel level);
    /**
     * 添加一行日志
     * @param cell 一行日志
     * @return 对象索引
     */
    Logger log(LogCell cell);
    /**
     * 记录错误信息
     * @param exception 异常
     * @param level 日志等级
     * @return 对象索引
     */
    default Logger log(Throwable exception, LogLevel level){
        return this.log("",exception,level);
    }
    /**
     * 记录错误信息和消息
     * @param msg 消息
     * @param exception 异常
     * @param level 日志等级
     * @return 对象索引
     */
    default Logger log(String msg, Throwable exception, LogLevel level){
        if(exception == null) return this;
        if(level.gt(this.getRecordLogLevel())) return this;
        return this.log(buildThrowableMessage(msg,exception).toString(),level);
    }
    default Logger log(String format,LogLevel level,Object... objects){
        if(level.gt(this.getRecordLogLevel())) return this;
        format = String.format(format, objects);
        return this.log(format,level);
    }
    default Logger log(String format,Throwable e,LogLevel level,Object... objects){
        if(level.gt(this.getRecordLogLevel())) return this;
        format = String.format(format, objects);
        return this.log(format,e,level);
    }
    default Logger trace(Throwable e){
        return this.log(e,LogLevel.TRACE);
    }
    default Logger trace(String msg){
        return this.log(msg,LogLevel.TRACE);
    }
    default Logger trace(String msg, Throwable e) {
        return this.log(msg,e,LogLevel.TRACE);
    }
    default Logger trace(String format,Object... objects){
        return this.log(format,LogLevel.TRACE,objects);
    }
    default Logger trace(String format,Throwable e,Object... objects){
        return this.log(format,e,LogLevel.TRACE,objects);
    }
    default Logger debug(Throwable e){
        return this.log(e,LogLevel.DEBUG);
    }
    default Logger debug(String msg){
        return this.log(msg,LogLevel.DEBUG);
    }
    default Logger debug(String msg,Throwable e){
        return this.log(msg,e,LogLevel.DEBUG);
    }
    default Logger debug(String format,Object... objects){
        return this.log(format,LogLevel.DEBUG,objects);
    }
    default Logger debug(String format,Throwable e,Object... objects){
        return this.log(format,e,LogLevel.DEBUG,objects);
    }
    default Logger info(Throwable e){
        return this.log(e,LogLevel.INFO);
    }
    default Logger info(String msg){
        return this.log(msg,LogLevel.INFO);
    }
    default Logger info(String msg,Throwable e){
        return this.log(msg,e,LogLevel.INFO);
    }
    default Logger info(String format,Object... objects){
        return this.log(format,LogLevel.INFO,objects);
    }
    default Logger info(String format,Throwable e,Object... objects){
        return this.log(format,e,LogLevel.INFO,objects);
    }
    default Logger warn(Throwable e){
        return this.log(e,LogLevel.WARN);
    }
    default Logger warn(String msg){
        return this.log(msg,LogLevel.WARN);
    }
    default Logger warn(String msg,Throwable e){
        return this.log(msg,e,LogLevel.WARN);
    }
    default Logger warn(String format,Object... objects){
        return this.log(format,LogLevel.WARN,objects);
    }
    default Logger warn(String format,Throwable e,Object... objects){
        return this.log(format,e,LogLevel.WARN,objects);
    }
    default Logger error(Throwable e){
        return this.log(e,LogLevel.ERROR);
    }
    default Logger error(String msg){
        return this.log(msg,LogLevel.ERROR);
    }
    default Logger error(String msg,Throwable e){
        return this.log(msg,e,LogLevel.ERROR);
    }
    default Logger error(String format,Object... objects){
        return this.log(format,LogLevel.ERROR,objects);
    }
    default Logger error(String format,Throwable e,Object... objects){
        return this.log(format,e,LogLevel.ERROR,objects);
    }
    default Logger fatal(Throwable e){
        return this.log(e,LogLevel.FATAL);
    }
    default Logger fatal(String msg){
        return this.log(msg,LogLevel.FATAL);
    }
    default Logger fatal(String msg,Throwable e){
        return this.log(msg,e,LogLevel.FATAL);
    }
    default Logger fatal(String format,Object... objects){
        return this.log(format,LogLevel.FATAL,objects);
    }
    default Logger fatal(String format,Throwable e,Object... objects){
        return this.log(format,e,LogLevel.FATAL,objects);
    }

    /**
     * 将堆栈信息转换为字符串
     * @param msg 堆栈信息前的消息
     * @param exception 堆栈信息
     * @return 一个StringBuffer的字符串
     */
    static StringBuffer buildThrowableMessage(String msg,Throwable exception){
        if(exception == null) return new StringBuffer();
        StackTraceElement[] elements = exception.getStackTrace();
        StringBuffer buffer = new StringBuffer(msg)
                .append(msg.trim().isEmpty()?"":"\n")
                .append(exception.getClass().getName())
                .append(": ")
                .append(exception.getMessage())
                .append("\n");
        for(StackTraceElement e:elements){
            buffer.append("at ")
                    .append(e.toString())
                    .append("\n");
        }
        return buffer;
    }
    /**
     * 将内容打印至标准输出流
     * @param str 消息
     * @param level 日志等级
     */
    static void consoleLog(String str,LogLevel level){
        level.out().println(str);
    }
    /**
     * 将日志项目打印至标准输出流
     * @param cell 日志项目
     */
    static void consoleLog(LogCell cell){
        cell.getLogLevel().out().println(cell.getLogContent());
    }
}

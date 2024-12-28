package top.qiguaideaaaa.log.cell;

import top.qiguaideaaaa.log.LogLevel;
import top.qiguaideaaaa.log.prefix.*;

import java.util.Date;

public interface LogCell{
    int PREFIX_LENGTH = LogPrefix.PrefixType.values().length;
    default Date getTime(){
        LogPrefix prefix = this.getLogPrefix(LogPrefix.PrefixType.LEVEL);
        if(prefix instanceof TimeLogPrefix){
            return ((TimeLogPrefix)prefix).getData();
        }
        throw new IllegalArgumentException("Can't find create time");
    }
    /**
     * 获取当前日志的等级
     * @return 等级
     */
    default LogLevel getLogLevel(){
        LogPrefix prefix = this.getLogPrefix(LogPrefix.PrefixType.LEVEL);
        if(prefix instanceof LogLevel.LevelLogPrefix){
            return ((LogLevel.LevelLogPrefix)prefix).getData();
        }
        throw new IllegalArgumentException("Can't find correct log level");
    }

    /**
     * 获得当前日志的类
     * @return 类,如果没有,则返回Object类
     */
    default Class<?> getLogClass(){
        LogPrefix prefix = this.getLogPrefix(LogPrefix.PrefixType.CLASS);
        if(prefix instanceof ClassLogPrefix){
            return ((ClassLogPrefix)prefix).getData();
        }
        return Object.class;
    }

    /**
     * 设置日志等级
     * @param level 等级
     * @return 自身引用
     */
    default LogCell setLogLevel(LogLevel level){
        this.setLogPrefix(level.getPrefix());
        return this;
    }

    /**
     * 设置当前日志的前缀
     * 对于特殊的前缀需要加以判断
     * @param prefix 前缀
     * @return 自身引用
     */
    LogCell setLogPrefix(LogPrefix prefix);
    /**
     * 设置当前日志的前缀
     * @param prefixes 一些前缀
     * @return 自身引用
     */
    default LogCell setLogPrefix(LogPrefix... prefixes){
        if(prefixes == null) return this;
        for(LogPrefix prefix:prefixes){
            if(prefix == null) continue;
            if(prefix instanceof SubSystemLogPrefix){
                SystemLogPrefix fatherPrefix = (SystemLogPrefix) prefix.getData();
                this.setLogPrefix(fatherPrefix);
            }
            this.setLogPrefix(prefix);
        }
        return this;
    }

    /**
     * 设置日志的核心内容(不包含前缀)
     * @param value 不包含前缀的内容
     * @return 自身引用
     */
    LogCell setLogContent(String value);

    /**
     * 设置日志的核心内容及前缀
     * @param value 不包含前缀的内容
     * @param prefixes 前缀信息
     * @return 自身引用
     */
    default LogCell setLogContent(String value, LogPrefix... prefixes){
        this.setLogContent(value);
        this.setLogPrefix(prefixes);
        this.refresh();
        return this;
    }

    /**
     * 刷新日志的内容(主要是用于更新前缀之后刷新用)
     * @return 自身引用
     */
    LogCell refresh();


    /**
     * 获取日志的内容(包含前缀)
     * @return 返回包含前缀的日志内容
     */
    String getLogContent();

    /**
     * 获取该日志的所有前缀
     * @return 一个只读的所有前缀列表
     */
    LogPrefix[] getLogPrefixes();

    /**
     * 获取该日志指定类型的前缀
     * @return 一个前缀
     */
    LogPrefix getLogPrefix(LogPrefix.PrefixType type);

    /**
     * 获取日志的核心内容（不包含前缀）
     * @return 返回不包含前缀的内容
     */
    String getLogRawContent();

    /**
     * 将各个前缀组合成字符串
     * @return 一个StringBuffer字符串
     */
    default StringBuffer combinePrefixes(){
        StringBuffer buffer = new StringBuffer();
        LogPrefix[] prefixes = this.getLogPrefixes();
        LogPrefix prefix = null;
        for (LogPrefix logPrefix : prefixes) {
            prefix = logPrefix;
            if (prefix == null || prefix.isEmpty()) continue;
            if (!prefix.isVisible()) continue;
            buffer.append(prefix.string);
        }
        return buffer;
    }

    /**
     * 将各个前缀组合成字符串,显示所有隐藏的前缀
     * @return 一个StringBuffer字符串
     */
    default StringBuffer combineAllPrefixes(){
        StringBuffer buffer = new StringBuffer();
        LogPrefix[] prefixes = this.getLogPrefixes();
        for (LogPrefix prefix : prefixes) {
            if (prefix == null || prefix.isEmpty()) continue;
            buffer.append(prefix.string);
        }
        return buffer;
    }
    default boolean isHideLogPrefix(LogPrefix.PrefixType prefixType){
        return !this.getLogPrefix(prefixType).isVisible();
    }
    /**
     * 设置各前缀的显示状态
     * @param prefixType 前缀种类
     * @param status 是否显示
     * @return 自身引用
     */
    default LogCell setLogPrefixDisplay(LogPrefix.PrefixType prefixType, boolean status){
        if(this.getLogPrefix(prefixType) == null) return this;
        this.getLogPrefix(prefixType).setVisible(status);
        return this;
    }

    /**
     * 显示指定类型的前缀
     * @param types 前缀类型
     * @return 自身引用
     */
    default LogCell displayLogPrefixes(LogPrefix.PrefixType... types){
        if(types == null) return this;
        for(LogPrefix.PrefixType type:types){
            if(type == null) continue;
            this.setLogPrefixDisplay(type,true);
        }
        return this;
    }

    /**
     * 隐藏指定类型的前缀
     * @param types 前缀类型
     * @return 自身引用
     */
    default LogCell hideLogPrefixes(LogPrefix.PrefixType... types){
        if(types == null) return this;
        for(LogPrefix.PrefixType type:types){
            if(type == null) continue;
            this.setLogPrefixDisplay(type,false);
        }
        return this;
    }

    /**
     * 是否只在开发环境使用
     * @return 是则仅在开发环境使用
     */
    default boolean isForDevelopment(){
        return this.getLogLevel().大于等于(LogLevel.TRACE);
    }

    /**
     * 是否用于调试
     * @return 是则调试信息
     */
    default boolean isForDebug(){
        return this.getLogLevel().大于等于(LogLevel.DEBUG);
    }

    /**
     * 在指定日志等级下,该日志是否要保存
     * @param level 日志等级
     * @return 是否需要保存(记录)
     */
    default boolean shouldSave(LogLevel level){
        return this.getLogLevel().小于等于(level);
    }

    /**
     * 复制一份日志
     * @return 一份复制好的日志
     */
    LogCell copyCell();
}

package top.qiguaideaaaa.log;

import javafx.scene.paint.Color;
import top.qiguaideaaaa.log.prefix.LogPrefix;

import java.io.PrintStream;

public enum LogLevel {
    FATAL("Fatal",System.err,Color.DARKRED),
    ERROR("Error",System.err,Color.RED),
    WARN("Warn",System.err,Color.ORANGERED),
    INFO("Info",System.out,Color.BLACK),
    DEBUG("Debug",System.out,Color.DARKBLUE),
    TRACE("Trace",System.out,Color.DARKGREEN);
    private final LevelLogPrefix prefix;
    private Color color;
    private PrintStream out;
    public final String name;

    LogLevel(String name,PrintStream printStream,Color color) {
        this.name = name;
        this.out = printStream;
        this.color = color;
        this.prefix = new LevelLogPrefix(this);
    }
    public LevelLogPrefix getPrefix(){
        return this.prefix;
    }

    public void setOut(PrintStream stream){
        if(stream == null) return;
        this.out = stream;
    }
    public PrintStream out(){
        return this.out;
    }
    public Color getColor(){
        return this.color;
    }
    public void setColor(Color newColor){
        if(newColor == null) return;
        this.color = newColor;
    }

    /**
     * 是否小于等于
     * @param level 另一个等级
     * @return 如果小于等于,则返回true
     */
    public boolean lte(LogLevel level){
        return this.compareTo(level)<=0;
    }

    /**
     * 是否大于等于
     * @param level 另一个等级
     * @return 如果大于等于,则返回true
     */
    public boolean gte(LogLevel level){
        return this.compareTo(level)>=0;
    }
    /**
     * 是否大于 Greater than
     */
    public boolean gt(LogLevel level){
        return this.compareTo(level)>0;
    }
    public boolean lt(LogLevel level){
        return this.compareTo(level)<0;
    }
    public boolean 小于等于(LogLevel level){
        return this.lte(level);
    }
    public boolean 大于等于(LogLevel level){
        return this.gte(level);
    }
    public boolean 大于(LogLevel level){
        return this.gt(level);
    }
    public boolean 小于(LogLevel level){
        return this.lt(level);
    }

    public static class LevelLogPrefix extends LogPrefix {
        final LogLevel level;
        LevelLogPrefix(LogLevel level) {
            super(level.name,PrefixType.LEVEL);
            this.level = level;
        }

        @Override
        public LogLevel getData() {
            return level;
        }
    }
}

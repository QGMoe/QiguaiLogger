package top.qiguaideaaaa.log.cell;

import javafx.scene.control.Label;
import top.qiguaideaaaa.log.LogLevel;
import top.qiguaideaaaa.log.prefix.LogPrefix;
import top.qiguaideaaaa.log.prefix.SubSystemLogPrefix;
import top.qiguaideaaaa.log.prefix.SystemLogPrefix;
import top.qiguaideaaaa.log.prefix.TimeLogPrefix;

import java.util.Date;

public class LabelLogCell extends Label implements JavaFXControlLogCell<Label>{
    private final static String STYLE = "-fx-font-family: sans-serif;-fx-font-size:14;";
    private final static String[] BG_COLOR_STYLE = {
            "-fx-background-color: #F08080;",
            "-fx-background-color: #FAFAD2;",
            "-fx-background-color: white;",
            "",
            "-fx-background-color: lightblue;"
    };
    private final LogPrefix[] prefixes = new LogPrefix[PREFIX_LENGTH];
    /**
     * 不含前缀的原始内容
     */
    private String rawContent;
    /**
     * 包含前缀的内容
     */
    private String content;

    public LabelLogCell(LogLevel loglevel){
        this.initialize(loglevel,null);
    }
    public LabelLogCell(LogLevel loglevel, String text){
        this.initialize(loglevel,text);
    }
    public LabelLogCell(LogLevel loglevel, String text, LogPrefix... prefixes){
        this.initialize(loglevel,text,prefixes);
    }
    public LabelLogCell(LogCell otherCell){
        this.initialize(otherCell.getLogLevel(),otherCell.getLogRawContent(),otherCell.getLogPrefixes());
    }
    private void initialize(LogLevel loglevel, String text, LogPrefix... prefixes){
        this.rawContent = text;
        this.setLogLevel(loglevel);
        this.prefixes[LogPrefix.LEVEL] = loglevel.getPrefix();
        for(LogPrefix prefix:prefixes){
            this.setLogPrefix(prefix);
        }
        this.setLogPrefix(new TimeLogPrefix(new Date()));
        this.setStyle(STYLE+BG_COLOR_STYLE[loglevel.ordinal()]);
        this.setLogContent(text);
        this.setTextFill(loglevel.getColor());
        this.setMaxWidth(Double.MAX_VALUE);
        this.setMaxHeight(Double.MAX_VALUE);
        this.setWrapText(true);
    }

    @Override
    public LogCell setLogPrefix(LogPrefix prefix) {
        if(prefix == null) return this;
        if(prefix instanceof SubSystemLogPrefix){
            SystemLogPrefix fatherPrefix = (SystemLogPrefix) prefix.getData();
            this.setLogPrefix(fatherPrefix);
        }
        this.prefixes[prefix.type.ordinal()] = prefix;
        return this;
    }

    @Override
    public LabelLogCell setLogContent(String value) {
        if(value == null) value = "";
        this.rawContent = value;
        return this;
    }

    @Override
    public LabelLogCell refresh(){
        this.content = this.combineAllPrefixes().append(rawContent).toString();
        this.setText(this.combinePrefixes().append(rawContent).toString());
        return this;
    }

    @Override
    public String getLogContent() {
        return this.content;
    }

    @Override
    public LogPrefix[] getLogPrefixes() {
        return this.prefixes.clone();
    }

    @Override
    public LogPrefix getLogPrefix(LogPrefix.PrefixType type) {
        return this.prefixes[type.ordinal()];
    }

    @Override
    public String getLogRawContent(){
        return this.rawContent;
    }

    @Override
    public LogCell copyCell() {
        return new LabelLogCell(this);
    }

    @Override
    public String toString() {
        return this.getText();
    }
}

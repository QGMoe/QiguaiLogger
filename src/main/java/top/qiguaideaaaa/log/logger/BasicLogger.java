package top.qiguaideaaaa.log.logger;

import top.qiguaideaaaa.log.LogLevel;
import top.qiguaideaaaa.log.cell.LogCell;
import top.qiguaideaaaa.log.cell.TextLogCell;
import top.qiguaideaaaa.log.panel.LogPanel;
import top.qiguaideaaaa.log.prefix.LogPrefix;
import top.qiguaideaaaa.log.prefix.SubSystemLogPrefix;
import top.qiguaideaaaa.log.prefix.SystemLogPrefix;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class BasicLogger extends PrefixLogger implements Logger {
    protected List<LogPanel> panelList = new ArrayList<>();
    protected LogLevel recordLogLevel = LogLevel.INFO;

    protected void pushToPanel(LogCell cell){
        if(cell == null) return;
        for(LogPanel panel:panelList){
            panel.add(cell.copyCell());
        }
    }
    public BasicLogger(SystemLogPrefix prefix){
        super(prefix);
    }
    public BasicLogger(SubSystemLogPrefix prefix){
        super(prefix);
    }
    public BasicLogger(Class<?> cls){
        super(cls);
    }
    public BasicLogger(LogPanel logPanel, SystemLogPrefix prefix){
        super(prefix);
        this.addLogPanel(logPanel);
    }
    public BasicLogger(LogPanel logPanel,Class<?> cls){
        super(cls);
        this.addLogPanel(logPanel);
    }
    public BasicLogger(LogPanel logPanel, SubSystemLogPrefix prefix){
        super(prefix);
        this.addLogPanel(logPanel);
    }
    @Override
    public LogLevel getRecordLogLevel(){
        return this.recordLogLevel;
    }
    @Override
    public boolean setRecordLogLevel(LogLevel level){
        if(level == null) return false;
        if(level == recordLogLevel) return false;
        recordLogLevel = level;
        return true;
    }
    @Override
    public void addLogPanel(LogPanel logPanel){
        if(logPanel!=null) {
            panelList.add(logPanel);
        }
    }
    public Iterator<LogPanel> getLogPanels(){
        return this.panelList.iterator();
    }
    public boolean removeLogPanel(LogPanel logPanel){
        return panelList.remove(logPanel);
    }
    @Override
    public void displayPrefixForAllPanel(LogPrefix.PrefixType... types){
        for(LogPanel panel:panelList){
            panel.displayPrefixes(types);
        }
    }
    @Override
    public void hidePrefixForAllPanel(LogPrefix.PrefixType... types){
        for(LogPanel panel:panelList){
            panel.hidePrefixes(types);
        }
    }

    @Override
    public BasicLogger log(String msg, LogLevel level){
        if(level == null) return this;
        if(level.gt(this.getRecordLogLevel())) return this;
        msg = msg.stripTrailing();
        LogCell logCell = new TextLogCell(level,msg,prefix);
        this.pushToPanel(logCell);
        return this;
    }

    @Override
    public BasicLogger log(LogCell cell) {
        if(cell == null) return this;
        if(!cell.shouldSave(this.getRecordLogLevel())) return this;
        this.pushToPanel(cell);
        return this;
    }

    @Override
    public boolean clear(){
        for(LogPanel panel:panelList){
            panel.clear();
        }
        return true;
    }
}

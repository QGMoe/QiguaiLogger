package top.qiguaideaaaa.log.panel;

import top.qiguaideaaaa.log.LogLevel;
import top.qiguaideaaaa.log.prefix.LogPrefix;
import top.qiguaideaaaa.log.cell.LogCell;
import top.qiguaideaaaa.log.list.LogList;

public abstract class AbstractLogPanel implements LogPanel{
    protected boolean[] hidePrefixes = new boolean[LogPrefix.PrefixType.values().length];
    protected int hidePrefixNum = 0;
    protected LogList logList;

    protected void updateHidePrefixNum(){
        hidePrefixNum = 0;
        for(boolean isHide:hidePrefixes){
            if(isHide) hidePrefixNum++;
        }
    }

    public AbstractLogPanel(LogList list){
        this.logList = list;
    }

    @Override
    public boolean add(LogCell cell) {
        cell.displayLogPrefixes(getDisplayPrefixTypes()).hideLogPrefixes(getHidePrefixTypes()).refresh();
        return this.logList.add(cell);
    }
    @Override
    public void clear() {
        this.logList.clear();
    }

    @Override
    public LogList getList() {
        return this.logList;
    }

    @Override
    public LogPrefix.PrefixType[] getHidePrefixTypes() {
        LogPrefix.PrefixType[] types = new LogPrefix.PrefixType[hidePrefixNum];
        int index = 0;
        for(int i=0;i<hidePrefixes.length;i++){
            if(hidePrefixes[i]){
                types[index] = LogPrefix.PrefixType.values()[i];
                index++;
            }
        }
        return types;
    }

    @Override
    public LogPrefix.PrefixType[] getDisplayPrefixTypes() {
        LogPrefix.PrefixType[] types = new LogPrefix.PrefixType[LogPrefix.PrefixType.values().length-hidePrefixNum];
        int index = 0;
        for(int i=0;i<hidePrefixes.length;i++){
            if(!hidePrefixes[i]){
                types[index] = LogPrefix.PrefixType.values()[i];
                index++;
            }
        }
        return types;
    }

    @Override
    public void refresh(LogLevel recordLogLevel) {
        for(LogCell cell: logList){
            cell.displayLogPrefixes(this.getDisplayPrefixTypes());
            cell.hideLogPrefixes(this.getHidePrefixTypes());
        }
    }

    @Override
    public void hidePrefixes(LogPrefix.PrefixType... types) {
        if(types ==null) return;
        for(LogPrefix.PrefixType type:types){
            if(type == null) continue;
            this.hidePrefixes[type.ordinal()] = true;
        }
        this.updateHidePrefixNum();
    }

    @Override
    public void displayPrefixes(LogPrefix.PrefixType... types) {
        if(types == null) return;
        for(LogPrefix.PrefixType type:types){
            if(type == null) continue;
            this.hidePrefixes[type.ordinal()] = false;
        }
        this.updateHidePrefixNum();
    }

    @Override
    public boolean isDisplayPrefix(LogPrefix.PrefixType type) {
        return !this.hidePrefixes[type.ordinal()];
    }
}

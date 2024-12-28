package top.qiguaideaaaa.log.panel;

import top.qiguaideaaaa.log.logger.Logger;
import top.qiguaideaaaa.log.cell.LogCell;
import top.qiguaideaaaa.log.list.LogList;

public class ConsoleLogPanel extends AbstractLogPanel{
    public ConsoleLogPanel(LogList list) {
        super(list);
    }

    @Override
    public boolean add(LogCell cell) {
        if(super.add(cell)){
            Logger.consoleLog(cell);
            return true;
        }
        return false;
    }
}

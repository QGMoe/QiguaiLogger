package top.qiguaideaaaa.log.logger.redirect;

import top.qiguaideaaaa.log.LogLevel;
import top.qiguaideaaaa.log.cell.LogCell;
import top.qiguaideaaaa.log.cell.TextLogCell;
import top.qiguaideaaaa.log.logger.Logger;

public interface RedirectLogger extends Logger {
    @Override
    default Logger log(String msg, LogLevel level) {
        if(level == null) return this;
        if(level.gt(this.getRecordLogLevel())) return this;
        msg = msg.stripTrailing();
        LogCell logCell = new TextLogCell(level,msg,this.getLogPrefix());
        this.log(logCell);
        return this;
    }
}
